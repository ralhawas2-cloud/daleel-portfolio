package com.example.daleel;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONException;
import java.util.ArrayList;
import java.util.UUID;

/** Offline, fictional data. Nothing is sent to a server. */
final class DemoStore {
    private static final String PREFS = "daleel_offline_demo";
    private static final String ITEMS = "items_v1";
    private DemoStore() {}
    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }
    static boolean signedIn(Context c) { return prefs(c).getBoolean("demo_session", false); }
    static void setSignedIn(Context c, boolean value) {
        prefs(c).edit().putBoolean("demo_session", value).apply();
    }
    private static ItemModel item(String name, String desc, String location, String status) {
        ItemModel item = new ItemModel(name, desc, location);
        item.setKey(UUID.randomUUID().toString());
        item.setStatus(status);
        return item;
    }
    private static ArrayList<ItemModel> samples() {
        ArrayList<ItemModel> list = new ArrayList<>();
        list.add(item("حقيبة لابتوب", "حقيبة بنفسجية فيها دفتر ومقلمة.", "مكتبة الجامعة", "Lost"));
        list.add(item("مفاتيح", "حلقة مفاتيح فضية مع تعليقة صغيرة.", "كلية الحاسب", "Found"));
        list.add(item("سماعات لاسلكية", "علبة سماعات بيضاء.", "المبنى الإداري", "Found"));
        list.add(item("بطاقة جامعية", "بطاقة تجريبية بدون اسم أو رقم حقيقي.", "القاعة الدراسية", "Received"));
        return list;
    }
    static ArrayList<ItemModel> load(Context c) {
        String raw = prefs(c).getString(ITEMS, null);
        if (raw == null) {
            ArrayList<ItemModel> list = samples();
            save(c, list);
            return list;
        }
        ArrayList<ItemModel> list = new ArrayList<>();
        try {
            JSONArray array = new JSONArray(raw);
            for (int i=0; i<array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                ItemModel item = new ItemModel(obj.getString("name"), obj.getString("desc"), obj.getString("location"));
                item.setKey(obj.getString("key"));
                item.setStatus(obj.getString("status"));
                list.add(item);
            }
        } catch (JSONException e) {
            // Keep the stored data untouched if it cannot be read.
            throw new IllegalStateException("تعذر قراءة البيانات المحلية", e);
        }
        return list;
    }
    private static void save(Context c, ArrayList<ItemModel> list) {
        JSONArray arr = new JSONArray();
        try {
            for (ItemModel item : list) {
                JSONObject obj = new JSONObject();
                obj.put("key", item.getKey());
                obj.put("name", item.getName());
                obj.put("desc", item.getDesc());
                obj.put("location", item.getLocation());
                obj.put("status", item.getStatus());
                arr.put(obj);
            }
        } catch (JSONException e) { throw new IllegalStateException(e); }
        if (!prefs(c).edit().putString(ITEMS, arr.toString()).commit()) {
            throw new IllegalStateException("تعذر حفظ البيانات المحلية");
        }
    }
    static void add(Context c, String name, String desc, String location) {
        ArrayList<ItemModel> list = load(c);
        list.add(0, item(name, desc, location, "Lost"));
        save(c, list);
    }
    static void update(Context c, String key, String status) {
        ArrayList<ItemModel> list = load(c);
        for (ItemModel item : list) {
            if (key.equals(item.getKey())) { item.setStatus(status); save(c, list); return; }
        }
        throw new IllegalStateException("العنصر غير موجود");
    }
    static void delete(Context c, String key) {
        ArrayList<ItemModel> list = load(c);
        if (!list.removeIf(item -> key.equals(item.getKey()))) {
            throw new IllegalStateException("العنصر غير موجود");
        }
        save(c, list);
    }
}

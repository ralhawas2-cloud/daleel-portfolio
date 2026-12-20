package com.example.daleel;

public class ItemModel {

    String name, desc, location;

    // 🔥 الإضافات
    String status;
    String key;

    public ItemModel(){}

    public ItemModel(String name, String desc, String location) {
        this.name = name;
        this.desc = desc;
        this.location = location;
        this.status = "Status Not Specified"; // قيمة افتراضية
    }

    public String getName() {
        return name;
    }

    public String getDesc() {
        return desc;
    }

    public String getLocation() {
        return location;
    }

    // 🔥 Getter & Setter للحالة
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // 🔥 Getter & Setter للمعرّف المحلي
    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }
}

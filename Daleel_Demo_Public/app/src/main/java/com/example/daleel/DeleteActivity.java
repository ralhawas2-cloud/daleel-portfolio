package com.example.daleel;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;

public class DeleteActivity extends AppCompatActivity {
    private final ArrayList<ItemModel> items = new ArrayList<>();
    private DeleteAdapter adapter;
    private TextView empty;
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (!CampusAuth.require(this)) return;
        setContentView(R.layout.activity_delete);
        UiInsets.apply(this);
        Toolbar toolbar = findViewById(R.id.myToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        RecyclerView rv = findViewById(R.id.rvDelete);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new DeleteAdapter(items,key -> {
            new AlertDialog.Builder(this).setTitle("حذف العنصر؟")
                .setMessage("سيحذف هذا السجل التجريبي من جهازك فقط.")
                .setNegativeButton("إلغاء",null)
                .setPositiveButton("حذف",(dialog,which) -> {
                    try {
                        DemoStore.delete(this,key);
                        refresh();
                        Toast.makeText(this,"تم الحذف محليًا",Toast.LENGTH_SHORT).show();
                    } catch (IllegalStateException e) { Toast.makeText(this,e.getMessage(),Toast.LENGTH_LONG).show(); }
                }).show();
        });
        rv.setAdapter(adapter);
        empty = findViewById(R.id.demoEmpty);
    }
    private void refresh() {
        items.clear(); items.addAll(DemoStore.load(this));
        adapter.notifyDataSetChanged();
        empty.setVisibility(items.isEmpty()?View.VISIBLE:View.GONE);
    }
    @Override protected void onResume() {
        super.onResume();
        if (isFinishing() || adapter == null || !CampusAuth.require(this)) return;
        try { refresh(); } catch (IllegalStateException e) { Toast.makeText(this,e.getMessage(),Toast.LENGTH_LONG).show(); }
    }
    @Override public boolean onSupportNavigateUp() { finish(); return true; }
}

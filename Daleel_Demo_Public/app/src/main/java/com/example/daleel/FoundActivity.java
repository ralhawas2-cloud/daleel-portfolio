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

public class FoundActivity extends AppCompatActivity {
    private final ArrayList<ItemModel> items = new ArrayList<>();
    private ItemAdapter adapter;
    private TextView empty;
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (!CampusAuth.require(this)) return;
        setContentView(R.layout.activity_found);
        UiInsets.apply(this);
        Toolbar toolbar = findViewById(R.id.myToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        RecyclerView rv = findViewById(R.id.rvFoundList);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ItemAdapter(items);
        rv.setAdapter(adapter);
        empty = findViewById(R.id.demoEmpty);
        adapter.setOnStatusClickListener(item -> {
            String[] labels = {"مفقود","تم العثور عليه","تم الاستلام"};
            String[] values = {"Lost","Found","Received"};
            new AlertDialog.Builder(this).setTitle("تحديث حالة العنصر")
                .setItems(labels,(dialog,which) -> {
                    try {
                        DemoStore.update(this,item.getKey(),values[which]);
                        refresh();
                        Toast.makeText(this,"تم تحديث الحالة محليًا",Toast.LENGTH_SHORT).show();
                    } catch (IllegalStateException e) { Toast.makeText(this,e.getMessage(),Toast.LENGTH_LONG).show(); }
                }).setNegativeButton("إلغاء",null).show();
        });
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

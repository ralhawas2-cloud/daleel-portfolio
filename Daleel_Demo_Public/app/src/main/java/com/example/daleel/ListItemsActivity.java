package com.example.daleel;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;

public class ListItemsActivity extends AppCompatActivity {
    private final ArrayList<ItemModel> items = new ArrayList<>();
    private ItemAdapter adapter;
    private TextView empty;
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (!CampusAuth.require(this)) return;
        setContentView(R.layout.activity_list_items);
        UiInsets.apply(this);
        Toolbar toolbar = findViewById(R.id.myToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        RecyclerView rv = findViewById(R.id.rvItems);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ItemAdapter(items);
        rv.setAdapter(adapter);
        empty = findViewById(R.id.demoEmpty);
    }
    @Override protected void onResume() {
        super.onResume();
        if (isFinishing() || adapter == null || !CampusAuth.require(this)) return;
        try {
            items.clear(); items.addAll(DemoStore.load(this));
            adapter.notifyDataSetChanged();
            empty.setVisibility(items.isEmpty() ? View.VISIBLE : View.GONE);
        } catch (IllegalStateException e) { Toast.makeText(this,e.getMessage(),Toast.LENGTH_LONG).show(); }
    }
    @Override public boolean onSupportNavigateUp() { finish(); return true; }
}

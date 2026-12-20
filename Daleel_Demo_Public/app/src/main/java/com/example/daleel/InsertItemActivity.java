package com.example.daleel;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.os.Bundle;
import android.os.LocaleList;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import java.util.Locale;

public class InsertItemActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!CampusAuth.require(this)) return;
        setContentView(R.layout.activity_insert_item);
        UiInsets.apply(this);
        Toolbar toolbar = findViewById(R.id.myToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        EditText name = findViewById(R.id.etName);
        EditText desc = findViewById(R.id.etDesc);
        EditText location = findViewById(R.id.etLocation);
        Button save = findViewById(R.id.btnSave);
        LocaleList locales = new LocaleList(new Locale("ar","SA"), Locale.ENGLISH);
        for (EditText field : new EditText[]{name,desc,location}) field.setImeHintLocales(locales);
        save.setOnClickListener(v -> {
            String n = name.getText().toString().trim();
            String d = desc.getText().toString().trim();
            String l = location.getText().toString().trim();
            if (n.isEmpty() || d.isEmpty() || l.isEmpty()) {
                Toast.makeText(this,"املأ جميع الحقول",Toast.LENGTH_SHORT).show();
                return;
            }
            try {
                DemoStore.add(this,n,d,l);
                Toast.makeText(this,"تمت الإضافة محليًا",Toast.LENGTH_SHORT).show();
                finish();
            } catch (IllegalStateException e) {
                Toast.makeText(this,e.getMessage(),Toast.LENGTH_LONG).show();
            }
        });
    }
    @Override protected void onStart() { super.onStart(); if (!isFinishing()) CampusAuth.require(this); }
    @Override public boolean onSupportNavigateUp() { finish(); return true; }
}

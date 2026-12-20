package com.example.daleel;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    Button btnInsert, btnList, btnFound , btnDelete ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!CampusAuth.require(this)) return;
        setContentView(R.layout.activity_main);
        UiInsets.apply(this);

        findViewById(R.id.btnLogout).setOnClickListener(v -> CampusAuth.redirect(this));
        btnInsert = findViewById(R.id.btnInsert);
        btnList = findViewById(R.id.btnList);
        btnFound = findViewById(R.id.btnFound);
        btnDelete = findViewById(R.id.btnDelete);


        btnInsert.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, InsertItemActivity.class));
        });

        btnList.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ListItemsActivity.class));
        });

        btnFound.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, FoundActivity.class));
        });
        btnDelete.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, DeleteActivity.class));
        });

}    @Override protected void onStart() {
        super.onStart();
        if (!isFinishing()) CampusAuth.require(this);
    }
}
package com.example.daleel;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.text.method.PasswordTransformationMethod;
import androidx.appcompat.app.AppCompatActivity;

public class AuthActivity extends AppCompatActivity {
    private static final String SAMPLE_EMAIL = "demo@stu.qu.edu.sa";
    private static final String SAMPLE_PASSWORD = "Demo1234";
    private boolean creating = false;
    private EditText email, password;
    private TextView title, subtitle, status;
    private Button submit, switchMode;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (DemoStore.signedIn(this)) { enter(); return; }
        setContentView(R.layout.activity_auth);
        UiInsets.apply(this);
        email = findViewById(R.id.authEmail);
        password = findViewById(R.id.authPassword);
        title = findViewById(R.id.authTitle);
        subtitle = findViewById(R.id.authSubtitle);
        status = findViewById(R.id.authStatus);
        submit = findViewById(R.id.authSubmit);
        switchMode = findViewById(R.id.authSwitch);
        email.setText(SAMPLE_EMAIL);
        password.setText(SAMPLE_PASSWORD);
        CheckBox show = findViewById(R.id.authShowPassword);
        show.setOnCheckedChangeListener((b, checked) -> {
            password.setTransformationMethod(checked ? null : PasswordTransformationMethod.getInstance());
            password.setSelection(password.length());
        });
        switchMode.setOnClickListener(v -> {
            creating = !creating;
            title.setText(creating ? "إنشاء حساب" : "تسجيل الدخول");
            subtitle.setText(creating ? "محاكاة إنشاء حساب بالبريد الجامعي." : "مرحبًا بك في دليل — نسخة العرض.");
            submit.setText(creating ? "إنشاء حساب تجريبي" : "تسجيل الدخول التجريبي");
            switchMode.setText(creating ? "لديك حساب؟ تسجيل الدخول" : "ليس لديك حساب؟ إنشاء حساب");
            status.setText("");
        });
        submit.setOnClickListener(v -> {
            if (!SAMPLE_EMAIL.equalsIgnoreCase(email.getText().toString().trim())
                || !SAMPLE_PASSWORD.equals(password.getText().toString())) {
                status.setText("استخدم الحساب التجريبي فقط: " + SAMPLE_EMAIL + " / " + SAMPLE_PASSWORD);
                return;
            }
            enter();
        });
        findViewById(R.id.authDemoEntry).setOnClickListener(v -> enter());
    }
    private void enter() {
        DemoStore.setSignedIn(this, true);
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}

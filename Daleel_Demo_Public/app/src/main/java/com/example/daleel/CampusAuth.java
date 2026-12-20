package com.example.daleel;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

/** A simulated local session, not campus authentication. */
final class CampusAuth {
    private CampusAuth() {}
    static boolean require(AppCompatActivity a) {
        if (DemoStore.signedIn(a)) return true;
        redirect(a);
        return false;
    }
    static void redirect(AppCompatActivity a) {
        DemoStore.setSignedIn(a, false);
        Intent intent = new Intent(a, AuthActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        a.startActivity(intent);
        a.finish();
    }
}

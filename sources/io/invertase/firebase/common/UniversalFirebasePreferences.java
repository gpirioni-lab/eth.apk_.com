package io.invertase.firebase.common;

import android.content.SharedPreferences;
import io.invertase.firebase.app.ReactNativeFirebaseApp;

public class UniversalFirebasePreferences {
    private static UniversalFirebasePreferences sharedInstance = new UniversalFirebasePreferences();
    private SharedPreferences preferences;

    public static UniversalFirebasePreferences getSharedInstance() {
        return sharedInstance;
    }

    public void setStringValue(String str, String str2) {
        getPreferences().edit().putString(str, str2).apply();
    }

    public String getStringValue(String str, String str2) {
        return getPreferences().getString(str, str2);
    }

    public SharedPreferences.Editor remove(String str) {
        return getPreferences().edit().remove(str);
    }

    private SharedPreferences getPreferences() {
        if (this.preferences == null) {
            this.preferences = ReactNativeFirebaseApp.getApplicationContext().getSharedPreferences("io.invertase.firebase", 0);
        }
        return this.preferences;
    }
}

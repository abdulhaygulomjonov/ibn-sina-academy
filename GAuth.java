package __PKG__;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;

import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.auth.api.identity.Identity;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;

import java.util.ArrayList;
import java.util.List;

/**
 * Google bilan kirish (Android'ning o'z Google Authorization oynasi orqali).
 * Natija JS ga window.__gTok(ok, token, expiresSec, xato) ko'rinishida qaytadi.
 * Token faqat Drive "appDataFolder" va email uchun: ilovaning yashirin zaxira joyi.
 */
final class GAuth {
    static final int REQ = 9101;
    static final int REQ_PICK = 9102;
    private static boolean interactive = false;

    static void authorize(final Activity a, boolean inter) {
        interactive = inter;
        try {
            List<Scope> sc = new ArrayList<>();
            sc.add(new Scope("https://www.googleapis.com/auth/drive.appdata"));
            sc.add(new Scope("https://www.googleapis.com/auth/userinfo.email"));
            AuthorizationRequest.Builder rb = AuthorizationRequest.builder().setRequestedScopes(sc);
            String acc = a.getSharedPreferences("gauth", 0).getString("acc", "");
            if (acc != null && acc.length() > 0) rb.setAccount(new Account(acc, "com.google"));
            AuthorizationRequest req = rb.build();
            Identity.getAuthorizationClient(a).authorize(req)
                    .addOnSuccessListener(new OnSuccessListener<AuthorizationResult>() {
                        @Override
                        public void onSuccess(AuthorizationResult r) {
                            try {
                                if (r.hasResolution()) {
                                    if (!interactive) {
                                        done(a, false, "", "NEEDUI");
                                        return;
                                    }
                                    PendingIntent pi = r.getPendingIntent();
                                    a.startIntentSenderForResult(pi.getIntentSender(), REQ, null, 0, 0, 0);
                                } else {
                                    String t = r.getAccessToken();
                                    if (t == null || t.length() == 0) done(a, false, "", "Google token bermadi");
                                    else done(a, true, t, "");
                                }
                            } catch (Throwable t) {
                                done(a, false, "", "Google oynasini ochib bo‘lmadi");
                            }
                        }
                    })
                    .addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(Exception e) {
                            String m = e == null ? "" : String.valueOf(e.getMessage());
                            done(a, false, "", "Google xatosi [" + (e == null ? "null" : e.getClass().getSimpleName()) + "]: " + m + " APK: " + fp(a));
                        }
                    });
        } catch (Throwable t) {
            done(a, false, "", "Google xizmati topilmadi (Play Services kerak)");
        }
    }

    /** Qurilmadagi Google akkauntlar ro'yxatini ko'rsatadi; tanlangach authorize() chaqiriladi. */
    static void pick(Activity a) {
        Intent i = null;
        try {
            Class<?> bc = Class.forName("com.google.android.gms.common.AccountPicker$AccountChooserOptions$Builder");
            Object b = bc.getConstructor().newInstance();
            bc.getMethod("setAllowableAccountsTypes", List.class).invoke(b, java.util.Arrays.asList("com.google"));
            bc.getMethod("setAlwaysShowAccountPicker", boolean.class).invoke(b, true);
            Object opts = bc.getMethod("build").invoke(b);
            Class<?> oc = Class.forName("com.google.android.gms.common.AccountPicker$AccountChooserOptions");
            Class<?> ap = Class.forName("com.google.android.gms.common.AccountPicker");
            i = (Intent) ap.getMethod("newChooseAccountIntent", oc).invoke(null, opts);
        } catch (Throwable t) {
            i = null;
        }
        try {
            if (i == null) {
                i = AccountManager.newChooseAccountIntent(null, null, new String[]{"com.google"}, null, null, null, null);
            }
            a.startActivityForResult(i, REQ_PICK);
        } catch (Throwable t) {
            done(a, false, "", "Akkaunt tanlash oynasini ochib bo‘lmadi");
        }
    }

    static void onPick(Activity a, int resultCode, Intent data) {
        String name = null;
        if (resultCode == Activity.RESULT_OK && data != null) name = data.getStringExtra(AccountManager.KEY_ACCOUNT_NAME);
        if (name == null || name.length() == 0) {
            done(a, false, "", "Akkaunt tanlanmadi");
            return;
        }
        a.getSharedPreferences("gauth", 0).edit().putString("acc", name).apply();
        authorize(a, true);
    }

    static String fp(Activity a) {
        try {
            String pkg = a.getPackageName();
            android.content.pm.PackageManager pm = a.getPackageManager();
            android.content.pm.Signature[] sg;
            if (android.os.Build.VERSION.SDK_INT >= 28) {
                sg = pm.getPackageInfo(pkg, android.content.pm.PackageManager.GET_SIGNING_CERTIFICATES).signingInfo.getApkContentsSigners();
            } else {
                sg = pm.getPackageInfo(pkg, android.content.pm.PackageManager.GET_SIGNATURES).signatures;
            }
            byte[] d = java.security.MessageDigest.getInstance("SHA-1").digest(sg[0].toByteArray());
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < d.length; i++) {
                if (i > 0) sb.append(' ');
                sb.append(String.format("%02X", d[i] & 0xff));
            }
            return pkg + " " + sb;
        } catch (Throwable t) {
            return "fp xato";
        }
    }

    static void onResult(Activity a, int resultCode, Intent data) {
        try {
            if (resultCode != Activity.RESULT_OK || data == null) {
                String info = "kod: " + resultCode + ", data: " + (data == null ? "yoq" : "bor");
                if (data != null) {
                    try {
                        Identity.getAuthorizationClient(a).getAuthorizationResultFromIntent(data);
                    } catch (com.google.android.gms.common.api.ApiException ae) {
                        info += ", status: " + ae.getStatusCode() + " " + ae.getStatusCode();
                        info += " " + String.valueOf(ae.getMessage());
                    } catch (Throwable t2) {
                        info += ", " + t2.getClass().getSimpleName() + " " + String.valueOf(t2.getMessage());
                    }
                    try {
                        android.os.Bundle b = data.getExtras();
                        if (b != null) {
                            for (String k : b.keySet()) info += " | " + k + "=" + String.valueOf(b.get(k));
                        }
                    } catch (Throwable t3) {
                    }
                }
                done(a, false, "", "Kirish bekor qilindi (" + info + ") APK: " + fp(a));
                return;
            }
            AuthorizationResult r = Identity.getAuthorizationClient(a).getAuthorizationResultFromIntent(data);
            String t = r.getAccessToken();
            if (t == null || t.length() == 0) done(a, false, "", "Google token bermadi");
            else done(a, true, t, "");
        } catch (Throwable t) {
            done(a, false, "", "Google xatosi: " + t.getMessage());
        }
    }

    private static String q(String s) {
        return "'" + s.replace("\\", "\\\\").replace("'", "\\'").replace("\n", " ") + "'";
    }

    private static void done(final Activity a, boolean ok, String token, String err) {
        final String js = "try{window.__gTok&&window.__gTok(" + (ok ? "true" : "false") + "," + q(token) + ",3000," + q(err) + ")}catch(e){}";
        a.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                try {
                    ((MainActivity) a).getBridge().getWebView().evaluateJavascript(js, null);
                } catch (Throwable t) {
                }
            }
        });
    }
}

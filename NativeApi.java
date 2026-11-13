package __PKG__;

import android.app.Activity;
import android.webkit.JavascriptInterface;

/** JS dan chaqiriladigan yagona ko'prik: faqat Google bilan kirish. */
public class NativeApi {
    private final Activity a;

    NativeApi(Activity a) {
        this.a = a;
    }

    @JavascriptInterface
    public void gAuth(final boolean interactive) {
        a.runOnUiThread(new Runnable() {
            @Override public void run() { GAuth.authorize(a, interactive); }
        });
    }

    /** Qurilmadagi Google akkauntlar ro'yxatini ochadi. */
    @JavascriptInterface
    public void gPick() {
        a.runOnUiThread(new Runnable() {
            @Override public void run() { GAuth.pick(a); }
        });
    }
}

package __PKG__;

import android.content.Intent;
import android.os.Bundle;

import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Hech qanday ruxsat so'ralmaydi: faqat Google bilan kirish ko'prigi ulanadi
        getBridge().getWebView().addJavascriptInterface(new NativeApi(this), "AndroidAuth");
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == GAuth.REQ_PICK) {
            GAuth.onPick(this, resultCode, data);
            return;
        }
        if (requestCode == GAuth.REQ) {
            GAuth.onResult(this, resultCode, data);
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }
}

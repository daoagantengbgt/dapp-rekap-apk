package id.dapp.rekap;

import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (bridge != null && bridge.getWebView() != null) {
                    bridge.getWebView().evaluateJavascript(
                        "(function() {" +
                        "  var m = document.getElementById('imgModal');" +
                        "  if (m && m.classList.contains('active')) {" +
                        "    if (typeof tutupPratinjau === 'function') tutupPratinjau();" +
                        "    else { m.classList.remove('active'); document.body.classList.remove('modal-open'); }" +
                        "    return 'CLOSED_PREVIEW';" +
                        "  }" +
                        "  var em = document.getElementById('exitModal');" +
                        "  if (em && em.classList.contains('active')) {" +
                        "    if (typeof stayOnPage === 'function') stayOnPage();" +
                        "    else em.classList.remove('active');" +
                        "    return 'CLOSED_EXIT_MODAL';" +
                        "  }" +
                        "  return 'ALLOW_EXIT';" +
                        "})()",
                        result -> {
                            if (result != null && result.contains("ALLOW_EXIT")) {
                                finish();
                            }
                        }
                    );
                } else {
                    finish();
                }
            }
        });
    }
}

package android.webkit;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Environment;
import android.os.Message;
import android.os.RemoteException;
import android.view.InputEvent;
import android.view.KeyEvent;
import com.vivo.common.utils.VLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import vivo.app.nightmode.NightModeController;

/* loaded from: classes4.dex */
public class NightWebviewClient extends WebViewClient {
    private static final String SP_NIGHT_MODE_CSS_PATH = "system/etc/night.css";
    private static final String TAG = "NightWebviewClient";
    private String cssString = null;
    private WebViewClient mOriginClient;
    private WebView mWebview;

    public NightWebviewClient(WebView webView, WebViewClient client) {
        this.mOriginClient = client;
        this.mWebview = webView;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, String url) {
        if (this.mOriginClient == null) {
            return false;
        }
        return this.mOriginClient.shouldOverrideUrlLoading(view, url);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
        if (this.mOriginClient == null) {
            return false;
        }
        return this.mOriginClient.shouldOverrideUrlLoading(view, request);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        if (this.mOriginClient == null) {
            return;
        }
        this.mOriginClient.onPageStarted(view, url, favicon);
        if (NightModeController.getInstance().isSupportVivoNightMode() && NightModeController.getInstance().isNightMode()) {
            loadNightCss();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        if (this.mOriginClient == null) {
            return;
        }
        this.mOriginClient.onPageFinished(view, url);
        if (NightModeController.getInstance().isSupportVivoNightMode() && NightModeController.getInstance().isNightMode()) {
            loadNightCss();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        if (this.mOriginClient == null) {
            return;
        }
        this.mOriginClient.onLoadResource(view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView view, String url) {
        if (this.mOriginClient == null) {
            return;
        }
        this.mOriginClient.onPageCommitVisible(view, url);
        if (NightModeController.getInstance().isSupportVivoNightMode() && NightModeController.getInstance().isNightMode()) {
            loadNightCss();
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        if (this.mOriginClient == null) {
            return null;
        }
        return this.mOriginClient.shouldInterceptRequest(view, url);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
        if (this.mOriginClient == null) {
            return null;
        }
        return this.mOriginClient.shouldInterceptRequest(view, request);
    }

    @Override // android.webkit.WebViewClient
    public void onTooManyRedirects(WebView view, Message cancelMsg, Message continueMsg) {
        if (this.mOriginClient == null) {
            return;
        }
        this.mOriginClient.onTooManyRedirects(view, cancelMsg, continueMsg);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
        if (this.mOriginClient == null) {
            return;
        }
        this.mOriginClient.onReceivedError(view, errorCode, description, failingUrl);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
        if (this.mOriginClient == null) {
            return;
        }
        this.mOriginClient.onReceivedError(view, request, error);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
        if (this.mOriginClient == null) {
            return;
        }
        this.mOriginClient.onReceivedHttpError(view, request, errorResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView view, Message dontResend, Message resend) {
        if (this.mOriginClient == null) {
            return;
        }
        this.mOriginClient.onFormResubmission(view, dontResend, resend);
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView view, String url, boolean isReload) {
        if (this.mOriginClient == null) {
            return;
        }
        this.mOriginClient.doUpdateVisitedHistory(view, url, isReload);
        if (NightModeController.getInstance().isSupportVivoNightMode() && NightModeController.getInstance().isNightMode()) {
            loadNightCss();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
        if (this.mOriginClient == null) {
            return;
        }
        this.mOriginClient.onReceivedSslError(view, handler, error);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView view, ClientCertRequest request) {
        if (this.mOriginClient == null) {
            return;
        }
        this.mOriginClient.onReceivedClientCertRequest(view, request);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView view, HttpAuthHandler handler, String host, String realm) {
        if (this.mOriginClient == null) {
            return;
        }
        this.mOriginClient.onReceivedHttpAuthRequest(view, handler, host, realm);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView view, KeyEvent event) {
        if (this.mOriginClient == null) {
            return false;
        }
        return this.mOriginClient.shouldOverrideKeyEvent(view, event);
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView view, KeyEvent event) {
        if (this.mOriginClient == null) {
            return;
        }
        this.mOriginClient.onUnhandledKeyEvent(view, event);
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledInputEvent(WebView view, InputEvent event) {
        if (this.mOriginClient == null) {
            return;
        }
        this.mOriginClient.onUnhandledInputEvent(view, event);
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView view, float oldScale, float newScale) {
        if (this.mOriginClient == null) {
            return;
        }
        this.mOriginClient.onScaleChanged(view, oldScale, newScale);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView view, String realm, String account, String args) {
        if (this.mOriginClient == null) {
            return;
        }
        this.mOriginClient.onReceivedLoginRequest(view, realm, account, args);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
        if (this.mOriginClient == null) {
            return false;
        }
        return this.mOriginClient.onRenderProcessGone(view, detail);
    }

    @Override // android.webkit.WebViewClient
    public void onSafeBrowsingHit(WebView view, WebResourceRequest request, int threatType, SafeBrowsingResponse callback) {
        if (this.mOriginClient == null) {
            return;
        }
        this.mOriginClient.onSafeBrowsingHit(view, request, threatType, callback);
    }

    private void loadNightCss() {
        if (this.cssString == null) {
            this.cssString = getCssString();
        }
        this.mWebview.setWebViewLoadNightCss(true);
        this.mWebview.loadUrl("javascript:" + this.cssString);
        this.mWebview.evaluateJavascript("javascript:openVivoNightMode()", null);
        VLog.d(TAG, "load night css");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004c -> B:27:0x005f). Please report as a decompilation issue!!! */
    private String getCssString() throws RemoteException, IOException {
        String result = NightModeController.getInstance().getNightCssString();
        if (result != null) {
            VLog.d(TAG, "use online NightCss  ");
            return result;
        }
        VLog.d(TAG, "use local NightCss  ");
        InputStream is = null;
        try {
        } catch (IOException e) {
            VLog.e(TAG, "getCssString close", e);
        }
        try {
            try {
                File cssFile = Environment.buildPath(Environment.getRootDirectory(), "etc", "night.css");
                is = new FileInputStream(cssFile);
                byte[] bArr = new byte[0];
                byte[] buffer = new byte[is.available()];
                is.read(buffer);
                result = new String(buffer);
                is.close();
            } catch (Exception e2) {
                VLog.e(TAG, "getCssString", e2);
                if (is != null) {
                    is.close();
                }
            }
            return result;
        } catch (Throwable th) {
            if (is != null) {
                try {
                    is.close();
                } catch (IOException e3) {
                    VLog.e(TAG, "getCssString close", e3);
                }
            }
            throw th;
        }
    }

    WebViewClient getOriginClient() {
        return this.mOriginClient;
    }
}

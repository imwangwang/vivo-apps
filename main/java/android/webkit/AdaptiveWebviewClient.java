package android.webkit;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.InputEvent;
import android.view.KeyEvent;
import vivo.app.adaptiveui.manager.AdaptiveUiManager;

/* loaded from: classes4.dex */
public class AdaptiveWebviewClient extends WebViewClient {
    private String mEvaluateString = null;
    private WebViewClient mOriginClient;
    private WebView mWebview;

    public AdaptiveWebviewClient(WebView webView, WebViewClient client) {
        this.mOriginClient = null;
        this.mWebview = null;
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
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        if (this.mOriginClient == null) {
            return;
        }
        this.mOriginClient.onPageFinished(view, url);
        loadAdaptiveScript();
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

    private void getAdaptiveContent() {
        if (this.mEvaluateString == null) {
            this.mEvaluateString = AdaptiveUiManager.getInstance().getWebViewEvaluateString();
            AdaptiveUiManager.getInstance().debugWebView("loadAdaptiveContent, mEvaluateString = " + this.mEvaluateString);
        }
    }

    private void enableAdaptiveScript() {
        if (this.mEvaluateString != null && this.mWebview != null) {
            this.mWebview.evaluateJavascript(this.mEvaluateString, null);
        }
    }

    private void disableAdaptiveScript() {
        if (this.mEvaluateString != null && this.mWebview != null) {
            this.mWebview.evaluateJavascript(this.mEvaluateString, null);
            this.mWebview.evaluateJavascript("window.disableAdaptiveLayoutStyle()", null);
        }
    }

    private void loadAdaptiveScript() {
        getAdaptiveContent();
        if (!AdaptiveUiManager.getInstance().isWebViewNeedRestoreToNormal()) {
            enableAdaptiveScript();
        } else {
            disableAdaptiveScript();
        }
    }
}

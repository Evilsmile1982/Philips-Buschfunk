
package com.philips.buschfunk;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient.FileChooserParams;
import android.content.Intent;
import android.net.Uri;

public class MainActivity extends Activity {

    private WebView webView;

    private ValueCallback<Uri[]> dateiAuswahlCallback;

    private static final int DATEI_AUSWAHL_CODE = 1001;

    private static final String APP_URL =
        "https://evilsmile1982.github.io/Philips-Buschfunk/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        webView = new WebView(this);
        setContentView(webView);

        WebSettings settings = webView.getSettings();

        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);

        webView.setWebViewClient(new WebViewClient() {

            @Override
            public boolean shouldOverrideUrlLoading(
                WebView view,
                android.webkit.WebResourceRequest request
            ) {
                Uri uri = request.getUrl();

                if ("https".equals(uri.getScheme()) &&
                    uri.getHost() != null &&
                    uri.getHost().equals("evilsmile1982.github.io")) {
                    return false;
                }

                try {
                    Intent intent = new Intent(
                        Intent.ACTION_VIEW,
                        uri
                    );

                    startActivity(intent);

                } catch (Exception e) {
                    // Link konnte nicht geöffnet werden.
                }

                return true;
            }
        });

        webView.setWebChromeClient(new WebChromeClient() {

            @Override
            public boolean onShowFileChooser(
                WebView webView,
                ValueCallback<Uri[]> filePathCallback,
                FileChooserParams fileChooserParams
            ) {

                // Alte Auswahl sicher beenden
                if (dateiAuswahlCallback != null) {
                    dateiAuswahlCallback.onReceiveValue(null);
                }

                dateiAuswahlCallback = filePathCallback;

                try {
                    Intent intent =
                        fileChooserParams.createIntent();

                    startActivityForResult(
                        Intent.createChooser(
                            intent,
                            "Profilbild auswählen"
                        ),
                        DATEI_AUSWAHL_CODE
                    );

                    return true;

                } catch (Exception e) {

                    dateiAuswahlCallback = null;
                    return false;
                }
            }
        });

        webView.loadUrl(APP_URL);
    }

    @Override
    protected void onActivityResult(
        int requestCode,
        int resultCode,
        Intent data
    ) {
        super.onActivityResult(
            requestCode,
            resultCode,
            data
        );

        if (requestCode == DATEI_AUSWAHL_CODE) {

            if (dateiAuswahlCallback == null) {
                return;
            }

            Uri[] ergebnis = null;

            if (resultCode == Activity.RESULT_OK && data != null) {

                if (data.getClipData() != null) {

                    int anzahl = data.getClipData().getItemCount();

                    ergebnis = new Uri[anzahl];

                    for (int i = 0; i < anzahl; i++) {
                        ergebnis[i] =
                            data.getClipData().getItemAt(i).getUri();
                    }

                } else if (data.getData() != null) {

                    ergebnis = new Uri[] {
                        data.getData()
                    };
                }
            }

            dateiAuswahlCallback.onReceiveValue(ergebnis);
            dateiAuswahlCallback = null;
        }
    }

    @Override
    public void onBackPressed() {

        if (webView != null && webView.canGoBack()) {
            webView.goBack();

        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {

        if (dateiAuswahlCallback != null) {
            dateiAuswahlCallback.onReceiveValue(null);
            dateiAuswahlCallback = null;
        }

        if (webView != null) {
            webView.destroy();
        }

        super.onDestroy();
    }
}

package ua.sudokuformom;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  WebView view = new WebView(this);
  view.setBackgroundColor(0xfff8f5e9);
  view.getSettings().setJavaScriptEnabled(true);
  view.getSettings().setDomStorageEnabled(true);
  view.getSettings().setAllowFileAccess(false);
  view.getSettings().setAllowContentAccess(false);
  view.setWebChromeClient(new WebChromeClient());
  view.setWebViewClient(new WebViewClient());
  setContentView(view);
  view.loadUrl("file:///android_asset/index.html");
 }
}
package app.zhiwu.mobile;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.widget.FrameLayout;
import android.widget.ImageView;

import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

import org.json.JSONObject;

import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    private static final int LIGHT_BACKGROUND = Color.rgb(245, 247, 243);
    private static final int DARK_BACKGROUND = Color.rgb(20, 28, 25);

    private FrameLayout nativeSplashView;
    private boolean nativeSplashHidden = false;
    private static final int CREATE_EXPORT_REQUEST = 601;
    private String pendingExportText;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showNativeSplash();
        applyEdgeToEdge();
        prepareWebView();
    }

    @Override
    public void onResume() {
        super.onResume();
        applyEdgeToEdge();
        prepareWebView();
    }

    private void applyEdgeToEdge() {
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        getWindow().setStatusBarColor(Color.TRANSPARENT);
        getWindow().setNavigationBarColor(Color.TRANSPARENT);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            getWindow().setNavigationBarDividerColor(Color.TRANSPARENT);
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            getWindow().setStatusBarContrastEnforced(false);
            getWindow().setNavigationBarContrastEnforced(false);
        }

        updateSystemBarIconStyle(isSystemDark());
    }

    private void prepareWebView() {
        if (getBridge() == null || getBridge().getWebView() == null) {
            return;
        }

        getBridge().getWebView().setVerticalScrollBarEnabled(false);
        getBridge().getWebView().setHorizontalScrollBarEnabled(false);
        getBridge().getWebView().setOverScrollMode(View.OVER_SCROLL_NEVER);
        getBridge().getWebView().setBackgroundColor(Color.TRANSPARENT);
        getBridge().getWebView().addJavascriptInterface(new SystemBarsBridge(), "ZhiwuSystemBars");
        getBridge().getWebView().addJavascriptInterface(new NativeSplashBridge(), "ZhiwuNativeSplash");
        getBridge().getWebView().addJavascriptInterface(new FileExportBridge(), "ZhiwuFileExport");
    }

    private void updateSystemBarIconStyle(boolean darkMode) {
        WindowInsetsControllerCompat controller =
            new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());

        controller.setAppearanceLightStatusBars(!darkMode);
        controller.setAppearanceLightNavigationBars(!darkMode);
    }

    private boolean isSystemDark() {
        return (getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK)
            == Configuration.UI_MODE_NIGHT_YES;
    }

    private int dp(float value) {
        return Math.round(TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            value,
            getResources().getDisplayMetrics()
        ));
    }

    private void showNativeSplash() {
        if (nativeSplashView != null) {
            return;
        }

        boolean darkMode = isSystemDark();
        nativeSplashView = new FrameLayout(this);
        nativeSplashView.setClickable(true);
        nativeSplashView.setBackgroundColor(darkMode ? DARK_BACKGROUND : LIGHT_BACKGROUND);
        nativeSplashView.setAlpha(1f);

        ImageView brand = new ImageView(this);
        brand.setImageResource(darkMode
            ? R.drawable.native_splash_wordmark_dark
            : R.drawable.native_splash_wordmark_light);
        brand.setAdjustViewBounds(true);
        brand.setScaleType(ImageView.ScaleType.FIT_CENTER);

        nativeSplashView.addView(brand);

        nativeSplashView.post(() -> {
            int width = nativeSplashView.getWidth();
            int height = nativeSplashView.getHeight();
            int brandWidth = Math.min(Math.round(width * 0.52f), dp(280));
            int brandHeight = Math.round(brandWidth * 560f / 1400f);
            int top = Math.max(0, Math.round(height * 0.382f - brandHeight / 2f));

            FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(brandWidth, brandHeight);
            params.gravity = Gravity.TOP | Gravity.CENTER_HORIZONTAL;
            params.topMargin = top;
            brand.setLayoutParams(params);
        });

        ViewGroup decor = (ViewGroup) getWindow().getDecorView();
        decor.addView(nativeSplashView, new ViewGroup.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        ));

        nativeSplashView.postDelayed(this::hideNativeSplash, 4500);
    }

    private void hideNativeSplash() {
        if (nativeSplashHidden || nativeSplashView == null) {
            return;
        }

        nativeSplashHidden = true;
        nativeSplashView.animate()
            .alpha(0f)
            .setDuration(220)
            .setStartDelay(80)
            .setListener(new AnimatorListenerAdapter() {
                @Override
                public void onAnimationEnd(Animator animation) {
                    if (nativeSplashView == null) {
                        return;
                    }

                    ViewGroup parent = (ViewGroup) nativeSplashView.getParent();
                    if (parent != null) {
                        parent.removeView(nativeSplashView);
                    }
                    nativeSplashView = null;
                }
            })
            .start();
    }

    private class SystemBarsBridge {
        @JavascriptInterface
        public void setDarkMode(boolean darkMode) {
            runOnUiThread(() -> updateSystemBarIconStyle(darkMode));
        }
    }

    private class NativeSplashBridge {
        @JavascriptInterface
        public void hide() {
            runOnUiThread(() -> hideNativeSplash());
        }
    }

    private class FileExportBridge {
        @JavascriptInterface
        public void saveTextFile(String filename, String text, String mimeType) {
            runOnUiThread(() -> {
                try {
                    if (pendingExportText != null) {
                        dispatchExportResult(false, "请先完成当前导出");
                        return;
                    }
                    pendingExportText = text == null ? "" : text;
                    Intent intent = new Intent(Intent.ACTION_CREATE_DOCUMENT);
                    intent.addCategory(Intent.CATEGORY_OPENABLE);
                    intent.setType(normalizeMimeType(mimeType));
                    intent.putExtra(Intent.EXTRA_TITLE, filename == null ? "zhiwu-export.txt" : filename);
                    startActivityForResult(intent, CREATE_EXPORT_REQUEST);
                } catch (Exception error) {
                    pendingExportText = null;
                    dispatchExportResult(false, "导出失败，请稍后重试");
                }
            });
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != CREATE_EXPORT_REQUEST) return;

        String text = pendingExportText;
        pendingExportText = null;
        if (resultCode != Activity.RESULT_OK || data == null || data.getData() == null) {
            dispatchExportResult(false, "已取消导出");
            return;
        }
        if (text == null) {
            dispatchExportResult(false, "导出中断，请重新导出");
            return;
        }
        try {
            try (OutputStream output = getContentResolver().openOutputStream(data.getData(), "wt")) {
                if (output == null) throw new IllegalStateException("Cannot open export file");
                output.write(text.getBytes(StandardCharsets.UTF_8));
            }
            dispatchExportResult(true, "文件已保存，请妥善保管");
        } catch (Exception error) {
            dispatchExportResult(false, "导出失败，请检查保存位置后重试");
        }
    }

    private void dispatchExportResult(boolean success, String message) {
        if (getBridge() == null || getBridge().getWebView() == null) {
            return;
        }

        String detail = "{\"success\":" + success + ",\"message\":" + JSONObject.quote(message) + "}";
        String script = "window.dispatchEvent(new CustomEvent('zhiwu:export-result',{detail:" + detail + "}));";
        getBridge().getWebView().evaluateJavascript(script, null);
    }

    private String normalizeMimeType(String mimeType) {
        if (mimeType == null || mimeType.trim().isEmpty()) {
            return "text/plain";
        }

        return mimeType.split(";")[0].trim();
    }

}

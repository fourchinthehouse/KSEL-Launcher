package com.fourch.ksel;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.Window;

/**
 * KSEL home activity (slimmed for size:
 * legacy AppListView/Tasks/DialerView screens removed — the grid
 * covers them with real data; key/intent behavior preserved in KselView).
 */
public class KselLauncher extends Activity {
    private KselView ksel;
    private Drawable cachedBackground;

    public void onCreate(Bundle b) {
        super.onCreate(b);
        ksel = new KselView(this);
        ksel.setFocusable(true);
        ksel.requestFocus();
        try {
            cachedBackground = getWindow().getDecorView().getBackground();
        } catch (Exception e) {
            cachedBackground = null;
        }
        try {
            Window w = getWindow();
            Drawable wp = getWallpaper();
            w.setBackgroundDrawable(wp);
            applyWallpaperChrome(wp);
        } catch (Exception e) {
            Log.w("Launcher", "getWallpaper: " + e);
        }
        applyEndKeyDefault();
        switchToHome();
    }

    /** Pick light/dark UI chrome from wallpaper luminance (0..1). */
    private void applyWallpaperChrome(Drawable wp) {
        try {
            ksel.setChromeDark(wallpaperLuminance(wp) * 0.62f > 0.5f);
        } catch (Exception e) {
            // keep default light chrome
        }
    }

    private static float wallpaperLuminance(Drawable d) {
        try {
            if (d instanceof android.graphics.drawable.BitmapDrawable) {
                android.graphics.Bitmap b =
                        ((android.graphics.drawable.BitmapDrawable) d).getBitmap();
                if (b != null && !b.isRecycled()) {
                    int w = b.getWidth(), h = b.getHeight();
                    int step = Math.max(1, Math.min(w, h) / 48);
                    long sum = 0;
                    long n = 0;
                    for (int y = 0; y < h; y += step) {
                        for (int x = 0; x < w; x += step) {
                            int p = b.getPixel(x, y);
                            int r = (p >> 16) & 255;
                            int g = (p >> 8) & 255;
                            int bl = p & 255;
                            sum += (r * 2126L + g * 7152L + bl * 722L) / 10000L;
                            n++;
                        }
                    }
                    if (n > 0) return sum / (float) (n * 255);
                }
            }
        } catch (Exception e) {
            // fall through
        } catch (OutOfMemoryError e) {
            // fall through
        }
        return 0.3f;
    }

    private void applyEndKeyDefault() {
        try {
            String cur = Settings.System.getString(getContentResolver(), "end_button_behavior");
            if (cur == null) {
                Settings.System.putInt(getContentResolver(), "end_button_behavior", 3);
            }
        } catch (Exception e) {
            Log.w("Launcher", "END_BUTTON_BEHAVIOR default: " + e);
        }
    }

    public void switchToHome() {
        setContentView(ksel);
        ksel.requestFocus();
        ksel.setAlpha(0f);
        try {
            ksel.animate().alpha(1f).setDuration(350).start();
        } catch (Exception e) {
            ksel.setAlpha(1f);
        }
        ksel.onResumeView();
    }

    public void switchToApps() {
        setContentView(ksel);
        ksel.requestFocus();
        ksel.goToFirst();
    }

    protected void onNewIntent(Intent i) {
        super.onNewIntent(i);
        switchToHome();
    }

    protected void onResume() {
        super.onResume();
        if (ksel != null && ksel.getParent() != null) {
            try {
                applyWallpaperChrome(getWallpaper());
            } catch (Exception e) {
                // ignore
            }
            ksel.onResumeView();
        }
    }

    protected void onPause() {
        if (ksel != null) ksel.onPauseView();
        super.onPause();
    }
}

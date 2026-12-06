package com.samsung.oneui.viewer;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.widget.RemoteViews;

/** Style-aware multi-size home-screen widgets (4x2 Full, 4x1 Quick, 2x2 Compact) for Viewer. */
public class ViewerWidget extends AppWidgetProvider {

    public static final class Quick extends ViewerWidget {
        @Override int mode() { return 1; }
    }

    public static final class Compact extends ViewerWidget {
        @Override int mode() { return 2; }
    }

    int mode() { return 0; }

    @Override public void onUpdate(Context c, AppWidgetManager mgr, int[] appWidgetIds) {
        RemoteViews rv = build(c, mode());
        for (int id : appWidgetIds) mgr.updateAppWidget(id, rv);
    }

    static void updateAll(Context c) {
        if (c == null) return;
        try {
            AppWidgetManager mgr = AppWidgetManager.getInstance(c);
            if (mgr == null) return;
            updateProvider(c, mgr, ViewerWidget.class, 0);
            updateProvider(c, mgr, Quick.class, 1);
            updateProvider(c, mgr, Compact.class, 2);
        } catch (Throwable ignored) {}
    }

    private static void updateProvider(Context c, AppWidgetManager mgr, Class<?> cls, int mode) {
        int[] ids = mgr.getAppWidgetIds(new ComponentName(c, cls));
        if (ids != null && ids.length > 0) mgr.updateAppWidget(ids, build(c, mode));
    }

    static RemoteViews build(Context c, int mode) {
        int layout = mode == 1 ? R.layout.widget_viewer_quick
                : (mode == 2 ? R.layout.widget_viewer_compact : R.layout.widget_viewer);
        RemoteViews rv = new RemoteViews(c.getPackageName(), layout);

        SharedPreferences p = c.getSharedPreferences("viewer_prefs", Context.MODE_PRIVATE);
        String style = p.getString("app_style", "prism");
        boolean isE = "google".equals(style);
        boolean isG = "oneui".equals(style);
        String theme = p.getString("theme", "system");
        boolean dark;
        if ("dark".equals(theme)) dark = true;
        else if ("light".equals(theme)) dark = false;
        else if (isE) dark = true;
        else dark = (c.getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;

        int bgRes = isE ? (dark ? R.drawable.widget_bg_android_dark : R.drawable.widget_bg_android_light)
                : (isG ? (dark ? R.drawable.widget_bg_oneui_dark : R.drawable.widget_bg_oneui_light)
                : R.drawable.widget_bg_glass);
        rv.setInt(R.id.vw_root, "setBackgroundResource", bgRes);

        int fg = (!isE && !isG) ? 0xFFFFFFFF : (dark ? 0xFFE3E7EE : 0xFF1A1C1E);
        int fg2 = (!isE && !isG) ? 0xFFB8C4D8 : (dark ? 0xFFA2ABB8 : 0xFF5F6368);
        int acc = isE ? (dark ? 0xFFA8C7FA : 0xFF1A73E8) : Ui.resolveAccent(c, Ui.accentKey(p));
        rv.setTextColor(R.id.vw_brand, mode == 0 ? fg : acc);
        rv.setTextColor(R.id.vw_r1, fg);
        rv.setTextColor(R.id.vw_open, acc);
        if (mode != 1) rv.setTextColor(R.id.vw_sub, fg2);
        if (mode == 0) rv.setTextColor(R.id.vw_r2, fg2);

        PendingIntent openPi = PendingIntent.getActivity(c, 500 + mode,
                new Intent(c, MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP),
                PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
        rv.setOnClickPendingIntent(R.id.vw_root, openPi);
        rv.setOnClickPendingIntent(R.id.vw_open, openPi);
        return rv;
    }
}

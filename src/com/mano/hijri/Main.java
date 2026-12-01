package com.mano.hijri;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.icu.util.Calendar;
import android.icu.util.IslamicCalendar;
import android.os.Bundle;
import android.text.*;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.util.Date;

public class Main extends Activity {
    static final int BG = Color.parseColor("#04140E"), CARD = Color.parseColor("#0C2E22"), GD = Color.parseColor("#FDE68A"), TXT = Color.parseColor("#EFFFF6"), SUB = Color.parseColor("#86B9A2");
    static final String[] HM = {"محرم", "صفر", "ربيع الأول", "ربيع الآخر", "جمادى الأولى", "جمادى الآخرة", "رجب", "شعبان", "رمضان", "شوال", "ذو القعدة", "ذو الحجة"};
    static final String[] GM = {"يناير", "فبراير", "مارس", "أبريل", "مايو", "يونيو", "يوليو", "أغسطس", "سبتمبر", "أكتوبر", "نوفمبر", "ديسمبر"};
    static final String[] WD = {"الأحد", "الاثنين", "الثلاثاء", "الأربعاء", "الخميس", "الجمعة", "السبت"};
    EditText gd, gm, gy, hd, hm, hy; TextView today, res1, res2; boolean busy;

    int dp(int v) { return (int) (v * getResources().getDisplayMetrics().density); }
    GradientDrawable bg(int c, int r) { GradientDrawable g = new GradientDrawable(); g.setColor(c); g.setCornerRadius(dp(r)); return g; }
    TextView tv(String s, int size, int color, boolean bold) { TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color); if (bold) t.setTypeface(Typeface.DEFAULT_BOLD); return t; }
    LinearLayout.LayoutParams lp(int top) { LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2); p.topMargin = dp(top); return p; }
    EditText num(int w) { EditText e = new EditText(this); e.setInputType(InputType.TYPE_CLASS_NUMBER); e.setSingleLine(true); e.setTextColor(TXT); e.setTextSize(18); e.setGravity(Gravity.CENTER); e.setBackground(bg(CARD, 12)); e.setPadding(dp(4), dp(10), dp(4), dp(10)); e.setLayoutDirection(View.LAYOUT_DIRECTION_LTR); return e; }
    IslamicCalendar ic() { IslamicCalendar c = new IslamicCalendar(); c.setCalculationType(IslamicCalendar.CalculationType.ISLAMIC_UMALQURA); return c; }

    String hs(IslamicCalendar c) { return c.get(Calendar.DAY_OF_MONTH) + " " + HM[c.get(Calendar.MONTH)] + " " + c.get(Calendar.YEAR) + " هـ"; }
    String gs(Calendar c) { return WD[c.get(Calendar.DAY_OF_WEEK) - 1] + " " + c.get(Calendar.DAY_OF_MONTH) + " " + GM[c.get(Calendar.MONTH)] + " " + c.get(Calendar.YEAR) + " م"; }

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        ScrollView sv = new ScrollView(this); sv.setBackgroundColor(BG); sv.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        LinearLayout c = new LinearLayout(this); c.setOrientation(LinearLayout.VERTICAL); c.setPadding(dp(16), dp(40), dp(16), dp(40)); sv.addView(c);
        c.addView(tv("🗓️ التاريخ الهجري", 28, GD, true)); c.addView(tv("حوّل بين الهجري والميلادي في الاتجاهين", 14, SUB, false));
        today = tv("", 17, TXT, true); today.setLineSpacing(0, 1.3f); today.setPadding(dp(16), dp(16), dp(16), dp(16)); today.setBackground(bg(Color.parseColor("#0F5132"), 20)); c.addView(today, lp(14));
        c.addView(tv("من ميلادي إلى هجري", 16, GD, true), lp(20)); LinearLayout r1 = row(); gd = num(1); gm = num(1); gy = num(1); add3(r1, gd, gm, gy, "يوم", "شهر", "سنة"); c.addView(r1, lp(8)); res1 = tv("", 16, TXT, true); c.addView(res1, lp(8));
        c.addView(tv("من هجري إلى ميلادي", 16, GD, true), lp(20)); LinearLayout r2 = row(); hd = num(1); hm = num(1); hy = num(1); add3(r2, hd, hm, hy, "يوم", "شهر (١-١٢)", "سنة"); c.addView(r2, lp(8)); res2 = tv("", 16, TXT, true); c.addView(res2, lp(8));
        TextWatcher w1 = new TextWatcher() { public void beforeTextChanged(CharSequence s, int a, int b, int d) {} public void onTextChanged(CharSequence s, int a, int b, int d) {} public void afterTextChanged(Editable e) { g2h(); } };
        TextWatcher w2 = new TextWatcher() { public void beforeTextChanged(CharSequence s, int a, int b, int d) {} public void onTextChanged(CharSequence s, int a, int b, int d) {} public void afterTextChanged(Editable e) { h2g(); } };
        gd.addTextChangedListener(w1); gm.addTextChangedListener(w1); gy.addTextChangedListener(w1); hd.addTextChangedListener(w2); hm.addTextChangedListener(w2); hy.addTextChangedListener(w2);
        c.addView(tv("التقويم المستخدم أم القرى (محسوب مسبقاً). قد يختلف يوماً واحداً عن إعلان دار الإفتاء المصرية لبداية الشهور (مثل رمضان والعيدين) المعتمد على الرؤية، فاعتمد إعلان دار الإفتاء للعبادات.", 12, SUB, false), lp(20));
        setContentView(sv);
        Calendar now = Calendar.getInstance(); IslamicCalendar h = ic(); h.setTime(new Date()); today.setText("اليوم:\n" + gs(now) + "\n" + hs(h));
        gd.setText("" + now.get(Calendar.DAY_OF_MONTH)); gm.setText("" + (now.get(Calendar.MONTH) + 1)); gy.setText("" + now.get(Calendar.YEAR));
    }
    LinearLayout row() { LinearLayout r = new LinearLayout(this); r.setWeightSum(3); r.setLayoutDirection(View.LAYOUT_DIRECTION_LTR); return r; }
    void add3(LinearLayout r, EditText a, EditText b, EditText c, String x, String y, String z) { for (EditText e : new EditText[]{a, b, c}) { LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, -2, 1); p.setMargins(dp(3), 0, dp(3), 0); r.addView(e, p); } a.setHint(x); b.setHint(y); c.setHint(z); a.setHintTextColor(SUB); b.setHintTextColor(SUB); c.setHintTextColor(SUB); }
    int n(EditText e) { try { return Integer.parseInt(e.getText().toString().trim()); } catch (Exception x) { return -1; } }

    void g2h() {
        int d = n(gd), m = n(gm), y = n(gy); if (d < 1 || d > 31 || m < 1 || m > 12 || y < 1 || y > 9000) { res1.setText(""); return; }
        try { Calendar c = Calendar.getInstance(); c.clear(); c.set(y, m - 1, d, 12, 0, 0); if (c.get(Calendar.DAY_OF_MONTH) != d) { res1.setText("تاريخ غير صحيح"); return; } IslamicCalendar h = ic(); h.setTime(c.getTime()); res1.setText("= " + hs(h) + "\n" + WD[c.get(Calendar.DAY_OF_WEEK) - 1]); } catch (Exception e) { res1.setText("خارج النطاق المدعوم"); }
    }
    void h2g() {
        int d = n(hd), m = n(hm), y = n(hy); if (d < 1 || d > 30 || m < 1 || m > 12 || y < 1 || y > 2000) { res2.setText(""); return; }
        try { IslamicCalendar h = ic(); h.clear(); h.set(IslamicCalendar.YEAR, y); h.set(IslamicCalendar.MONTH, m - 1); h.set(IslamicCalendar.DAY_OF_MONTH, d); h.set(Calendar.HOUR_OF_DAY, 12); Calendar g = Calendar.getInstance(); g.setTime(h.getTime());
            if (h.get(Calendar.DAY_OF_MONTH) != d) { res2.setText("اليوم غير موجود في هذا الشهر (الشهر ٢٩ أو ٣٠ يوم)"); return; } res2.setText("= " + gs(g)); } catch (Exception e) { res2.setText("خارج النطاق المدعوم"); }
    }
}

package id.umnalwashliyah.pgsd.lms;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public final class MainActivity extends Activity {
    private static final Uri LMS = Uri.parse("https://lms-empat-mata-kuliah-sd.sandrasewi260392.chatgpt.site/");

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_VERTICAL);
        root.setPadding(dp(28), dp(28), dp(28), dp(28));
        root.setBackgroundColor(Color.rgb(241, 249, 246));

        TextView title = new TextView(this);
        title.setText("Perkuliahan PGSD");
        title.setTextSize(28);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(Color.rgb(18, 79, 91));
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Semester Ganjil 2026/2027\nUMN Al-Washliyah");
        subtitle.setTextSize(17);
        subtitle.setTextColor(Color.rgb(45, 92, 97));
        LinearLayout.LayoutParams textParams = new LinearLayout.LayoutParams(-1, -2);
        textParams.topMargin = dp(15);
        root.addView(subtitle, textParams);

        TextView description = new TextView(this);
        description.setText("Buka LMS untuk mengikuti kelas, mengakses modul, mengirim tugas, dan melihat nilai. Gunakan akun Anda seperti biasa.");
        description.setTextSize(16);
        description.setTextColor(Color.rgb(55, 75, 79));
        LinearLayout.LayoutParams descriptionParams = new LinearLayout.LayoutParams(-1, -2);
        descriptionParams.topMargin = dp(24);
        root.addView(description, descriptionParams);

        Button open = new Button(this);
        open.setText("Buka LMS Perkuliahan PGSD");
        open.setAllCaps(false);
        open.setTextColor(Color.WHITE);
        open.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(18, 105, 91)));
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(-1, dp(56));
        buttonParams.topMargin = dp(28);
        root.addView(open, buttonParams);
        open.setOnClickListener(view -> {
            try { startActivity(new Intent(Intent.ACTION_VIEW, LMS)); }
            catch (ActivityNotFoundException error) {
                Toast.makeText(this, "Instal browser untuk membuka LMS.", Toast.LENGTH_LONG).show();
            }
        });
        setContentView(root);
    }

    private int dp(int value) { return Math.round(value * getResources().getDisplayMetrics().density); }
}

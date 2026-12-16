
package com.aienglish.googlemod;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private boolean listening = false;
    private TextView status;
    private Button mic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(20, 30, 20, 30);
        root.setBackgroundColor(Color.rgb(8, 24, 48));

        TextView title = new TextView(this);
        title.setText("GOOGLE DỊCH MOD");
        title.setTextColor(Color.WHITE);
        title.setTextSize(25);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);

        root.addView(title);

        TextView robot = new TextView(this);
        robot.setText("🤖");
        robot.setTextSize(115);
        robot.setGravity(Gravity.CENTER);
        root.addView(robot);

        mic = new Button(this);
        mic.setText("🎤 BẬT MICRO");
        mic.setTextSize(20);
        root.addView(mic);

        status = new TextView(this);
        status.setText("AI ĐANG TẮT");
        status.setTextColor(Color.WHITE);
        status.setTextSize(18);
        status.setGravity(Gravity.CENTER);
        status.setPadding(10, 25, 10, 25);
        root.addView(status);

        TextView languages = new TextView(this);
        languages.setText(
            "🇻🇳 Việt Nam    🇬🇧 Anh    🇫🇷 Pháp\n" +
            "🇷🇺 Nga    🇯🇵 Nhật    🇨🇳 Trung Quốc\n" +
            "🇰🇷 Hàn Quốc    🇮🇹 Ý    🇹🇭 Thái Lan"
        );
        languages.setTextColor(Color.WHITE);
        languages.setTextSize(17);
        languages.setGravity(Gravity.CENTER);
        languages.setPadding(5, 20, 5, 20);
        root.addView(languages);

        mic.setOnClickListener(v -> {
            listening = !listening;

            if (listening) {
                mic.setText("🔴 TẮT MICRO");
                status.setText("AI ĐANG BẬT");
                mic.setBackgroundColor(Color.GREEN);
            } else {
                mic.setText("🎤 BẬT MICRO");
                status.setText("AI ĐANG TẮT");
                mic.setBackgroundColor(Color.LTGRAY);
            }
        });

        setContentView(root);
    }
}

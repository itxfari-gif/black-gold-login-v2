package com.example.blackgoldlogin;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int black = Color.rgb(8, 8, 8);
    private final int gold = Color.rgb(212, 175, 55);

    private GradientDrawable shape(int color, int stroke, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        if (stroke > 0) d.setStroke(2, stroke);
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(black);
        getWindow().setNavigationBarColor(black);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(28, 32, 28, 32);
        root.setBackgroundColor(black);

        TextView emblem = text("◆", 42, gold, true);
        emblem.setGravity(Gravity.CENTER);
        root.addView(emblem);

        TextView title = text("BLACK GOLD", 28, gold, true);
        title.setGravity(Gravity.CENTER);
        title.setLetterSpacing(0.12f);
        root.addView(title);

        TextView subtitle = text("WELCOME BACK", 12, Color.LTGRAY, false);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setLetterSpacing(0.18f);
        LinearLayout.LayoutParams subParams = new LinearLayout.LayoutParams(-1, -2);
        subParams.topMargin = 8;
        subParams.bottomMargin = 34;
        root.addView(subtitle, subParams);

        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(22, 26, 22, 24);
        panel.setBackground(shape(Color.rgb(18,18,18), gold, 22));
        root.addView(panel, new LinearLayout.LayoutParams(-1, -2));

        TextView heading = text("Sign in", 22, Color.WHITE, true);
        panel.addView(heading);

        TextView userLabel = text("USERNAME", 11, gold, true);
        LinearLayout.LayoutParams labelParams = new LinearLayout.LayoutParams(-1, -2);
        labelParams.topMargin = 24;
        panel.addView(userLabel, labelParams);

        EditText username = new EditText(this);
        username.setSingleLine(true);
        username.setTextColor(Color.WHITE);
        username.setHintTextColor(Color.GRAY);
        username.setHint("Enter username");
        username.setPadding(14, 12, 14, 12);
        username.setBackground(shape(Color.rgb(30,30,30), 0, 12));
        LinearLayout.LayoutParams fieldParams = new LinearLayout.LayoutParams(-1, 52);
        fieldParams.topMargin = 8;
        panel.addView(username, fieldParams);

        TextView passLabel = text("PASSWORD", 11, gold, true);
        LinearLayout.LayoutParams passLabelParams = new LinearLayout.LayoutParams(-1, -2);
        passLabelParams.topMargin = 18;
        panel.addView(passLabel, passLabelParams);

        EditText password = new EditText(this);
        password.setSingleLine(true);
        password.setTextColor(Color.WHITE);
        password.setHintTextColor(Color.GRAY);
        password.setHint("Enter password");
        password.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        password.setPadding(14, 12, 14, 12);
        password.setBackground(shape(Color.rgb(30,30,30), 0, 12));
        LinearLayout.LayoutParams passwordParams = new LinearLayout.LayoutParams(-1, 52);
        passwordParams.topMargin = 8;
        panel.addView(password, passwordParams);

        Button signIn = new Button(this);
        signIn.setText("SIGN IN");
        signIn.setTextColor(Color.BLACK);
        signIn.setTextSize(14);
        signIn.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        signIn.setAllCaps(false);
        signIn.setBackground(shape(gold, 0, 14));
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(-1, 54);
        buttonParams.topMargin = 26;
        panel.addView(signIn, buttonParams);

        TextView note = text("DEMO INTERFACE  •  NO ACCOUNT AUTHENTICATION", 10, Color.GRAY, false);
        note.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams noteParams = new LinearLayout.LayoutParams(-1, -2);
        noteParams.topMargin = 24;
        root.addView(note, noteParams);

        signIn.setOnClickListener(v -> {
            if (username.getText().toString().trim().isEmpty() ||
                password.getText().toString().isEmpty()) {
                Toast.makeText(this, "Enter a username and password", Toast.LENGTH_SHORT).show();
            } else {
                password.setText("");
                Toast.makeText(this, "Demo only. No credentials saved or sent.", Toast.LENGTH_LONG).show();
            }
        });

        setContentView(root);
    }
}


package com.nex.keymapper;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 30, 24, 30);
        layout.setBackgroundColor(Color.rgb(12, 15, 25));

        scroll.addView(layout);
        setContentView(scroll);

        TextView title = new TextView(this);
        title.setText("NEX KEYMAPPER");
        title.setTextSize(28);
        title.setTextColor(Color.CYAN);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        addText("Gaming Control Center");

        addButton("ADD GAME", "Game selection will be added soon");
        addButton("KEYBOARD SETTINGS", "Keyboard configuration");
        addButton("MOUSE SETTINGS", "Mouse configuration");
        addButton("SAVE PROFILE", "Profile saved locally");
        addButton("ABOUT", "NEX KEYMAPPER v1.0");

        addText("Compatible device: HONOR X6b");
    }

    void addText(String value) {
        TextView text = new TextView(this);
        text.setText(value);
        text.setTextColor(Color.WHITE);
        text.setTextSize(16);
        text.setPadding(8, 24, 8, 18);
        layout.addView(text);
    }

    void addButton(String name, String message) {
        Button button = new Button(this);
        button.setText(name);
        button.setOnClickListener(v ->
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        );
        layout.addView(button);
    }
}

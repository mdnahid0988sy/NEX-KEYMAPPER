
package com.nex.keymapper;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(24, 24, 24, 24);
        layout.setBackgroundColor(Color.rgb(15, 15, 25));

        TextView title = new TextView(this);
        title.setText("NEX KEYMAPPER");
        title.setTextSize(28);
        title.setTextColor(Color.CYAN);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Keyboard & Mouse Configuration");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(16);
        layout.addView(subtitle);

        Button game = new Button(this);
        game.setText("SELECT GAME");
        game.setOnClickListener(v ->
            Toast.makeText(this, "Game selection coming soon", Toast.LENGTH_SHORT).show()
        );
        layout.addView(game);

        Button settings = new Button(this);
        settings.setText("KEY MAPPING SETTINGS");
        settings.setOnClickListener(v ->
            Toast.makeText(this, "Mapping settings coming soon", Toast.LENGTH_SHORT).show()
        );
        layout.addView(settings);

        setContentView(layout);
    }
}

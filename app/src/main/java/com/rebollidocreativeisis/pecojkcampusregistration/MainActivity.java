package com.rebollidocreativeisis.pecojkcampusregistration;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Choose which layout to display
        setContentView(R.layout.activity_linear);

        // Set screen spacing
        int space = Math.round(
                16 * getResources().getDisplayMetrics().density
        );

        // Handle system bars and screen insets
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (v, insets) -> {

                    Insets bars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                                    | WindowInsetsCompat.Type.displayCutout()
                    );

                    v.setPadding(
                            bars.left + space,
                            bars.top + space,
                            bars.right + space,
                            bars.bottom + space
                    );

                    return insets;
                }
        );

        // Connect XML elements
        EditText nameInput = findViewById(R.id.nameInput);
        Button registerButton = findViewById(R.id.registerButton);
        TextView statusText = findViewById(R.id.statusText);

        // Register button click event
        registerButton.setOnClickListener(v -> {

            String name = nameInput.getText().toString().trim();

            // Check if name is empty
            if (name.isEmpty()) {

                nameInput.setError(
                        getString(R.string.name_required)
                );

                statusText.setText("");
                return;
            }

            // Clear previous error
            nameInput.setError(null);

            // Display registration success message
            statusText.setText(
                    getString(R.string.registration_success, name)
            );

        });
    }
}
package com.example.androiddev2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText box1 = findViewById(R.id.textinputbox1);
        EditText box2 = findViewById(R.id.textinputbox2);
        Button checkButton = findViewById(R.id.checkbutton);
        TextView result = findViewById(R.id.outputbox);

        checkButton.setOnClickListener(e -> {
            String text1 = box1.getText().toString().toLowerCase();
            String text2 = box2.getText().toString().toLowerCase();

            boolean isSame = true;

            if (text1.length() != text2.length()) {
                isSame = false;
            } else {
                for (int i = 0; i < text1.length(); i++) {
                    if (text1.charAt(i) != text2.charAt(i)) {
                        isSame = false;
                        break;
                    }
                }
            }

            if (isSame == true) {
                result.setText("Texts are same");
            } else {
                result.setText("Texts are not same");
            }
        });
    }
}
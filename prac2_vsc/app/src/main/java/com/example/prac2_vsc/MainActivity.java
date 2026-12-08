package com.example.prac2_vsc;

import android.os.Bundle;

import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText text1=findViewById(R.id.inputBoxOne);
        EditText text2=findViewById(R.id.inputBoxTwo);
        Button addButton=findViewById(R.id.addButton);
        Button subButton=findViewById(R.id.subButton);
        TextView outputBox=findViewById(R.id.outputBox);

        addButton.setOnClickListener(e->{
            String num1=text1.getText().toString().trim();
            String num2=text2.getText().toString().trim();

            if(num1.isEmpty() || num2.isEmpty()){
                outputBox.setText("Enter a valid input");
                return;
            }

            int int1=Integer.parseInt(num1);
            int int2=Integer.parseInt(num2);

            int sum=int1+int2;
            outputBox.setText(Integer.toString(sum));
        });

        addButton.setOnClickListener(e->{
            String num1=text1.getText().toString().trim();
            String num2=text2.getText().toString().trim();

            if(num1.isEmpty() || num2.isEmpty()){
                outputBox.setText("Enter a valid input");
                return;
            }

            try{
                int int1=Integer.parseInt(num1);
                int int2=Integer.parseInt(num2);

                int add=int1+int2;

                outputBox.setText(Integer.toString(add));
            }catch(Exception ex){
                outputBox.setText("Enter a valid input to subtract");
            }
        });

        subButton.setOnClickListener(e->{
            String num1=text1.getText().toString().trim();
            String num2=text2.getText().toString().trim();

            if(num1.isEmpty() || num2.isEmpty()){
                outputBox.setText("Enter a valid input to subtract");
                return;
            }

            try{
                int int1=Integer.parseInt(num1);
                int int2=Integer.parseInt(num2);

                int sub=int1-int2;

                outputBox.setText(Integer.toString(sub));
            }catch(Exception ex){
                outputBox.setText("Enter a valid input to subtract");
            }
        });
    }
}
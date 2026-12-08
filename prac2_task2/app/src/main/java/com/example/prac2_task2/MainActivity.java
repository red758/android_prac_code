package com.example.prac2_task2;

import android.os.Bundle;

import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;
import android.text.TextUtils;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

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
        Button mulButton=findViewById(R.id.mulButton);
        Button divButton=findViewById(R.id.divButton);
        TextView outputBox=findViewById(R.id.outputBox);
        Button showHistory=findViewById(R.id.historyButton);
        Button clearHistory=findViewById(R.id.clearButton);
        TextView viewHistory=findViewById(R.id.viewHistory);

        ArrayList<String> history=new ArrayList<String>();

        addButton.setOnClickListener(e->{
            String num1=text1.getText().toString().trim();
            String num2=text2.getText().toString().trim();

            if(num1.isEmpty() || num2.isEmpty()){
                outputBox.setText("Enter a valid input to add");
                return;
            }

            try{
                int int1=Integer.parseInt(num1);
                int int2=Integer.parseInt(num2);

                int add=int1+int2;

                outputBox.setText(Integer.toString(add));

                history.add(num1+" + "+num2+" = "+Integer.toString(add)+"\n");
            }catch(Exception ex){
                outputBox.setText("Enter a valid input to add");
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

                history.add(num1+" + "+num2+" = "+Integer.toString(sub)+"\n");
            }catch(Exception ex){
                outputBox.setText("Enter a valid input to subtract");
            }
        });

        mulButton.setOnClickListener(e->{
            String num1=text1.getText().toString().trim();
            String num2=text2.getText().toString().trim();

            if(num1.isEmpty() || num2.isEmpty()){
                outputBox.setText("Enter a valid input to multiply");
                return;
            }

            try{
                int int1=Integer.parseInt(num1);
                int int2=Integer.parseInt(num2);

                int mul=int1*int2;

                outputBox.setText(Integer.toString(mul));

                history.add(num1+" + "+num2+" = "+Integer.toString(mul)+"\n");
            }catch(Exception ex){
                outputBox.setText("Enter a valid input to multiply");
            }

        });

        divButton.setOnClickListener(e->{
            String num1=text1.getText().toString().trim();
            String num2=text2.getText().toString().trim();

            if(num1.isEmpty() || num2.isEmpty()){
                outputBox.setText("Enter a valid input to divide");
                return;
            }

            try{
                int int1=Integer.parseInt(num1);
                int int2=Integer.parseInt(num2);

                int div=int1/int2;

                outputBox.setText(Integer.toString(div));

                history.add(num1+" + "+num2+" = "+Integer.toString(div)+"\n");
            }catch(Exception ex){
                outputBox.setText("Enter a valid input to divide");
            }
        });

        showHistory.setOnClickListener(e->{
            String displayText = TextUtils.join("\n", history);
            viewHistory.setText(displayText);
        });

        clearHistory.setOnClickListener(e->{
            history.clear();
            viewHistory.setText("");
        });
    }
}
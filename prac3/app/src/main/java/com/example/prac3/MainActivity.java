package com.example.prac3;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.EditText;
import android.widget.Button;


public class MainActivity extends AppCompatActivity {

    EditText resultBox;
    int val=-1;
    String operator="";

    int performOperation(int val, int currNum, String operator){
        if(operator.equals("+")){
            int res=val+currNum;
            resultBox.setText(Integer.toString(res));
            return res;
        } else if(operator.equals("-")){
            int res=val-currNum;
            resultBox.setText(Integer.toString(res));
            return res;
        } else if (operator.equals("*")){
            int res=val*currNum;
            resultBox.setText(Integer.toString(res));
            return res;
        } else if (operator.equals("/")){
            int res=val/currNum;
            resultBox.setText(Integer.toString(res));
            return res;
        } else{
            return -1;
        }
    }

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

        Button equalToButton=findViewById(R.id.equalToButton);
        Button clearButton=findViewById(R.id.clearButton);
        Button num9Button=findViewById(R.id.num9Button);
        Button addButton=findViewById(R.id.addButton);

        Button num6Button=findViewById(R.id.num6Button);
        Button num7Button=findViewById(R.id.num7Button);
        Button num8Button=findViewById(R.id.num8Button);
        Button subButton=findViewById(R.id.subButton);

        Button num5Button=findViewById(R.id.num5Button);
        Button num4Button=findViewById(R.id.num4Button);
        Button num3Button=findViewById(R.id.num3Button);
        Button mulButton=findViewById(R.id.mulButton);

        Button num0Button=findViewById(R.id.num0Button);
        Button num1Button=findViewById(R.id.num1Button);
        Button num2Button=findViewById(R.id.num2Button);
        Button divButton=findViewById(R.id.divButton);

        resultBox=findViewById(R.id.resultBox);

        clearButton.setOnClickListener(e->{
            resultBox.setText("");
            val=-1;
            operator="";
        });

        num9Button.setOnClickListener(e->{
            int currNum=9;
            if(!operator.equals("") && val!=-1){
                val=performOperation(val, currNum, operator);
                operator="";
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
        });

        num8Button.setOnClickListener(e->{
            int currNum=8;
            if(!operator.equals("") && val!=-1){
                val=performOperation(val, currNum, operator);
                operator="";
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
        });

        num7Button.setOnClickListener(e->{
            int currNum=7;
            if(!operator.equals("") && val!=-1){
                val=performOperation(val, currNum, operator);
                operator="";
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
        });

        num6Button.setOnClickListener(e->{
            int currNum=6;
            if(!operator.equals("") && val!=-1){
                val=performOperation(val, currNum, operator);
                operator="";
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
        });

        num5Button.setOnClickListener(e->{
            int currNum=5;
            if(!operator.equals("") && val!=-1){
                val=performOperation(val, currNum, operator);
                operator="";
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
        });

        num4Button.setOnClickListener(e->{
            int currNum=4;
            if(!operator.equals("") && val!=-1){
                val=performOperation(val, currNum, operator);
                operator="";
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
        });

        num3Button.setOnClickListener(e->{
            int currNum=3;
            if(!operator.equals("") && val!=-1){
                val=performOperation(val, currNum, operator);
                operator="";
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
        });

        num2Button.setOnClickListener(e->{
            int currNum=2;
            if(!operator.equals("") && val!=-1){
                val=performOperation(val, currNum, operator);
                operator="";
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
        });

        num1Button.setOnClickListener(e->{
            int currNum=1;
            if(!operator.equals("") && val!=-1){
                val=performOperation(val, currNum, operator);
                operator="";
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
        });
        num0Button.setOnClickListener(e->{
            int currNum=0;
            if(!operator.equals("") && val!=-1){
                val=performOperation(val, currNum, operator);
                operator="";
            } else{
                val=currNum;
                resultBox.setText(Integer.toString(val));
            }
        });

        addButton.setOnClickListener(e->{
            operator="+";
            resultBox.setText(operator);
        });

        subButton.setOnClickListener(e->{
            operator="-";
            resultBox.setText(operator);
        });

        mulButton.setOnClickListener(e->{
            operator="*";
            resultBox.setText(operator);
        });

        divButton.setOnClickListener(e->{
            operator="/";
            resultBox.setText(operator);
        });

    }
}
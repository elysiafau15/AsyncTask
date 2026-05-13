package com.example.asynctask;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.widget.TextView;
public class MainActivity extends AppCompatActivity {

    private TextView mTextView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        mTextView = findViewById(R.id.textView);
    }
       public void startTaks(View view){
        mTextView.setText("Istirahat");
        new SimpleAsyncTask(mTextView).execute();
    }
}

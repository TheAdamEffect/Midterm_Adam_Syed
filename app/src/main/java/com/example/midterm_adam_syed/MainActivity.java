package com.example.midterm_adam_syed;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText numberInput;
    private Button generateButton;
    private ListView tableListView;
    private Button historyButton;

    private ArrayList<Integer> history = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        numberInput = findViewById(R.id.numberInput);
        generateButton = findViewById(R.id.generateButton);
        tableListView = findViewById(R.id.tableListView);
        historyButton = findViewById(R.id.historyButton);

        generateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                generateTable();
            }
        });

        historyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, HistoryActivity.class);
                intent.putIntegerArrayListExtra("history", history);
                startActivity(intent);
            }
        });
    }

    private void generateTable() {
        String input = numberInput.getText().toString();
        if (!input.isEmpty()) {
            int number = Integer.parseInt(input);
            history.add(number);

            ArrayList<String> table = new ArrayList<>();
            for (int i = 1; i <= 10; i++) {
                table.add(number + " x " + i + " = " + (number * i));
            }

            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, table);
            tableListView.setAdapter(adapter);
        }
    }
}

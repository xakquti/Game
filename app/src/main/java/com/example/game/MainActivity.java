package com.example.game;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.sql.Time;

public class MainActivity extends AppCompatActivity {
    private Character manager;
    private Story story;
    private TextView current_data;
    TextView situation_title;
    TextView situation_text;
    Button[] buttons;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        current_data = findViewById(R.id.current_data);
        situation_title = findViewById(R.id.situation_title);
        situation_text = findViewById(R.id.situation_text);
        buttons = new Button[]{findViewById(R.id.button1), findViewById(R.id.button2),
                findViewById(R.id.button3), findViewById(R.id.button4)};

        String name = getIntent().getStringExtra("name");
        manager = new Character(name);
        story = new Story();
        update();
        for (int i = 0; i < buttons.length; i++) {
            int choice = i + 1;
            buttons[i].setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    makeChoice(choice);
                }
            });
        }
    }

    private void makeChoice(int choice) {
        if (story.isEnd()){
            finish();
        }
        story.go(choice);
        update();
    }

    private void update() {
        manager.A += story.current_situation.dA;
        manager.K += story.current_situation.dK;
        manager.R += story.current_situation.dR;

        current_data.setText("Карьерное положение: " + manager.K + ", Активы: " + manager.A +
                ", Репутация: " + manager.R);
        situation_title.setText(story.current_situation.subject);
        situation_text.setText(story.current_situation.text);
        if(story.isEnd()){
            situation_text.append("Игра завершена!");
        }
    }
}




































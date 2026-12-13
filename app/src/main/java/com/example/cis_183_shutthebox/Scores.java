package com.example.cis_183_shutthebox;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class Scores extends AppCompatActivity
{
    DatabaseHelper db;

    //ui variables
    ListView lv_j_scores;
    Button btn_j_back;
    Button btn_j_userScores;
    Button btn_j_bestScores;
    Button btn_j_worstScores;
    Button btn_j_reset;


    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_scores);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) ->
        {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        db = new DatabaseHelper(this);

        //ui connections
        lv_j_scores = findViewById(R.id.lv_v_scores_scoreList);
        btn_j_back = findViewById(R.id.btn_v_scores_back);
        btn_j_userScores = findViewById(R.id.btn_v_scores_userScores);
        btn_j_bestScores = findViewById(R.id.btn_v_scores_bestScores);
        btn_j_worstScores = findViewById(R.id.btn_v_scores_worstScores);
        btn_j_reset = findViewById(R.id.btn_v_scores_reset);

        //function calls
        setButtonOnClickListeners();

        //initial display
        displayGames(db.getAllGames());
    }

    private void setButtonOnClickListeners()
    {
        btn_j_back.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(Scores.this, MainMenu.class));
            }
        });

        btn_j_userScores.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                displayGames(db.getGamesByEmail(CurrentUser.loggedInUser.getEmail()));
                Log.d("Display Check", "Success");
            }
        });

        btn_j_bestScores.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                displayGames(db.getGamesBest());
            }
        });

        btn_j_worstScores.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                displayGames(db.getGamesWorst());
            }
        });

        btn_j_reset.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                displayGames(db.getAllGames());
            }
        });

    }

    private void displayGames(ArrayList<Game> games)
    {
        ArrayList<String> displayList = new ArrayList<>();

        for(Game g : games)
        {
            displayList.add(g.getUserEmail() + " - " + g.getScore());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(Scores.this, android.R.layout.simple_list_item_1, displayList);
        lv_j_scores.setAdapter(adapter);
    }
}
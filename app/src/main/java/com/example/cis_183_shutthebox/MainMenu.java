package com.example.cis_183_shutthebox;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class MainMenu extends AppCompatActivity
{
    DatabaseHelper db;

    //ui variables
    Button btn_j_play;
    Button btn_j_scores;
    Button btn_j_logout;
    Button btn_j_account;
    TextView tv_j_welcome;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_menu);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) ->
        {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        db = new DatabaseHelper(this);

        //ui connections
        btn_j_play = findViewById(R.id.btn_v_menu_play);
        btn_j_scores = findViewById(R.id.btn_v_menu_scores);
        btn_j_logout = findViewById(R.id.btn_v_menu_logout);
        btn_j_account = findViewById(R.id.btn_v_menu_account);
        tv_j_welcome = findViewById(R.id.tv_v_menu_welcome);
        tv_j_welcome.setText("Welcome " + CurrentUser.loggedInUser.getFname() + "!");

        //function calls
        setButtonOnClickListeners();

        //testing
//        Game game = new Game(CurrentUser.loggedInUser.getEmail(), 10);
//        db.addGameToDB(game);
//        ArrayList<Game> games = db.getGamesByEmail(CurrentUser.loggedInUser.getEmail());
//        for(Game g : games)
//        {
//            Log.d("GAME", g.getUserEmail());
//            Log.d("GAME", String.valueOf(g.getScore()));
//        }

        //dummy add
        //addDummyData();
    }

    private void setButtonOnClickListeners()
    {
        btn_j_logout.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                CurrentUser.loggedInUser = null;
                startActivity(new Intent(MainMenu.this, MainActivity.class));
            }
        });

        btn_j_scores.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(MainMenu.this, Scores.class));
            }
        });

        btn_j_account.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(MainMenu.this, Account.class));
            }
        });


    }

    private void addDummyData()
    {
        for(int i = 0; i < 4; i++)
        {
            Random rand = new Random();
            String e = CurrentUser.loggedInUser.getEmail();
            int s = rand.nextInt(78) + 1;
            Game g = new Game(e, s);

            db.addGameToDB(g);
        }
    }
}
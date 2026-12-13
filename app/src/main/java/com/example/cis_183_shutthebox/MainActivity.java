package com.example.cis_183_shutthebox;
//Name: Todd Sachs
//Date: 12-10-27
//Desc: Shut the Box game app

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity
{
    DatabaseHelper db;

    //ui variables
    Button btn_j_register;
    Button btn_j_login;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) ->
        {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db = new DatabaseHelper(this);
        Log.d("Users Record Count: ", db.countRecordsFromTable(db.getUserTableName()) + "");

        //ui connections
        btn_j_register = findViewById(R.id.btn_v_register);
        btn_j_login = findViewById(R.id.btn_v_login);


        //function calls
        setButtonOnClickListeners();

        //testing
//        ArrayList<Game> games = db.getAllGames();
//        for(Game g : games)
//        {
//            Log.d("GAME", g.getUserEmail());
//            Log.d("GAME", String.valueOf(g.getScore()));
//        }



    }


    private void setButtonOnClickListeners()
    {
        btn_j_register.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(MainActivity.this, Register.class));
            }
        });

        btn_j_login.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(MainActivity.this, Login.class));
            }
        });

    }


}
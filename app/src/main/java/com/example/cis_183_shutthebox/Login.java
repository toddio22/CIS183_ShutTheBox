package com.example.cis_183_shutthebox;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Login extends AppCompatActivity
{

    DatabaseHelper db;

    //ui variables
    Button btn_j_back;
    Button btn_j_login;
    EditText et_v_email;
    EditText et_v_pass;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) ->
        {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        db = new DatabaseHelper(this);

        //ui connections
        btn_j_back = findViewById(R.id.btn_v_login_back);
        btn_j_login = findViewById(R.id.btn_v_login_login);
        et_v_email = findViewById(R.id.et_v_login_email);
        et_v_pass = findViewById(R.id.et_v_login_pass);

        //function calls
        setButtonClickListeners();

    }

    private void setButtonClickListeners()
    {
        btn_j_back.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(Login.this, MainActivity.class));
            }
        });

        btn_j_login.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                String email = et_v_email.getText().toString();
                String pass = et_v_pass.getText().toString();
                User u = db.getUserGivenEmail(email);

                if(u != null && u.getPass().equals(pass))
                {
                    Log.d("Login", "Success!");
                    et_v_email.setText("");
                    et_v_pass.setText("");
                    CurrentUser.loggedInUser = u;
                    startActivity(new Intent(Login.this, MainMenu.class));
                }

            }
        });
    }

}
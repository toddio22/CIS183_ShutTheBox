package com.example.cis_183_shutthebox;

import android.content.Intent;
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

public class Account extends AppCompatActivity
{
    DatabaseHelper db;

    //ui variables
    Button btn_j_back;
    Button btn_j_update;
    Button btn_j_delete;
    TextView tv_j_email;
    TextView tv_j_fname;
    TextView tv_j_lname;
    TextView tv_j_pass;
    EditText et_j_fname;
    EditText et_j_lname;
    EditText et_j_pass;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_account);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) ->
        {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        db = new DatabaseHelper(this);

        //ui connections
        btn_j_back = findViewById(R.id.btn_v_account_back);
        btn_j_update = findViewById(R.id.btn_v_account_update);
        btn_j_delete = findViewById(R.id.btn_v_account_delete);
        tv_j_email = findViewById(R.id.tv_v_account_email);
        tv_j_fname = findViewById(R.id.tv_v_account_fname);
        tv_j_lname = findViewById(R.id.tv_v_account_lname);
        tv_j_pass = findViewById(R.id.tv_v_account_pass);
        et_j_fname = findViewById(R.id.et_v_account_fname);
        et_j_lname = findViewById(R.id.et_v_account_lname);
        et_j_pass = findViewById(R.id.et_v_account_pass);

        //function calls
        setButtonOnClickListeners();

        //initial display
        tv_j_email.setText("Email: " + CurrentUser.loggedInUser.getEmail());
        tv_j_fname.setText("First Name: " + CurrentUser.loggedInUser.getFname());
        tv_j_lname.setText("Last Name: " + CurrentUser.loggedInUser.getLname());
        tv_j_pass.setText("Password: " + CurrentUser.loggedInUser.getPass());
    }

    private void setButtonOnClickListeners()
    {
        btn_j_back.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(Account.this, MainMenu.class));
            }
        });

        btn_j_update.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                String e = CurrentUser.loggedInUser.getEmail();
                String f;
                String l;
                String p;

                //makes sure nothing is blank
                if(!et_j_fname.getText().toString().trim().isEmpty())
                {
                    f = et_j_fname.getText().toString();
                }
                else
                {
                    f = CurrentUser.loggedInUser.getFname();
                }

                if(!et_j_lname.getText().toString().trim().isEmpty())
                {
                    l = et_j_lname.getText().toString();
                }
                else
                {
                    l = CurrentUser.loggedInUser.getLname();
                }

                if(!et_j_pass.getText().toString().trim().isEmpty())
                {
                    p = et_j_pass.getText().toString();
                }
                else
                {
                    p = CurrentUser.loggedInUser.getPass();
                }

                User u = new User(e, f, l, p);

                db.updateUser(u);
                CurrentUser.loggedInUser = u;

                et_j_fname.setText("");
                et_j_lname.setText("");
                et_j_pass.setText("");
                tv_j_fname.setText("First Name: " + f);
                tv_j_lname.setText("Last Name: " + l);
                tv_j_pass.setText("Password: " + p);
            }
        });

        btn_j_delete.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                String e = CurrentUser.loggedInUser.getEmail();
                db.deleteGamesGivenEmail(e);
                db.deleteUserGivenEmail(e);
                CurrentUser.loggedInUser = null;
                startActivity(new Intent(Account.this, MainActivity.class));
            }
        });
    }

}
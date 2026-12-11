package com.example.cis_183_shutthebox;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Register extends AppCompatActivity
{

    DatabaseHelper db;

    //ui variables
    EditText et_j_email;
    EditText et_j_password;
    EditText et_j_fname;
    EditText et_j_lname;
    Button btn_j_back;
    Button btn_j_register;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) ->
        {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //database helper
        db = new DatabaseHelper(this);

        //ui connections
        et_j_email = findViewById(R.id.et_v_register_email);
        et_j_password = findViewById(R.id.et_v_register_pass);
        et_j_fname = findViewById(R.id.et_v_register_fname);
        et_j_lname = findViewById(R.id.et_v_register_lname);
        btn_j_back = findViewById(R.id.btn_v_register_back);
        btn_j_register = findViewById(R.id.btn_v_register_register);

        //function calls
        setButtonOnClickListeners();
    }

    private void setButtonOnClickListeners()
    {
        btn_j_back.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(Register.this, MainActivity.class));
            }
        });

        btn_j_register.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                //variables for ease of use
                String email = et_j_email.getText().toString();
                String fname = et_j_fname.getText().toString();
                String lname = et_j_lname.getText().toString();
                String pass = et_j_password.getText().toString();

                //make sure fields are filled in
                if(!email.isEmpty() && !fname.isEmpty() && !lname.isEmpty() && !pass.isEmpty())
                {
                    User u = new User(email, fname, lname, pass);

                    //add user to database
                    db.addUserToDB(u);
                }

                //clear the fields
                et_j_email.setText("");
                et_j_fname.setText("");
                et_j_lname.setText("");
                et_j_password.setText("");

            }
        });
    }

}
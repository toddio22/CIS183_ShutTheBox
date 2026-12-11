package com.example.cis_183_shutthebox;

public class User
{
    private String email;
    private String fname;
    private String lname;
    private String password;

    //constructor
    public User()
    {

    }

    //overloaded constructor
    public User (String e, String f, String l, String p)
    {
        email = e;
        fname = f;
        lname = l;
        password = p;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public String getFname()
    {
        return fname;
    }

    public void setFname(String fname)
    {
        this.fname = fname;
    }

    public String getLname()
    {
        return lname;
    }

    public void setLname(String lname)
    {
        this.lname = lname;
    }

    public String getPass()
    {
        return password;
    }

    public void setPass(String pass)
    {
        this.password = pass;
    }
}

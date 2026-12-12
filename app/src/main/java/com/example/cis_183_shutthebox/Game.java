package com.example.cis_183_shutthebox;

public class Game
{
    private int id;
    private String userEmail;
    private int score;

    //Constructor
    public Game()
    {

    }

    //Overloaded Constructors
    public Game(int i, String u, int s)
    {
        id = i;
        userEmail = u;
        score = s;
    }
    public Game(String u, int s)
    {
        userEmail = u;
        score = s;
    }

    public int getId()
    {
        return id;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public String getUserEmail()
    {
        return userEmail;
    }

    public void setUserEmail(String userEmail)
    {
        this.userEmail = userEmail;
    }

    public int getScore()
    {
        return score;
    }

    public void setScore(int score)
    {
        this.score = score;
    }
}

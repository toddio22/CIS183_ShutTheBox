package com.example.cis_183_shutthebox;

public class CurrentUser
{
    public static User loggedInUser;
    public static boolean isLoggedIn()
    {
        return loggedInUser != null;
    }

    public static void logout()
    {
        loggedInUser = null;
    }

}

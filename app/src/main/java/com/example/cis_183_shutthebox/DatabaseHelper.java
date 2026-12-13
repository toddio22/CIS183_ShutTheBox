package com.example.cis_183_shutthebox;

import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.widget.ArrayAdapter;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper
{
    private static final String database_name = "UserGames.db";
    private static final String users_table_name = "Users";
    private static final String games_table_name = "Games";

    public DatabaseHelper(Context c)
    {
        super(c, database_name, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db)
    {
        db.execSQL("CREATE TABLE " + users_table_name + " (email varchar(50) primary key not null, fname varchar(50), lname varchar(50), password varchar(50) not null);");
        db.execSQL("CREATE TABLE " + games_table_name + " (gameId integer primary key autoincrement not null, email varchar(50), score integer, foreign key (email) references " + users_table_name + " (email));");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)
    {

    }

    public String getUserTableName()
    {
        return users_table_name;
    }

    public String getGameTableName()
    {
        return games_table_name;
    }

    //user functions
    public void addUserToDB(User u)
    {
        //get writeable database instance
        SQLiteDatabase db = this.getWritableDatabase();

        //sql insert statement
        String insertUser = "INSERT INTO " + users_table_name + " (email, fname, lname, password) VALUES ('" + u.getEmail() + "','" + u.getFname() + "','" + u.getLname() + "','" + u.getPass() + "');";

        db.execSQL(insertUser);

        db.close();

    }

    public void updateUser(User u)
    {
        //data parse
        String e = u.getEmail();
        String f = u.getFname();
        String l = u.getLname();
        String p = u.getPass();

        //sql
        SQLiteDatabase db = this.getWritableDatabase();
        String updateStatement = "UPDATE " + users_table_name + " SET fname = '" + f + "', lname = '" + l + "', password = '" + p + "' WHERE email = '" + e + "';";

        db.execSQL(updateStatement);
        db.close();

    }

    public User getUserGivenEmail(String email)
    {
        String selectStatement = "SELECT * FROM " + users_table_name + " WHERE email = '" + email + "';";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectStatement, null);

        if (cursor.moveToFirst())
        {
            String foundEmail = cursor.getString(0);
            String fname = cursor.getString(1);
            String lname = cursor.getString(2);
            String password = cursor.getString(3);

            User user = new User(foundEmail, fname, lname, password);

            return user;
        }

        return null;
    }

    public void deleteUserGivenEmail(String email)
    {
        String deleteStatement = "DELETE FROM " + users_table_name + " WHERE email = '" + email + "'";
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL(deleteStatement);
        db.close();
    }

    //game functions
    public void addGameToDB(Game g)
    {
        //get writeable database instance
        SQLiteDatabase db = this.getWritableDatabase();

        //sql insert statement
        String insertGame = "INSERT INTO " + games_table_name + " (email, score) VALUES ('" + g.getUserEmail() + "', " + g.getScore() + ");";

        Log.d("SQL", insertGame);
        db.execSQL(insertGame);

        db.close();
    }

    public ArrayList<Game> getAllGames()
    {
        //create arraylist
        ArrayList<Game> games = new ArrayList<>();

        //sql parsing
        String selectStatement = "SELECT * FROM " + games_table_name;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectStatement, null);

        while(cursor.moveToNext())
        {
            int gameID = cursor.getInt(0);
            String email = cursor.getString(1);
            int score = cursor.getInt(2);

            Game game = new Game(gameID, email, score);

            games.add(game);
        }

        return games;
    }

    public ArrayList<Game> getGamesByEmail(String email)
    {
        //create arraylist
        ArrayList<Game> games = new ArrayList<>();

        //sql parsing
        String selectStatement = "SELECT * FROM " + games_table_name + " WHERE email = '" + email + "';";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectStatement, null);

        while(cursor.moveToNext())
        {
            int gameID = cursor.getInt(0);
            String uEmail = cursor.getString(1);
            int score = cursor.getInt(2);

            Game game = new Game(gameID, uEmail, score);

            games.add(game);
        }

        return games;

    }

    public int countRecordsFromTable(String tableName)
    {
        //get an instance of a readable database
        SQLiteDatabase db = this.getReadableDatabase();

        int numRows = (int) DatabaseUtils.queryNumEntries(db, tableName);

        db.close();

        return numRows;
    }

    public void deleteGamesGivenEmail(String email)
    {
        String deleteStatement = "DELETE FROM " + games_table_name + " WHERE email = '" + email + "'";
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL(deleteStatement);
        db.close();
    }

    public ArrayList<Game> getGamesBest()
    {
        //create arraylist
        ArrayList<Game> games = new ArrayList<>();

        //sql parsing
        String orderStatement = "SELECT * FROM " + games_table_name + " ORDER BY score ASC";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(orderStatement, null);

        while(cursor.moveToNext())
        {
            int gameID = cursor.getInt(0);
            String email = cursor.getString(1);
            int score = cursor.getInt(2);

            Game game = new Game(gameID, email, score);
            games.add(game);
        }
        return games;
    }

    public ArrayList<Game> getGamesWorst()
    {
        //create arraylist
        ArrayList<Game> games = new ArrayList<>();

        //sql parsing
        String orderStatement = "SELECT * FROM " + games_table_name + " ORDER BY score DESC";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(orderStatement, null);

        while(cursor.moveToNext())
        {
            int gameID = cursor.getInt(0);
            String email = cursor.getString(1);
            int score = cursor.getInt(2);

            Game game = new Game(gameID, email, score);
            games.add(game);
        }
        return games;
    }

    //public void addDummyGames()

}

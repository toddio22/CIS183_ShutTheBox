package com.example.cis_183_shutthebox;

import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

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

    public void addUserToDB(User u)
    {
        //get writeable database instance
        SQLiteDatabase db = this.getWritableDatabase();

        //sql insert statement
        String insertUser = "INSERT INTO " + users_table_name + " (email, fname, lname, password) VALUES ('" + u.getEmail() + "','" + u.getFname() + "','" + u.getLname() + "','" + u.getPass() + "');";

        db.execSQL(insertUser);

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


    public int countRecordsFromTable(String tableName)
    {
        //get an instance of a readable database
        SQLiteDatabase db = this.getReadableDatabase();

        int numRows = (int) DatabaseUtils.queryNumEntries(db, tableName);

        db.close();

        return numRows;
    }
}

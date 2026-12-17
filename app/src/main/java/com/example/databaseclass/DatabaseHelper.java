package com.example.databaseclass;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.security.MessageDigest;
import java.security.SecureRandom;

public class DatabaseHelper extends SQLiteOpenHelper {
   private static final String DATABASE_NAME = "UserDatabase.db";
   private static final int DATABASE_VERSION = 1;
   private static final String TABLE_USER = "user";

   public DatabaseHelper(Context context) {
      super(context, DATABASE_NAME, null, DATABASE_VERSION);
   }

   @Override
   public void onCreate(SQLiteDatabase db) {
      String query = "CREATE TABLE " + TABLE_USER + " (" +
              "userid INTEGER PRIMARY KEY AUTOINCREMENT, " +
              "firstname TEXT NOT NULL, " +
              "lastname TEXT NOT NULL, " +
              "phone TEXT NOT NULL, " +
              "username TEXT NOT NULL UNIQUE, " +
              "password TEXT NOT NULL, " +
              "salt TEXT NOT NULL)";
      db.execSQL(query);
   }

   @Override
   public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
      db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER);
      onCreate(db);
   }

   // Generate a random salt
   private String generateSalt() {
      byte[] salt = new byte[16];
      new SecureRandom().nextBytes(salt);
      StringBuilder result = new StringBuilder();
      for (byte b : salt) {
         result.append(String.format("%02x", b & 0xff));
      }
      return result.toString();
   }

   // Hash the password before saving
   private String hashPassword(String password, String salt) {
      try {
         MessageDigest digest = MessageDigest.getInstance("SHA-256");
         digest.update(salt.getBytes("UTF-8"));
         byte[] bytes = digest.digest(password.getBytes("UTF-8"));
         StringBuilder result = new StringBuilder();
         for (byte b : bytes) {
            result.append(String.format("%02x", b & 0xff));
         }
         return result.toString();
      } catch (Exception e) {
         return null;
      }
   }

   // Register user
   public boolean registerUser(String firstname,
                               String lastname,
                               String phone,
                               String username,
                               String password) {
      SQLiteDatabase db = this.getWritableDatabase();

      String salt = generateSalt();
      String hashedPassword = hashPassword(password, salt);

      if (hashedPassword == null) {
         return false;
      }

      ContentValues values = new ContentValues();
      values.put("firstname", firstname);
      values.put("lastname", lastname);
      values.put("phone", phone);
      values.put("username", username);
      values.put("password", hashedPassword);
      values.put("salt", salt);

      long result = db.insert(TABLE_USER, null, values);
      db.close();
      return result != -1;
   }

   public Cursor LoginActivity(String username, String password) {
      SQLiteDatabase db = this.getReadableDatabase();
      Cursor cursor = db.query(
              TABLE_USER,
              null,
              "username = ?",
              new String[]{username},
              null, null, null);

      if (cursor.moveToFirst()) {
         String storedSalt = cursor.getString(cursor.getColumnIndexOrThrow("salt"));
         String storedPassword = cursor.getString(cursor.getColumnIndexOrThrow("password"));
         String hashedPassword = hashPassword(password, storedSalt);

         if (hashedPassword != null && hashedPassword.equals(storedPassword)) {
            return cursor;
         }
      }
      cursor.close();
      return null;
   }
}
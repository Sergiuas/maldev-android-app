package com.example.proiectandroid2025.models;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "tests")
public class Test implements Parcelable {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String title;
    private int number_of_questions;
    private int score;

    @Ignore
    public Test(String title, int number_of_questions, int score) {
        this.title = title;
        this.number_of_questions = number_of_questions;
        this.score = score;
    }

    public Test(int id, String title, int number_of_questions, int score) {
        this.id = id;
        this.title = title;
        this.number_of_questions = number_of_questions;
        this.score = score;
    }

    protected Test(Parcel in) {
        id = in.readInt();
        title = in.readString();
        number_of_questions = in.readInt();
        score = in.readInt();
    }

    public static final Creator<Test> CREATOR = new Creator<Test>() {
        @Override
        public Test createFromParcel(Parcel in) {
            return new Test(in);
        }

        @Override
        public Test[] newArray(int size) {
            return new Test[size];
        }
    };

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNumber_of_questions() {
        return number_of_questions;
    }

    public void setNumber_of_questions(int number_of_questions) {
        this.number_of_questions = number_of_questions;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(title);
        dest.writeInt(number_of_questions);
        dest.writeInt(score);
    }
}

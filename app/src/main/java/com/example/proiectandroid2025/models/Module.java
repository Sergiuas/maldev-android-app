package com.example.proiectandroid2025.models;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "modules")
public class Module implements Parcelable {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String title;
    private String content;
    private String code;
    private boolean learned;
    private String difficulty;

    @Ignore
    public Module(String title, String content, String code, boolean learned, String difficulty) {
        this.title = title;
        this.content = content;
        this.code = code;
        this.learned = learned;
        this.difficulty = difficulty;
    }

    public Module(int id, String title, String content, String code, boolean learned, String difficulty) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.code = code;
        this.learned = learned;
        this.difficulty = difficulty;
    }

    public static final Creator<Module> CREATOR = new Creator<Module>() {
        @Override
        public Module createFromParcel(Parcel in) {
            return new Module(in);
        }

        @Override
        public Module[] newArray(int size) {
            return new Module[size];
        }
    };

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    protected Module(Parcel in){
        id = in.readInt();
        title = in.readString();
        content = in.readString();
        code = in.readString();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(title);
        dest.writeString(content);
        dest.writeString(code);
    }

    public boolean isLearned() {
        return learned;
    }

    public void setLearned(boolean learned) {
        this.learned = learned;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
}

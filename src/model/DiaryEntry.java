
package model;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DiaryEntry {

    private String mood;
    private String diary;
    private String date;

    public DiaryEntry(String mood, String diary) {
        this.mood = mood;
        this.diary = diary;

        SimpleDateFormat sdf =
                new SimpleDateFormat("dd-MM-yyyy HH:mm");

        date = sdf.format(new Date());
    }

    public String getMood() {
        return mood;
    }

    public String getDiary() {
        return diary;
    }

    public String getDate() {
        return date;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public void setDiary(String diary) {
        this.diary = diary;
    }

    public String toString() {
        return date + " | " + mood + " | " + diary;
    }
}

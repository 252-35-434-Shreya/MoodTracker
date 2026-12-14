
package service;

import java.util.ArrayList;
import model.DiaryEntry;

public class DiaryManager {

    private ArrayList<DiaryEntry> entries;

    public DiaryManager() {
        entries = new ArrayList<DiaryEntry>();
    }

    public void addEntry(String mood, String diary) {
        entries.add(new DiaryEntry(mood, diary));
    }

    public ArrayList<DiaryEntry> getHistory() {
        return entries;
    }

    public void deleteEntry(int index) {
        entries.remove(index);
    }

    public void editEntry(int index, String diary) {
        entries.get(index).setDiary(diary);
    }

    public int countMood(String mood) {

        int count = 0;

        for (DiaryEntry entry : entries) {
            if (entry.getMood().equals(mood)) {
                count++;
            }
        }

        return count;
    }

    public int todayCount() {

        String today = new java.text.SimpleDateFormat(
                "dd-MM-yyyy").format(new java.util.Date());

        int count = 0;

        for (DiaryEntry entry : entries) {
            if (entry.getDate().startsWith(today)) {
                count++;
            }
        }

        return count;
    }
}

package Diary;

import java.util.ArrayList;
import java.util.List;

public class Diary {

    private String username;
    private String password;
    private boolean isLocked = true;
    private List<Entry> entries = new ArrayList<>();

    public Diary(String username, String password) {
        this.username = username;
        this.password = password;
        this.isLocked = true;
    }

    public void unlockDiary (String password) {
        if(this.password.equals(password)){
            isLocked = false;
        }
        else {
            throw new IllegalArgumentException("Wrong password, try again!");
        }
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void createEntry(int id, String title, String body) {
        Entry entry = new Entry(id, title, body);
        entries.add(entry);
    }

    public void deleteEntry(int id) {
        for(int index = 0; index < entries.size(); index++){
            if(entries.get(index).getId() == id) {
                entries.remove(index);
                break;
            }

        }
    }

    public Entry findEntryById(int id) {
        for(Entry entry : entries) {
            if(entry.getId() == id) {
                return entry;
            }
        }
        return null;
    }

    public void updateEntry(int id, String title, String body) {
       Entry entry = findEntryById(id);

       if(entry != null) {
           entry.setTitle(title);
           entry.setBody(body);
       }
    }

    public String getUsername() {
        return username;
    }

    public int getNumberOfEntries() {
        return entries.size();
    }

}

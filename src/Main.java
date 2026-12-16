package Diary;

public class Main {
    private Diary diary;

    public static void main (String[] args) {
        Main app = new Main();

        app.diary = new Diary("Fola", "1234");

        System.out.println("Diary application started");
    }
}

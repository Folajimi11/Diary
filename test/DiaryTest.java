import Diary.Diary;
import Diary.Entry;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class DiaryTest {

    private Diary diary;

    @BeforeEach
    public void setUp(){
        diary = new Diary("Folajimi1", "1234");
    }

    @Test
    public void testThatDiaryCanBeCreated() {
        Diary newDiary = new Diary("Fuhad", "2026");
    }

    @Test
    public void testThatDiaryIsLocked_WhenCreated(){
        assertTrue(diary.isLocked());
    }

    @Test
    public void testThatDiaryCanBeUnlockedWithTheCorrectPassword() {
        diary.unlockDiary("1234");
        assertFalse(diary.isLocked());

    }

    @Test
    public void testThatDiaryCantBeUnlockedWithAWrongPassword(){
        try{
            diary.unlockDiary("2035");
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    @Test
    public void testThatICanCreateAnEntry(){
        Entry entry = new Entry(22, "The Lost Boy", "i visited semicolon today");
    }

    @Test
    public void testThatMyDiaryCanContainMultipleEntries() {
        diary.createEntry(27, "The homeless", "william is an homeless boy in semicolon");
        diary.createEntry(31, "Where do we go from here", "I dont even know what to say or do anymore");
        diary.createEntry(21, "There's still hope", "Dont you give up young lad!");

        assertEquals(3, diary.getNumberOfEntries());
    }

    @Test
    public void testThatICanDeleteAnEntry_ById() {
        diary.createEntry(27, "The homeless", "william is an homeless boy in semicolon");
        diary.createEntry(31, "Where do we go from here", "I dont even know what to say or do anymore");
        diary.createEntry(21, "There's still hope", "Dont you give up young lad!");

        diary.deleteEntry(21);
        assertEquals(2, diary.getNumberOfEntries());
    }
//
//    @Test
//    public void testThatEntryCanBeFoundById() {
//        Diary diary1 = new Diary("Folajimi1", "1234");
//        diary1.createEntry(27, "The homeless", "william is an homeless boy in semicolon");
//
//        Diary diary2 = new Diary("Fuhad", "1324");
//        diary.createEntry(31, "Where do we go from here", "I dont even know what to say or do anymore");
//
//        Diary diary3 = new Diary("Okiki", "2314");
//        diary.createEntry(21, "There's still hope", "Dont you give up young lad!");
//
//        Entry foundEntry = diary2.findEntryById(31);
//
//        assertEquals(31, foundEntry.getId());
//    }


}


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class Storage implements IStorage {
    private final List<String> items;
    
    private Semaphore access;
    private Semaphore full;
    private Semaphore empty;
    private int addedCount = 0;
    private int takenCount = 0;

    public Storage(int storageSize) {
        items = new ArrayList<>();
        access = new Semaphore(1);
        full = new Semaphore(storageSize);
        empty = new Semaphore(0);
    }

    @Override
    public void add(String item) {
        try {
            full.acquire(); 
            access.acquire();
            
            items.add(item);
            System.out.println("Added: " + item);
            System.out.println("Total added: " + ++addedCount);
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            access.release();
            empty.release();
        }
    }

    @Override
    public String take() {
        String item = null;
        try {
            empty.acquire(); 
            access.acquire(); 
            
            item = items.get(0);
            items.remove(0);
            System.out.println("Taken: " + item);
            System.out.println("Total taken: " + ++takenCount);
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            access.release();
            full.release();
        }
        
        return item;
    }
}
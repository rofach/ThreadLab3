import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Semaphore;

public class StorageWithQueue implements IStorage {
    private ConcurrentLinkedQueue<String> items;
    private Semaphore full;
    private Semaphore empty;
    private int addedCount = 0;
    private int takenCount = 0;

    public StorageWithQueue(int storageSize) {
        items = new ConcurrentLinkedQueue<>();
        full = new Semaphore(storageSize);
        empty = new Semaphore(0);
    }

    @Override
    public void add(String item) {
        try {
            full.acquire();
            items.add(item);
            System.out.println("Added: " + item);
            System.out.println("Total added: " + ++addedCount);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            empty.release();
        }
    }

    @Override
    public String take() {
        String item = null;
        try {
            empty.acquire();
            item = items.poll();
            if (item != null) {
                System.out.println("Taken: " + item);
                System.out.println("Total taken: " + ++takenCount);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            full.release();
        }
        return item;
    }
}
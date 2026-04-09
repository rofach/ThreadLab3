public class Producer implements Runnable {
    private final int produceCount;
    private final IStorage storage;

    public Producer(int produceCount, IStorage storage) {
        this.produceCount = produceCount;
        this.storage = storage;
    }

    @Override
    public void run() {
        for (int i = 0; i < produceCount; i++) {
            String item = "Item " + (i + 1) + "-" + Thread.currentThread().getId();
            storage.add(item);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
public class Consumer implements Runnable {
    private final int consumeCount;
    private final IStorage storage;

    public Consumer(int consumeCount, IStorage storage) {
        this.consumeCount = consumeCount;
        this.storage = storage;
    }

    @Override
    public void run() {
        for (int i = 0; i < consumeCount; i++) {
            String item = storage.take();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
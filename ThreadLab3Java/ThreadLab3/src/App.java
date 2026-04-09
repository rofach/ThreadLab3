public class App {
    public static void main(String[] args) throws Exception {
        int storageSize = 5;
        int numProducers = 3;
        int numConsumers = 6;
        int itemsPerProducer = 10;
        int itemsPerConsumer = 20;

        // IStorage storage = new StorageWithQueue(storageSize);
        IStorage storage = new Storage(storageSize);

        for (int i = 0; i < numProducers; i++) {
            Producer producer = new Producer(itemsPerProducer, storage);
            new Thread(producer).start();
        }

        for (int i = 0; i < numConsumers; i++) {
            Consumer consumer = new Consumer(itemsPerConsumer, storage);
            new Thread(consumer).start();
        }
    }
}

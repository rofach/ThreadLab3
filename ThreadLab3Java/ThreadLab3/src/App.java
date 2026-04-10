public class App {
    public static void main(String[] args) throws Exception {
        int storageSize = 3;
        int numProducers = 5;
        int numConsumers = 3;
        int totalItems = 20;

        IStorage storage = new Storage(storageSize); 
        // IStorage storage = new StorageWithQueue(storageSize);
        int itemsForProducer = totalItems / numProducers;
        for (int i = 0; i < numProducers; i++) {          
            if (i < totalItems % numProducers) {
                itemsForProducer++;
            }

            Producer producer = new Producer(itemsForProducer, storage);
            new Thread(producer).start();
        }
        
        int itemsForConsumer = totalItems / numConsumers;
        for (int i = 0; i < numConsumers; i++) {
            if (i < totalItems % numConsumers) {
                itemsForConsumer++;
            }

            Consumer consumer = new Consumer(itemsForConsumer, storage);
            new Thread(consumer).start();
        }
    }
}

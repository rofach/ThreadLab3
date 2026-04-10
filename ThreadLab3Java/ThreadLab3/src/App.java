public class App {
    public static void main(String[] args) throws Exception {
        int storageSize = 3;
        int numProducers = 3;
        int numConsumers = 2;
        int totalItems = 9;

        IStorage storage = new Storage(storageSize); 
        // IStorage storage = new StorageWithQueue(storageSize);

        int baseItemsPerProducer = totalItems / numProducers;

        for (int i = 0; i < numProducers; i++) {          
            int itemsForProducer = baseItemsPerProducer;
            if (i < totalItems % numProducers) {
                itemsForProducer++;
            }

            Producer producer = new Producer(itemsForProducer, storage);
            new Thread(producer).start();
        }
        
        int baseItemsPerConsumer = totalItems / numConsumers;

        for (int i = 0; i < numConsumers; i++) {
            int itemsForConsumer = baseItemsPerConsumer;
            if (i < totalItems % numConsumers) {
                itemsForConsumer++;
            }

            Consumer consumer = new Consumer(itemsForConsumer, storage);
            new Thread(consumer).start();
        }
    }
}

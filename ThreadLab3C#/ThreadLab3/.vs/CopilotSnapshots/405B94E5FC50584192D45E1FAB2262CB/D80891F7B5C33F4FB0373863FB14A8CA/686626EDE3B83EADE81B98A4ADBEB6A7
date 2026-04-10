namespace ThreadLab;

public static class Program
{
    static void Main(string[] args)
    {
        int storageSize = 3;
        int numProducers = 5;
        int numConsumers = 3;
        int totalItems = 20;

        var storage = new Storage(storageSize);
        //var storage = new StorageWithQueue(storageSize);

        int baseItemsPerProducer = totalItems / numProducers;

        for (int i = 0; i < numProducers; i++)
        {
            int items = baseItemsPerProducer + (i < totalItems % numProducers ? 1 : 0);
            Producer producer = new Producer(items, storage);
            Thread producerThread = new Thread(producer.Produce);
            producerThread.Start();
        }

        int baseItemsPerConsumer = totalItems / numConsumers;

        for (int i = 0; i < numConsumers; i++)
        {
            int items = baseItemsPerConsumer + (i < totalItems % numConsumers ? 1 : 0);
            Consumer consumer = new Consumer(items, storage);
            Thread consumerThread = new Thread(consumer.Consume);
            consumerThread.Start();
        }
    }
}
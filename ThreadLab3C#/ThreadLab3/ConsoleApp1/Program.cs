namespace ThreadLab;

public static class Program
{
    static void Main(string[] args)
    {
        int storageSize = 5;
        int numProducers = 3;
        int numConsumers = 6;
        int itemsPerProducer = 3;
        int itemsPerConsumer = 5;

        var storage = new Storage(storageSize);
        //var storage = new StorageWithQueue(storageSize);

        for (int i = 0; i < numProducers; i++)
        {
            Producer producer = new Producer(itemsPerProducer, storage);
            Thread producerThread = new Thread(producer.Produce);
            producerThread.Start();
        }

        for (int i = 0; i < numConsumers; i++)
        {
            Consumer consumer = new Consumer(itemsPerConsumer, storage);
            Thread consumerThread = new Thread(consumer.Consume);
            consumerThread.Start();
        }
    }
}
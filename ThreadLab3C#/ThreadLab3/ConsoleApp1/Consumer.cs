namespace ThreadLab;

public class Consumer
{
    private readonly int _consumeCount;
    private readonly IStorage _storage;

    public Consumer(int consumeCount, IStorage storage)
    {
        _consumeCount = consumeCount;
        _storage = storage;
    }

    public void Consume()
    {
        for (int i = 0; i < _consumeCount; i++)
        {
            Thread.Sleep(2000);
            string item = _storage.Take();
        }
    }

}

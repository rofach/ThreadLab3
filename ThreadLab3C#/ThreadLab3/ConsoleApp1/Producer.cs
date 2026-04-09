using System;
using System.Collections.Generic;
namespace ThreadLab;

public class Producer
{
    private readonly int _produceCount;
    private readonly IStorage _storage;
    
    public Producer(int produceCount, IStorage storage)
    {
        _produceCount = produceCount;
        _storage = storage;
    }
    
    public void Produce()
    {
        for (int i = 0; i < _produceCount; i++)
        {
            string item = $"Item {i + 1}-{Thread.CurrentThread.ManagedThreadId}";
            _storage.Add(item);
            Thread.Sleep(500);
        }
    }
}

using System;
using System.Collections.Concurrent;
using System.Collections.Generic;
using System.Threading;

namespace ThreadLab
{
    public class Storage : IStorage
    {
        private readonly List<string> _items;
        private readonly Semaphore _access;
        private readonly Semaphore _full;
        private readonly Semaphore _empty;

        private int _totalAdded;
        private int _totalRemoved;

        public Storage(int storageSize)
        {
            _items = new List<string>();
            _access = new Semaphore(1, 1);
            _full = new Semaphore(storageSize, storageSize);
            _empty = new Semaphore(0, storageSize);
            _totalAdded = 0;
            _totalRemoved = 0;
        }

        public void Add(string item)
        {
            _full.WaitOne();
            _access.WaitOne();
            _items.Add(item);
            Console.WriteLine($"Added: {item}");
            Console.WriteLine($"Total Added: {++_totalAdded}");
            _access.Release();
            _empty.Release();
        }

        public string Take()
        {
            _empty.WaitOne();
            _access.WaitOne();
            string item = _items[0];
            _items.RemoveAt(0);
            Console.WriteLine($"Taken: {item}");
            Console.WriteLine($"Total Removed: {++_totalRemoved}");
            _access.Release();
            _full.Release();
            return item;
        }
    }
}

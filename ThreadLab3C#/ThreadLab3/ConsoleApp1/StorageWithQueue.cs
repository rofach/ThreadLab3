using System;
using System.Collections.Concurrent;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace ThreadLab
{
    public class StorageWithQueue : IStorage
    {
        private readonly ConcurrentQueue<string> _items;

        private readonly Semaphore _full;
        private readonly Semaphore _empty;

        private int _totalAdded;
        private int _totalRemoved;

        public StorageWithQueue(int storageSize)
        {
            _items = new ConcurrentQueue<string>();
            _full = new Semaphore(storageSize, storageSize);
            _empty = new Semaphore(0, storageSize);
        }

        public void Add(string item)
        {
            _full.WaitOne();

            _items.Enqueue(item);
            Console.WriteLine($"Added: {item}");
            Console.WriteLine($"Total Added: {++_totalAdded}");
            _empty.Release();
        }

        public string? Take()
        {
            _empty.WaitOne();

            if (_items.TryDequeue(out string? item))
            {
                Console.WriteLine($"Taken: {item}");
                Console.WriteLine($"Total Removed: {++_totalRemoved}");
                _full.Release();
                return item;
            }

            return null;
        }
    }
}

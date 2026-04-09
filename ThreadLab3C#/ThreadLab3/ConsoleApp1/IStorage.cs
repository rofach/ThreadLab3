using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace ThreadLab
{
    public interface IStorage
    {
        void Add(string item);
        string? Take();
    }
}

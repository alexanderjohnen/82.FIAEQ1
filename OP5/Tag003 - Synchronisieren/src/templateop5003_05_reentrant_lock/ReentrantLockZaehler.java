package templateop5003_05_reentrant_lock;

import templateop5003_01_zaehler.IZaehler;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockZaehler implements IZaehler
{
    private int value;
    private final Lock lock = new ReentrantLock();

    @Override
    public void add()
    {

        lock.lock();
        try
        {
            this.value++;
        } finally
        {
            lock.unlock();
        }
    }

    @Override
    public int getValue()
    {
        return this.value;
    }
}

package templateop5003_04_synchronized_add_block;

import templateop5003_01_zaehler.IZaehler;

public class SynchronisierterBlockZaehler implements IZaehler
{
    private int value;
    private final Object lock = new Object();

    @Override
    public void add()
    {
        synchronized (lock)
        {
            this.value++;
        }
    }

    @Override
    public int getValue()
    {
        return this.value;
    }
}

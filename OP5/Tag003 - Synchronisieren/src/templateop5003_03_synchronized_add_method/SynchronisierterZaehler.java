package templateop5003_03_synchronized_add_method;

import templateop5003_01_zaehler.IZaehler;

public class SynchronisierterZaehler implements IZaehler
{
    private int value;

    @Override
    public synchronized void add()
    {
        this.value++;
    }

    @Override
    public int getValue()
    {
        return this.value;
    }
}

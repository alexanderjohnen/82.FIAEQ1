package templateop5003_06_atomic_integer;

import templateop5003_01_zaehler.IZaehler;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicIntegerZaehler implements IZaehler
{

    private final AtomicInteger value = new AtomicInteger(0);

    @Override
    public void add()
    {
        this.value.incrementAndGet();
    }

    @Override
    public int getValue()
    {
        return this.value.get();
    }
}

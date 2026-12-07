package templateop5003_02_problem_race_conditions;

import templateop5003_01_zaehler.IZaehler;

public class UnsichererZaehler implements IZaehler
{
    private int value;

    @Override
    public void add()
    {
        this.value = this.value + 1;
    }

    @Override
    public int getValue()
    {
        return this.value;
    }
}

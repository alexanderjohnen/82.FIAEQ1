package aufgabenop5001_02;

public class Zahlenausgabe
{
    static void main()
    {
        int[] zahlen = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        Thread ungeradeZahlen = new Thread(() ->
        {
            for (int zahl : zahlen)
            {
                if (zahl % 2 != 0)
                {
                    System.out.println(zahl);
                }
            }
        });

        ungeradeZahlen.start();

        for (int zahl : zahlen)
        {
            if (zahl % 2 == 0)
            {
                System.out.println(zahl);
            }
        }
    }
}

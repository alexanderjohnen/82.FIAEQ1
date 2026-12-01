package templateop5002_01_fixed_threadpool;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class FixedThreadPoolDemo
{
    static void main()
    {
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        for (int nummer = 1; nummer <= 3 ; nummer++)
        {
            final int downloadNummer = nummer;
            executorService.execute(() -> simuliereDownloads(downloadNummer));
        }

        executorService.shutdown();

        try
        {
            boolean executorBeendet = executorService.awaitTermination(1, TimeUnit.MINUTES);
        } catch (InterruptedException e)
        {
            throw new RuntimeException(e);
        }
    }

    private static void simuliereDownloads(int nummer)
    {
        System.out.println("Download " + nummer + " startet auf " + Thread.currentThread().getName());
        try
        {
            Thread.sleep(2000);
        } catch (InterruptedException e)
        {
            System.out.println("Download " + nummer + " wird abgebrochen.");
            return;
        }

        System.out.println("Download " + nummer + " endet auf " + Thread.currentThread().getName());

    }
}

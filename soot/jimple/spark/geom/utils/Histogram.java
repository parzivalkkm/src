// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Histogram.java

package soot.jimple.spark.geom.utils;

import java.io.PrintStream;

public class Histogram
{

    public Histogram(int limits[])
    {
        count = 0;
        results = null;
        this.limits = limits;
        results = new int[limits.length + 1];
        for(int i = 0; i <= limits.length; i++)
            results[i] = 0;

    }

    public void printResult(PrintStream output)
    {
        if(count == 0)
        {
            output.println("No samples are inserted, no output!");
            return;
        }
        output.println((new StringBuilder()).append("Samples : ").append(count).toString());
        for(int i = 0; i < results.length; i++)
        {
            if(i == 0)
                output.print((new StringBuilder()).append("<=").append(limits[0]).append(": ").append(results[i]).toString());
            else
            if(i == results.length - 1)
                output.print((new StringBuilder()).append(">").append(limits[limits.length - 1]).append(": ").append(results[i]).toString());
            else
                output.print((new StringBuilder()).append(limits[i - 1]).append("< x <=").append(limits[i]).append(": ").append(results[i]).toString());
            output.printf(", percentage = %.2f\n", new Object[] {
                Double.valueOf(((double)results[i] * 100D) / (double)count)
            });
        }

    }

    public void printResult(PrintStream output, String title)
    {
        output.println(title);
        printResult(output);
    }

    public void printResult(PrintStream output, String title, Histogram other)
    {
        output.println(title);
        if(count == 0)
        {
            output.println("No samples are inserted, no output!");
            return;
        }
        output.println((new StringBuilder()).append("Samples : ").append(count).append(" (").append(other.count).append(")").toString());
        for(int i = 0; i < results.length; i++)
        {
            if(i == 0)
                output.printf("<= %d: %d (%d)", new Object[] {
                    Integer.valueOf(limits[0]), Integer.valueOf(results[i]), Integer.valueOf(other.results[i])
                });
            else
            if(i == results.length - 1)
                output.printf("> %d: %d (%d)", new Object[] {
                    Integer.valueOf(limits[limits.length - 1]), Integer.valueOf(results[i]), Integer.valueOf(other.results[i])
                });
            else
                output.printf("%d < x <= %d: %d (%d)", new Object[] {
                    Integer.valueOf(limits[i - 1]), Integer.valueOf(limits[i]), Integer.valueOf(results[i]), Integer.valueOf(other.results[i])
                });
            output.printf(", percentage = %.2f%% (%.2f%%) \n", new Object[] {
                Double.valueOf(((double)results[i] * 100D) / (double)count), Double.valueOf(((double)other.results[i] * 100D) / (double)other.count)
            });
        }

        output.println();
    }

    public void addNumber(int num)
    {
        count++;
        int i = 0;
        i = 0;
        do
        {
            if(i >= limits.length)
                break;
            if(num <= limits[i])
            {
                results[i]++;
                break;
            }
            i++;
        } while(true);
        if(i == limits.length)
            results[i]++;
    }

    public void merge(Histogram other)
    {
        for(int i = 0; i <= limits.length; i++)
            results[i] += other.results[i];

        count += other.count;
    }

    public int getTotalNumofSamples()
    {
        return count;
    }

    public void scaleToSamples(int usrSamples)
    {
        double ratio = (double)usrSamples / (double)count;
        count = 0;
        for(int i = 0; i <= limits.length; i++)
        {
            results[i] = (int)Math.round((double)results[i] * ratio);
            count += results[i];
        }

    }

    public int getResult(int inx)
    {
        if(inx >= limits.length)
            return 0;
        else
            return results[inx];
    }

    private int limits[];
    private int count;
    private int results[];
}

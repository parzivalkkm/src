// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomTools.java

package org.graphstream.algorithm.util;

import java.util.*;

public class RandomTools
{

    public RandomTools()
    {
    }

    public static double exponential(Random rnd)
    {
        int z = -1;
        double y;
        int k;
        do
        {
            double w = y = rnd.nextDouble();
            k = 1;
            do
            {
                double u = rnd.nextDouble();
                if(u > w)
                    break;
                w = u;
                k++;
            } while(true);
            z++;
        } while((k & 1) == 0);
        return (double)z + y;
    }

    public static int binomial(int n, double p, Random rnd)
    {
        double q = -Math.log(1.0D - p);
        int x = 0;
        double s = 0.0D;
        do
        {
            s += exponential(rnd) / (double)(n - x);
            x++;
        } while(s <= q);
        return x - 1;
    }

    public static Set randomKsubset(int n, int k, Set subset, Random rnd)
    {
        if(subset == null)
            subset = new HashSet((4 * k) / 3 + 1);
        else
            subset.clear();
        for(int i = n - k; i < n; i++)
        {
            int j = rnd.nextInt(i + 1);
            subset.add(Integer.valueOf(subset.contains(Integer.valueOf(j)) ? i : j));
        }

        return subset;
    }

    public static Set randomPsubset(int n, double p, Set subset, Random rnd)
    {
        return randomKsubset(n, binomial(n, p, rnd), subset, rnd);
    }
}

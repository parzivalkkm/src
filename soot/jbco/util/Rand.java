// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Rand.java

package soot.jbco.util;

import java.util.Random;

public class Rand
{

    public Rand()
    {
    }

    public static int getInt(int n)
    {
        return r.nextInt(n);
    }

    public static int getInt()
    {
        return r.nextInt();
    }

    public static float getFloat()
    {
        return r.nextFloat();
    }

    public static long getLong()
    {
        return r.nextLong();
    }

    public static double getDouble()
    {
        return r.nextDouble();
    }

    private static final Random r = new Random(1L);

}

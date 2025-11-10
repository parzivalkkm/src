// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Test.java

package org.miv.mbox;

import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Test
{

    public static void main(String args[])
    {
        try
        {
            new Test();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public Test()
        throws SecurityException, NoSuchMethodException, IllegalArgumentException, IllegalAccessException, InvocationTargetException
    {
        int N = 0x186a0;
        long t1 = System.nanoTime();
        for(int i = 0; i < N; i++)
            truc();

        long t2 = System.nanoTime();
        float T1 = t2 - t1;
        Class c = getClass();
        Method m = c.getMethod("truc", new Class[0]);
        t1 = System.nanoTime();
        for(int i = 0; i < N; i++)
            m.invoke(this, new Object[0]);

        t2 = System.nanoTime();
        float T2 = t2 - t1;
        T1 /= 1E+009F;
        T2 /= 1E+009F;
        System.out.printf("Times :%n", new Object[0]);
        System.out.printf("   normal %f secs%n", new Object[] {
            Float.valueOf(T1)
        });
        System.out.printf("   invoke %f secs%n", new Object[] {
            Float.valueOf(T2)
        });
        System.out.flush();
    }

    public float truc()
    {
        float a = 5F;
        float b = 2.0F;
        for(int i = 0; i < 10000; i++)
            a += b;

        return a;
    }
}

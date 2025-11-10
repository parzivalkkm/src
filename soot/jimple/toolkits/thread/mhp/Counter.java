// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Counter.java

package soot.jimple.toolkits.thread.mhp;


public class Counter
{

    Counter()
    {
    }

    protected static int getTagNo()
    {
        return tagNo++;
    }

    protected static int getObjNo()
    {
        return objNo++;
    }

    protected static int getThreadNo()
    {
        return threadNo++;
    }

    private static int tagNo = 0;
    private static int objNo = 0;
    private static int threadNo = 0;

}

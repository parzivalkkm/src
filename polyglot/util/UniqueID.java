// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UniqueID.java

package polyglot.util;


public class UniqueID
{

    public UniqueID()
    {
    }

    public static String newID(String s)
    {
        String uid = s + "$" + count;
        count++;
        return uid;
    }

    public static int newIntID()
    {
        return icount++;
    }

    private static int count = 0;
    private static int icount = 0;

}

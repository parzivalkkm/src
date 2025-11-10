// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Version.java

package junit.runner;

import java.io.PrintStream;

public class Version
{

    private Version()
    {
    }

    public static String id()
    {
        return "4.12";
    }

    public static void main(String args[])
    {
        System.out.println(id());
    }
}

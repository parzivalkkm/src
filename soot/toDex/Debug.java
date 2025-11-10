// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Debug.java

package soot.toDex;

import java.io.PrintStream;
import soot.options.Options;

public class Debug
{

    public Debug()
    {
    }

    public static transient void printDbg(String s, Object objects[])
    {
        TODEX_DEBUG = Options.v().verbose();
        if(TODEX_DEBUG)
        {
            Object aobj[] = objects;
            int i = aobj.length;
            for(int j = 0; j < i; j++)
            {
                Object o = aobj[j];
                s = (new StringBuilder()).append(s).append(o.toString()).toString();
            }

            System.out.println(s);
        }
    }

    public static transient void printDbg(boolean c, String s, Object objects[])
    {
        if(c)
            printDbg(s, objects);
    }

    public static boolean TODEX_DEBUG;
}

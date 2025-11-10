// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeWriter.java

package polyglot.util;


class Overrun extends Exception
{

    private Overrun()
    {
    }

    static Overrun overrun(int amount, int type)
    {
        overrun.amount = amount;
        overrun.type = type;
        return overrun;
    }

    int amount;
    int type;
    static final int POS = 0;
    static final int WIDTH = 1;
    static final int FIN = 2;
    private static final Overrun overrun = new Overrun();

}

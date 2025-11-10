// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Code.java

package ppg.code;


public abstract class Code
{

    public Code()
    {
    }

    public abstract Object clone();

    public void append(String s)
    {
        value += "\n" + s;
    }

    public void prepend(String s)
    {
        value = s + "\n" + value;
    }

    public abstract String toString();

    protected String value;
}

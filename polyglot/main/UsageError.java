// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UsageError.java

package polyglot.main;


public class UsageError extends Exception
{

    public UsageError(String s)
    {
        this(s, 1);
    }

    public UsageError(String s, int exitCode)
    {
        super(s);
        this.exitCode = exitCode;
    }

    final int exitCode;
}

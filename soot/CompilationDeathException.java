// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompilationDeathException.java

package soot;


public class CompilationDeathException extends RuntimeException
{

    public CompilationDeathException(String msg, Throwable t)
    {
        super(msg, t);
        mStatus = 0;
    }

    public CompilationDeathException(String msg)
    {
        super(msg);
        mStatus = 0;
    }

    public CompilationDeathException(int status, String msg)
    {
        super(msg);
        mStatus = status;
    }

    public CompilationDeathException(int status)
    {
        mStatus = status;
    }

    public int getStatus()
    {
        return mStatus;
    }

    public static final int COMPILATION_ABORTED = 0;
    public static final int COMPILATION_SUCCEEDED = 1;
    private final int mStatus;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TestRunListener.java

package junit.runner;


public interface TestRunListener
{

    public abstract void testRunStarted(String s, int i);

    public abstract void testRunEnded(long l);

    public abstract void testRunStopped(long l);

    public abstract void testStarted(String s);

    public abstract void testEnded(String s);

    public abstract void testFailed(int i, String s, String s1);

    public static final int STATUS_ERROR = 1;
    public static final int STATUS_FAILURE = 2;
}

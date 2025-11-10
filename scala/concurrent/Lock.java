// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Lock.scala

package scala.concurrent;


public class Lock
{

    public boolean available()
    {
        return available;
    }

    public void available_$eq(boolean x$1)
    {
        available = x$1;
    }

    public synchronized void acquire()
    {
        do
        {
            if(available())
            {
                available_$eq(false);
                return;
            }
            wait();
        } while(true);
    }

    public synchronized void release()
    {
        available_$eq(true);
        notify();
    }

    public Lock()
    {
        available = true;
    }

    private boolean available;
}

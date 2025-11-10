// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TransferQueue.java

package scala.concurrent.forkjoin;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

public interface TransferQueue
    extends BlockingQueue
{

    public abstract boolean tryTransfer(Object obj);

    public abstract void transfer(Object obj)
        throws InterruptedException;

    public abstract boolean tryTransfer(Object obj, long l, TimeUnit timeunit)
        throws InterruptedException;

    public abstract boolean hasWaitingConsumer();

    public abstract int getWaitingConsumerCount();
}

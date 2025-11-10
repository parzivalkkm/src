// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QueueFactory.java

package ch.qos.logback.core.net;

import java.util.concurrent.LinkedBlockingDeque;

public class QueueFactory
{

    public QueueFactory()
    {
    }

    public LinkedBlockingDeque newLinkedBlockingDeque(int capacity)
    {
        int actualCapacity = capacity >= 1 ? capacity : 1;
        return new LinkedBlockingDeque(actualCapacity);
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MemoryUsageMessage.java

package org.jfree.base.log;


public class MemoryUsageMessage
{

    public MemoryUsageMessage(String message)
    {
        this.message = message;
    }

    public String toString()
    {
        return message + "Free: " + Runtime.getRuntime().freeMemory() + "; " + "Total: " + Runtime.getRuntime().totalMemory();
    }

    private final String message;
}

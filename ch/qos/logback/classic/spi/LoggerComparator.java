// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoggerComparator.java

package ch.qos.logback.classic.spi;

import ch.qos.logback.classic.Logger;
import java.util.Comparator;

public class LoggerComparator
    implements Comparator
{

    public LoggerComparator()
    {
    }

    public int compare(Logger l1, Logger l2)
    {
        if(l1.getName().equals(l2.getName()))
            return 0;
        if(l1.getName().equals("ROOT"))
            return -1;
        if(l2.getName().equals("ROOT"))
            return 1;
        else
            return l1.getName().compareTo(l2.getName());
    }

    public volatile int compare(Object obj, Object obj1)
    {
        return compare((Logger)obj, (Logger)obj1);
    }
}

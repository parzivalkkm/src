// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AppenderAttachableImpl.java

package ch.qos.logback.core.spi;

import ch.qos.logback.core.Appender;
import ch.qos.logback.core.util.COWArrayList;
import java.util.Iterator;

// Referenced classes of package ch.qos.logback.core.spi:
//            AppenderAttachable

public class AppenderAttachableImpl
    implements AppenderAttachable
{

    public AppenderAttachableImpl()
    {
    }

    public void addAppender(Appender newAppender)
    {
        if(newAppender == null)
        {
            throw new IllegalArgumentException("Null argument disallowed");
        } else
        {
            appenderList.addIfAbsent(newAppender);
            return;
        }
    }

    public int appendLoopOnAppenders(Object e)
    {
        int size = 0;
        Appender appenderArray[] = (Appender[])appenderList.asTypedArray();
        int len = appenderArray.length;
        for(int i = 0; i < len; i++)
        {
            appenderArray[i].doAppend(e);
            size++;
        }

        return size;
    }

    public Iterator iteratorForAppenders()
    {
        return appenderList.iterator();
    }

    public Appender getAppender(String name)
    {
        if(name == null)
            return null;
        for(Iterator iterator = appenderList.iterator(); iterator.hasNext();)
        {
            Appender appender = (Appender)iterator.next();
            if(name.equals(appender.getName()))
                return appender;
        }

        return null;
    }

    public boolean isAttached(Appender appender)
    {
        if(appender == null)
            return false;
        for(Iterator iterator = appenderList.iterator(); iterator.hasNext();)
        {
            Appender a = (Appender)iterator.next();
            if(a == appender)
                return true;
        }

        return false;
    }

    public void detachAndStopAllAppenders()
    {
        Appender a;
        for(Iterator iterator = appenderList.iterator(); iterator.hasNext(); a.stop())
            a = (Appender)iterator.next();

        appenderList.clear();
    }

    public boolean detachAppender(Appender appender)
    {
        if(appender == null)
        {
            return false;
        } else
        {
            boolean result = appenderList.remove(appender);
            return result;
        }
    }

    public boolean detachAppender(String name)
    {
        if(name == null)
            return false;
        boolean removed = false;
        Appender aappender[] = (Appender[])appenderList.asTypedArray();
        int i = aappender.length;
        int j = 0;
        do
        {
            if(j >= i)
                break;
            Appender a = aappender[j];
            if(name.equals(a.getName()))
            {
                removed = appenderList.remove(a);
                break;
            }
            j++;
        } while(true);
        return removed;
    }

    private final COWArrayList appenderList = new COWArrayList(new Appender[0]);
}

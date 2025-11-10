// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StatusBase.java

package ch.qos.logback.core.status;

import java.util.*;

// Referenced classes of package ch.qos.logback.core.status:
//            Status

public abstract class StatusBase
    implements Status
{

    StatusBase(int level, String msg, Object origin)
    {
        this(level, msg, origin, null);
    }

    StatusBase(int level, String msg, Object origin, Throwable t)
    {
        this.level = level;
        message = msg;
        this.origin = origin;
        throwable = t;
        timestamp = System.currentTimeMillis();
    }

    public synchronized void add(Status child)
    {
        if(child == null)
            throw new NullPointerException("Null values are not valid Status.");
        if(childrenList == null)
            childrenList = new ArrayList();
        childrenList.add(child);
    }

    public synchronized boolean hasChildren()
    {
        return childrenList != null && childrenList.size() > 0;
    }

    public synchronized Iterator iterator()
    {
        if(childrenList != null)
            return childrenList.iterator();
        else
            return EMPTY_LIST.iterator();
    }

    public synchronized boolean remove(Status statusToRemove)
    {
        if(childrenList == null)
            return false;
        else
            return childrenList.remove(statusToRemove);
    }

    public int getLevel()
    {
        return level;
    }

    public synchronized int getEffectiveLevel()
    {
        int result = level;
        Iterator it = iterator();
        do
        {
            if(!it.hasNext())
                break;
            Status s = (Status)it.next();
            int effLevel = s.getEffectiveLevel();
            if(effLevel > result)
                result = effLevel;
        } while(true);
        return result;
    }

    public String getMessage()
    {
        return message;
    }

    public Object getOrigin()
    {
        return origin;
    }

    public Throwable getThrowable()
    {
        return throwable;
    }

    public long getTimestamp()
    {
        return timestamp;
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder();
        switch(getEffectiveLevel())
        {
        case 0: // '\0'
            buf.append("INFO");
            break;

        case 1: // '\001'
            buf.append("WARN");
            break;

        case 2: // '\002'
            buf.append("ERROR");
            break;
        }
        if(origin != null)
        {
            buf.append(" in ");
            buf.append(origin);
            buf.append(" -");
        }
        buf.append(" ");
        buf.append(message);
        if(throwable != null)
        {
            buf.append(" ");
            buf.append(throwable);
        }
        return buf.toString();
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(o == null || getClass() != o.getClass())
        {
            return false;
        } else
        {
            StatusBase that = (StatusBase)o;
            return level == that.level && timestamp == that.timestamp && Objects.equals(message, that.message);
        }
    }

    public int hashCode()
    {
        return Objects.hash(new Object[] {
            Integer.valueOf(level), message, Long.valueOf(timestamp)
        });
    }

    private static final List EMPTY_LIST = new ArrayList(0);
    int level;
    final String message;
    final Object origin;
    List childrenList;
    Throwable throwable;
    long timestamp;

}

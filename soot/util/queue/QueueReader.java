// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QueueReader.java

package soot.util.queue;

import java.util.*;
import soot.util.Invalidable;

// Referenced classes of package soot.util.queue:
//            ChunkedQueue

public class QueueReader
    implements Iterator
{

    protected QueueReader(Object q[], int index)
    {
        this.q = q;
        this.index = index;
    }

    public Object next()
    {
        Object ret = null;
        do
        {
            if(q[index] == null)
                throw new NoSuchElementException();
            if(index == q.length - 1)
            {
                q = (Object[])(Object[])q[index];
                index = 0;
                if(q[index] == null)
                    throw new NoSuchElementException();
            }
            ret = q[index];
            if(ret == ChunkedQueue.NULL_CONST)
                ret = null;
            index++;
        } while(skip(ret));
        return ret;
    }

    protected boolean skip(Object ret)
    {
        if(ret instanceof Invalidable)
        {
            Invalidable invalidable = (Invalidable)ret;
            if(invalidable.isInvalid())
                return true;
        }
        return ret == ChunkedQueue.DELETED_CONST;
    }

    public boolean hasNext()
    {
        do
        {
            Object ret = q[index];
            if(ret == null)
                return false;
            if(index == q.length - 1)
            {
                q = (Object[])(Object[])ret;
                index = 0;
                if(q[index] == null)
                    return false;
            }
            if(skip(ret))
                index++;
            else
                return true;
        } while(true);
    }

    public void remove(Object o)
    {
        if(o instanceof Invalidable)
        {
            ((Invalidable)o).invalidate();
            return;
        } else
        {
            remove(((Collection) (Collections.singleton(o))));
            return;
        }
    }

    public void remove(Collection toRemove)
    {
        boolean allInvalidable = true;
        for(Iterator iterator = toRemove.iterator(); iterator.hasNext();)
        {
            Object o = iterator.next();
            if(!(o instanceof Invalidable))
                allInvalidable = false;
            else
                ((Invalidable)o).invalidate();
        }

        if(allInvalidable)
            return;
        int idx = 0;
        for(Object curQ[] = q; curQ[idx] != null; idx++)
        {
            if(idx == curQ.length - 1)
            {
                curQ = (Object[])(Object[])curQ[idx];
                idx = 0;
            }
            if(toRemove.contains(curQ[idx]))
                curQ[idx] = ChunkedQueue.DELETED_CONST;
        }

    }

    public void remove()
    {
        q[index - 1] = ChunkedQueue.DELETED_CONST;
    }

    public QueueReader clone()
    {
        return new QueueReader(q, index);
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        boolean isFirst = true;
        int idx = index;
        Object curArray[] = q;
        do
        {
            if(idx >= curArray.length)
                break;
            Object curObj = curArray[idx];
            if(curObj == null)
                break;
            if(isFirst)
                isFirst = false;
            else
                sb.append(", ");
            if(curObj instanceof Object[])
            {
                curArray = (Object[])(Object[])curObj;
                idx = 0;
            } else
            {
                sb.append(curObj.toString());
                idx++;
            }
        } while(true);
        sb.append("]");
        return sb.toString();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    protected Object q[];
    protected int index;
}

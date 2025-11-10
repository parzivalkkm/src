// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChunkedQueue.java

package soot.util.queue;


// Referenced classes of package soot.util.queue:
//            QueueReader

public class ChunkedQueue
{

    public ChunkedQueue()
    {
        q = new Object[60];
        index = 0;
    }

    public void add(Object o)
    {
        if(o == null)
            o = NULL_CONST;
        if(index == 59)
        {
            Object temp[] = new Object[60];
            q[index] = ((Object) (temp));
            q = temp;
            index = 0;
        }
        q[index++] = o;
    }

    public QueueReader reader()
    {
        return new QueueReader((Object[])q, index);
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

    protected static final Object NULL_CONST = new Object();
    protected static final Object DELETED_CONST = new Object();
    protected static final int LENGTH = 60;
    protected Object q[];
    protected int index;

}

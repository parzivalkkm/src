// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TSynchronizedRandomAccessShortList.java

package gnu.trove.impl.sync;

import gnu.trove.list.TShortList;
import java.util.RandomAccess;

// Referenced classes of package gnu.trove.impl.sync:
//            TSynchronizedShortList

public class TSynchronizedRandomAccessShortList extends TSynchronizedShortList
    implements RandomAccess
{

    public TSynchronizedRandomAccessShortList(TShortList list)
    {
        super(list);
    }

    public TSynchronizedRandomAccessShortList(TShortList list, Object mutex)
    {
        super(list, mutex);
    }

    public TShortList subList(int fromIndex, int toIndex)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return new TSynchronizedRandomAccessShortList(list.subList(fromIndex, toIndex), mutex);
        Exception exception;
        exception;
        throw exception;
    }

    private Object writeReplace()
    {
        return new TSynchronizedShortList(list);
    }

    static final long serialVersionUID = 0x153e0c6c865668d2L;
}

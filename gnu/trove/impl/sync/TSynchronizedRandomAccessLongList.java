// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TSynchronizedRandomAccessLongList.java

package gnu.trove.impl.sync;

import gnu.trove.list.TLongList;
import java.util.RandomAccess;

// Referenced classes of package gnu.trove.impl.sync:
//            TSynchronizedLongList

public class TSynchronizedRandomAccessLongList extends TSynchronizedLongList
    implements RandomAccess
{

    public TSynchronizedRandomAccessLongList(TLongList list)
    {
        super(list);
    }

    public TSynchronizedRandomAccessLongList(TLongList list, Object mutex)
    {
        super(list, mutex);
    }

    public TLongList subList(int fromIndex, int toIndex)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return new TSynchronizedRandomAccessLongList(list.subList(fromIndex, toIndex), mutex);
        Exception exception;
        exception;
        throw exception;
    }

    private Object writeReplace()
    {
        return new TSynchronizedLongList(list);
    }

    static final long serialVersionUID = 0x153e0c6c865668d2L;
}

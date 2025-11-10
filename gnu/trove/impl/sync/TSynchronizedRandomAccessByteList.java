// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TSynchronizedRandomAccessByteList.java

package gnu.trove.impl.sync;

import gnu.trove.list.TByteList;
import java.util.RandomAccess;

// Referenced classes of package gnu.trove.impl.sync:
//            TSynchronizedByteList

public class TSynchronizedRandomAccessByteList extends TSynchronizedByteList
    implements RandomAccess
{

    public TSynchronizedRandomAccessByteList(TByteList list)
    {
        super(list);
    }

    public TSynchronizedRandomAccessByteList(TByteList list, Object mutex)
    {
        super(list, mutex);
    }

    public TByteList subList(int fromIndex, int toIndex)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return new TSynchronizedRandomAccessByteList(list.subList(fromIndex, toIndex), mutex);
        Exception exception;
        exception;
        throw exception;
    }

    private Object writeReplace()
    {
        return new TSynchronizedByteList(list);
    }

    static final long serialVersionUID = 0x153e0c6c865668d2L;
}

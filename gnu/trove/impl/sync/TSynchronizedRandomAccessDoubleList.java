// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TSynchronizedRandomAccessDoubleList.java

package gnu.trove.impl.sync;

import gnu.trove.list.TDoubleList;
import java.util.RandomAccess;

// Referenced classes of package gnu.trove.impl.sync:
//            TSynchronizedDoubleList

public class TSynchronizedRandomAccessDoubleList extends TSynchronizedDoubleList
    implements RandomAccess
{

    public TSynchronizedRandomAccessDoubleList(TDoubleList list)
    {
        super(list);
    }

    public TSynchronizedRandomAccessDoubleList(TDoubleList list, Object mutex)
    {
        super(list, mutex);
    }

    public TDoubleList subList(int fromIndex, int toIndex)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return new TSynchronizedRandomAccessDoubleList(list.subList(fromIndex, toIndex), mutex);
        Exception exception;
        exception;
        throw exception;
    }

    private Object writeReplace()
    {
        return new TSynchronizedDoubleList(list);
    }

    static final long serialVersionUID = 0x153e0c6c865668d2L;
}

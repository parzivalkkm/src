// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TSynchronizedIntSet.java

package gnu.trove.impl.sync;

import gnu.trove.set.TIntSet;

// Referenced classes of package gnu.trove.impl.sync:
//            TSynchronizedIntCollection

public class TSynchronizedIntSet extends TSynchronizedIntCollection
    implements TIntSet
{

    public TSynchronizedIntSet(TIntSet s)
    {
        super(s);
    }

    public TSynchronizedIntSet(TIntSet s, Object mutex)
    {
        super(s, mutex);
    }

    public boolean equals(Object o)
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.equals(o);
        Exception exception;
        exception;
        throw exception;
    }

    public int hashCode()
    {
        Object obj = mutex;
        JVM INSTR monitorenter ;
        return c.hashCode();
        Exception exception;
        exception;
        throw exception;
    }

    private static final long serialVersionUID = 0x6c3c27902eedf3cL;
}

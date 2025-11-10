// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TSynchronizedLongSet.java

package gnu.trove.impl.sync;

import gnu.trove.set.TLongSet;

// Referenced classes of package gnu.trove.impl.sync:
//            TSynchronizedLongCollection

public class TSynchronizedLongSet extends TSynchronizedLongCollection
    implements TLongSet
{

    public TSynchronizedLongSet(TLongSet s)
    {
        super(s);
    }

    public TSynchronizedLongSet(TLongSet s, Object mutex)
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

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IteratorMapper.java

package soot.jimple.spark.ondemand.genericutil;

import java.util.Iterator;

// Referenced classes of package soot.jimple.spark.ondemand.genericutil:
//            Mapper

public class IteratorMapper
    implements Iterator
{

    public IteratorMapper(Mapper mapper, Iterator delegate)
    {
        this.mapper = mapper;
        _flddelegate = delegate;
    }

    public boolean hasNext()
    {
        return _flddelegate.hasNext();
    }

    public Object next()
    {
        return mapper.map(_flddelegate.next());
    }

    public void remove()
    {
        _flddelegate.remove();
    }

    private final Mapper mapper;
    private final Iterator _flddelegate;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLongListDecorator.java

package gnu.trove.decorator;

import gnu.trove.list.TLongList;
import java.io.*;
import java.util.AbstractList;
import java.util.List;

public class TLongListDecorator extends AbstractList
    implements List, Externalizable, Cloneable
{

    public TLongListDecorator()
    {
    }

    public TLongListDecorator(TLongList list)
    {
        this.list = list;
    }

    public TLongList getList()
    {
        return list;
    }

    public int size()
    {
        return list.size();
    }

    public Long get(int index)
    {
        long value = list.get(index);
        if(value == list.getNoEntryValue())
            return null;
        else
            return Long.valueOf(value);
    }

    public Long set(int index, Long value)
    {
        long previous_value = list.set(index, value.longValue());
        if(previous_value == list.getNoEntryValue())
            return null;
        else
            return Long.valueOf(previous_value);
    }

    public void add(int index, Long value)
    {
        list.insert(index, value.longValue());
    }

    public Long remove(int index)
    {
        long previous_value = list.removeAt(index);
        if(previous_value == list.getNoEntryValue())
            return null;
        else
            return Long.valueOf(previous_value);
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        list = (TLongList)in.readObject();
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        out.writeObject(list);
    }

    public volatile Object remove(int x0)
    {
        return remove(x0);
    }

    public volatile void add(int x0, Object x1)
    {
        add(x0, (Long)x1);
    }

    public volatile Object set(int x0, Object x1)
    {
        return set(x0, (Long)x1);
    }

    public volatile Object get(int x0)
    {
        return get(x0);
    }

    static final long serialVersionUID = 1L;
    protected TLongList list;
}

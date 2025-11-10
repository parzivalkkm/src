// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShortListDecorator.java

package gnu.trove.decorator;

import gnu.trove.list.TShortList;
import java.io.*;
import java.util.AbstractList;
import java.util.List;

public class TShortListDecorator extends AbstractList
    implements List, Externalizable, Cloneable
{

    public TShortListDecorator()
    {
    }

    public TShortListDecorator(TShortList list)
    {
        this.list = list;
    }

    public TShortList getList()
    {
        return list;
    }

    public int size()
    {
        return list.size();
    }

    public Short get(int index)
    {
        short value = list.get(index);
        if(value == list.getNoEntryValue())
            return null;
        else
            return Short.valueOf(value);
    }

    public Short set(int index, Short value)
    {
        short previous_value = list.set(index, value.shortValue());
        if(previous_value == list.getNoEntryValue())
            return null;
        else
            return Short.valueOf(previous_value);
    }

    public void add(int index, Short value)
    {
        list.insert(index, value.shortValue());
    }

    public Short remove(int index)
    {
        short previous_value = list.removeAt(index);
        if(previous_value == list.getNoEntryValue())
            return null;
        else
            return Short.valueOf(previous_value);
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        list = (TShortList)in.readObject();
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
        add(x0, (Short)x1);
    }

    public volatile Object set(int x0, Object x1)
    {
        return set(x0, (Short)x1);
    }

    public volatile Object get(int x0)
    {
        return get(x0);
    }

    static final long serialVersionUID = 1L;
    protected TShortList list;
}

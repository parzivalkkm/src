// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TByteListDecorator.java

package gnu.trove.decorator;

import gnu.trove.list.TByteList;
import java.io.*;
import java.util.AbstractList;
import java.util.List;

public class TByteListDecorator extends AbstractList
    implements List, Externalizable, Cloneable
{

    public TByteListDecorator()
    {
    }

    public TByteListDecorator(TByteList list)
    {
        this.list = list;
    }

    public TByteList getList()
    {
        return list;
    }

    public int size()
    {
        return list.size();
    }

    public Byte get(int index)
    {
        byte value = list.get(index);
        if(value == list.getNoEntryValue())
            return null;
        else
            return Byte.valueOf(value);
    }

    public Byte set(int index, Byte value)
    {
        byte previous_value = list.set(index, value.byteValue());
        if(previous_value == list.getNoEntryValue())
            return null;
        else
            return Byte.valueOf(previous_value);
    }

    public void add(int index, Byte value)
    {
        list.insert(index, value.byteValue());
    }

    public Byte remove(int index)
    {
        byte previous_value = list.removeAt(index);
        if(previous_value == list.getNoEntryValue())
            return null;
        else
            return Byte.valueOf(previous_value);
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        list = (TByteList)in.readObject();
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
        add(x0, (Byte)x1);
    }

    public volatile Object set(int x0, Object x1)
    {
        return set(x0, (Byte)x1);
    }

    public volatile Object get(int x0)
    {
        return get(x0);
    }

    static final long serialVersionUID = 1L;
    protected TByteList list;
}

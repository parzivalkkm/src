// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TIntListDecorator.java

package gnu.trove.decorator;

import gnu.trove.list.TIntList;
import java.io.*;
import java.util.AbstractList;
import java.util.List;

public class TIntListDecorator extends AbstractList
    implements List, Externalizable, Cloneable
{

    public TIntListDecorator()
    {
    }

    public TIntListDecorator(TIntList list)
    {
        this.list = list;
    }

    public TIntList getList()
    {
        return list;
    }

    public int size()
    {
        return list.size();
    }

    public Integer get(int index)
    {
        int value = list.get(index);
        if(value == list.getNoEntryValue())
            return null;
        else
            return Integer.valueOf(value);
    }

    public Integer set(int index, Integer value)
    {
        int previous_value = list.set(index, value.intValue());
        if(previous_value == list.getNoEntryValue())
            return null;
        else
            return Integer.valueOf(previous_value);
    }

    public void add(int index, Integer value)
    {
        list.insert(index, value.intValue());
    }

    public Integer remove(int index)
    {
        int previous_value = list.removeAt(index);
        if(previous_value == list.getNoEntryValue())
            return null;
        else
            return Integer.valueOf(previous_value);
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        list = (TIntList)in.readObject();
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
        add(x0, (Integer)x1);
    }

    public volatile Object set(int x0, Object x1)
    {
        return set(x0, (Integer)x1);
    }

    public volatile Object get(int x0)
    {
        return get(x0);
    }

    static final long serialVersionUID = 1L;
    protected TIntList list;
}

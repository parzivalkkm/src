// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatListDecorator.java

package gnu.trove.decorator;

import gnu.trove.list.TFloatList;
import java.io.*;
import java.util.AbstractList;
import java.util.List;

public class TFloatListDecorator extends AbstractList
    implements List, Externalizable, Cloneable
{

    public TFloatListDecorator()
    {
    }

    public TFloatListDecorator(TFloatList list)
    {
        this.list = list;
    }

    public TFloatList getList()
    {
        return list;
    }

    public int size()
    {
        return list.size();
    }

    public Float get(int index)
    {
        float value = list.get(index);
        if(value == list.getNoEntryValue())
            return null;
        else
            return Float.valueOf(value);
    }

    public Float set(int index, Float value)
    {
        float previous_value = list.set(index, value.floatValue());
        if(previous_value == list.getNoEntryValue())
            return null;
        else
            return Float.valueOf(previous_value);
    }

    public void add(int index, Float value)
    {
        list.insert(index, value.floatValue());
    }

    public Float remove(int index)
    {
        float previous_value = list.removeAt(index);
        if(previous_value == list.getNoEntryValue())
            return null;
        else
            return Float.valueOf(previous_value);
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        list = (TFloatList)in.readObject();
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
        add(x0, (Float)x1);
    }

    public volatile Object set(int x0, Object x1)
    {
        return set(x0, (Float)x1);
    }

    public volatile Object get(int x0)
    {
        return get(x0);
    }

    static final long serialVersionUID = 1L;
    protected TFloatList list;
}

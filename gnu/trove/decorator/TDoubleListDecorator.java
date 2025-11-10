// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDoubleListDecorator.java

package gnu.trove.decorator;

import gnu.trove.list.TDoubleList;
import java.io.*;
import java.util.AbstractList;
import java.util.List;

public class TDoubleListDecorator extends AbstractList
    implements List, Externalizable, Cloneable
{

    public TDoubleListDecorator()
    {
    }

    public TDoubleListDecorator(TDoubleList list)
    {
        this.list = list;
    }

    public TDoubleList getList()
    {
        return list;
    }

    public int size()
    {
        return list.size();
    }

    public Double get(int index)
    {
        double value = list.get(index);
        if(value == list.getNoEntryValue())
            return null;
        else
            return Double.valueOf(value);
    }

    public Double set(int index, Double value)
    {
        double previous_value = list.set(index, value.doubleValue());
        if(previous_value == list.getNoEntryValue())
            return null;
        else
            return Double.valueOf(previous_value);
    }

    public void add(int index, Double value)
    {
        list.insert(index, value.doubleValue());
    }

    public Double remove(int index)
    {
        double previous_value = list.removeAt(index);
        if(previous_value == list.getNoEntryValue())
            return null;
        else
            return Double.valueOf(previous_value);
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        list = (TDoubleList)in.readObject();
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
        add(x0, (Double)x1);
    }

    public volatile Object set(int x0, Object x1)
    {
        return set(x0, (Double)x1);
    }

    public volatile Object get(int x0)
    {
        return get(x0);
    }

    static final long serialVersionUID = 1L;
    protected TDoubleList list;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCharListDecorator.java

package gnu.trove.decorator;

import gnu.trove.list.TCharList;
import java.io.*;
import java.util.AbstractList;
import java.util.List;

public class TCharListDecorator extends AbstractList
    implements List, Externalizable, Cloneable
{

    public TCharListDecorator()
    {
    }

    public TCharListDecorator(TCharList list)
    {
        this.list = list;
    }

    public TCharList getList()
    {
        return list;
    }

    public int size()
    {
        return list.size();
    }

    public Character get(int index)
    {
        char value = list.get(index);
        if(value == list.getNoEntryValue())
            return null;
        else
            return Character.valueOf(value);
    }

    public Character set(int index, Character value)
    {
        char previous_value = list.set(index, value.charValue());
        if(previous_value == list.getNoEntryValue())
            return null;
        else
            return Character.valueOf(previous_value);
    }

    public void add(int index, Character value)
    {
        list.insert(index, value.charValue());
    }

    public Character remove(int index)
    {
        char previous_value = list.removeAt(index);
        if(previous_value == list.getNoEntryValue())
            return null;
        else
            return Character.valueOf(previous_value);
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        list = (TCharList)in.readObject();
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
        add(x0, (Character)x1);
    }

    public volatile Object set(int x0, Object x1)
    {
        return set(x0, (Character)x1);
    }

    public volatile Object get(int x0)
    {
        return get(x0);
    }

    static final long serialVersionUID = 1L;
    protected TCharList list;
}

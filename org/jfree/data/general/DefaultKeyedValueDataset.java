// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultKeyedValueDataset.java

package org.jfree.data.general;

import java.io.Serializable;
import org.jfree.data.DefaultKeyedValue;
import org.jfree.data.KeyedValue;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.data.general:
//            AbstractDataset, DatasetChangeEvent, KeyedValueDataset

public class DefaultKeyedValueDataset extends AbstractDataset
    implements KeyedValueDataset, Serializable
{

    public DefaultKeyedValueDataset()
    {
        this(null);
    }

    public DefaultKeyedValueDataset(Comparable key, Number value)
    {
        this(((KeyedValue) (new DefaultKeyedValue(key, value))));
    }

    public DefaultKeyedValueDataset(KeyedValue data)
    {
        this.data = data;
    }

    public Comparable getKey()
    {
        Comparable result = null;
        if(data != null)
            result = data.getKey();
        return result;
    }

    public Number getValue()
    {
        Number result = null;
        if(data != null)
            result = data.getValue();
        return result;
    }

    public void updateValue(Number value)
    {
        if(data == null)
        {
            throw new RuntimeException("updateValue: can't update null.");
        } else
        {
            setValue(data.getKey(), value);
            return;
        }
    }

    public void setValue(Comparable key, Number value)
    {
        data = new DefaultKeyedValue(key, value);
        notifyListeners(new DatasetChangeEvent(this, this));
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof KeyedValueDataset))
            return false;
        KeyedValueDataset that = (KeyedValueDataset)obj;
        if(data == null)
            return that.getKey() == null && that.getValue() == null;
        if(!ObjectUtilities.equal(data.getKey(), that.getKey()))
            return false;
        return ObjectUtilities.equal(data.getValue(), that.getValue());
    }

    public int hashCode()
    {
        return data == null ? 0 : data.hashCode();
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        DefaultKeyedValueDataset clone = (DefaultKeyedValueDataset)super.clone();
        return clone;
    }

    private static final long serialVersionUID = 0x8ee7372bc5e4a122L;
    private KeyedValue data;
}

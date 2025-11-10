// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultKeyedValue.java

package org.jfree.data;

import java.io.Serializable;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.data:
//            KeyedValue

public class DefaultKeyedValue
    implements KeyedValue, Cloneable, PublicCloneable, Serializable
{

    public DefaultKeyedValue(Comparable key, Number value)
    {
        if(key == null)
        {
            throw new IllegalArgumentException("Null 'key' argument.");
        } else
        {
            this.key = key;
            this.value = value;
            return;
        }
    }

    public Comparable getKey()
    {
        return key;
    }

    public Number getValue()
    {
        return value;
    }

    public synchronized void setValue(Number value)
    {
        this.value = value;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof DefaultKeyedValue))
            return false;
        DefaultKeyedValue that = (DefaultKeyedValue)obj;
        if(!key.equals(that.key))
            return false;
        return value == null ? that.value == null : value.equals(that.value);
    }

    public int hashCode()
    {
        int result = key == null ? 0 : key.hashCode();
        result = 29 * result + (value == null ? 0 : value.hashCode());
        return result;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        DefaultKeyedValue clone = (DefaultKeyedValue)super.clone();
        return clone;
    }

    public String toString()
    {
        return "(" + key.toString() + ", " + value.toString() + ")";
    }

    private static final long serialVersionUID = 0x9975444cb0989530L;
    private Comparable key;
    private Number value;
}

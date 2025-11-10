// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardingMapEntry.java

package com.google.common.collect;

import com.google.common.base.Objects;
import java.util.Map;

// Referenced classes of package com.google.common.collect:
//            ForwardingObject

public abstract class ForwardingMapEntry extends ForwardingObject
    implements java.util.Map.Entry
{

    protected ForwardingMapEntry()
    {
    }

    protected abstract java.util.Map.Entry _mthdelegate();

    public Object getKey()
    {
        return _mthdelegate().getKey();
    }

    public Object getValue()
    {
        return _mthdelegate().getValue();
    }

    public Object setValue(Object value)
    {
        return _mthdelegate().setValue(value);
    }

    public boolean equals(Object object)
    {
        return _mthdelegate().equals(object);
    }

    public int hashCode()
    {
        return _mthdelegate().hashCode();
    }

    protected boolean standardEquals(Object object)
    {
        if(object instanceof java.util.Map.Entry)
        {
            java.util.Map.Entry that = (java.util.Map.Entry)object;
            return Objects.equal(getKey(), that.getKey()) && Objects.equal(getValue(), that.getValue());
        } else
        {
            return false;
        }
    }

    protected int standardHashCode()
    {
        Object k = getKey();
        Object v = getValue();
        return (k != null ? k.hashCode() : 0) ^ (v != null ? v.hashCode() : 0);
    }

    protected String standardToString()
    {
        return (new StringBuilder()).append(getKey()).append("=").append(getValue()).toString();
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }
}

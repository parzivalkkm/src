// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractMapEntry.java

package com.google.common.collect;

import com.google.common.base.Objects;
import java.util.Map;

abstract class AbstractMapEntry
    implements java.util.Map.Entry
{

    AbstractMapEntry()
    {
    }

    public abstract Object getKey();

    public abstract Object getValue();

    public Object setValue(Object value)
    {
        throw new UnsupportedOperationException();
    }

    public boolean equals(Object object)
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

    public int hashCode()
    {
        Object k = getKey();
        Object v = getValue();
        return (k != null ? k.hashCode() : 0) ^ (v != null ? v.hashCode() : 0);
    }

    public String toString()
    {
        return (new StringBuilder()).append(getKey()).append("=").append(getValue()).toString();
    }
}

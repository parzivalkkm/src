// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KeyedValueComparatorType.java

package org.jfree.data;


public final class KeyedValueComparatorType
{

    private KeyedValueComparatorType(String name)
    {
        this.name = name;
    }

    public String toString()
    {
        return name;
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(!(o instanceof KeyedValueComparatorType))
            return false;
        KeyedValueComparatorType type = (KeyedValueComparatorType)o;
        return name.equals(type.name);
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    public static final KeyedValueComparatorType BY_KEY = new KeyedValueComparatorType("KeyedValueComparatorType.BY_KEY");
    public static final KeyedValueComparatorType BY_VALUE = new KeyedValueComparatorType("KeyedValueComparatorType.BY_VALUE");
    private String name;

}

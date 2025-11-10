// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasicValue.java

package org.objectweb.asm.tree.analysis;

import org.objectweb.asm.Type;

// Referenced classes of package org.objectweb.asm.tree.analysis:
//            Value

public class BasicValue
    implements Value
{

    public BasicValue(Type type)
    {
        this.type = type;
    }

    public Type getType()
    {
        return type;
    }

    public int getSize()
    {
        return type != Type.LONG_TYPE && type != Type.DOUBLE_TYPE ? 1 : 2;
    }

    public boolean isReference()
    {
        return type != null && (type.getSort() == 10 || type.getSort() == 9);
    }

    public boolean equals(Object value)
    {
        if(value == this)
            return true;
        if(value instanceof BasicValue)
        {
            if(type == null)
                return ((BasicValue)value).type == null;
            else
                return type.equals(((BasicValue)value).type);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return type != null ? type.hashCode() : 0;
    }

    public String toString()
    {
        if(this == UNINITIALIZED_VALUE)
            return ".";
        if(this == RETURNADDRESS_VALUE)
            return "A";
        if(this == REFERENCE_VALUE)
            return "R";
        else
            return type.getDescriptor();
    }

    public static final BasicValue UNINITIALIZED_VALUE = new BasicValue(null);
    public static final BasicValue INT_VALUE;
    public static final BasicValue FLOAT_VALUE;
    public static final BasicValue LONG_VALUE;
    public static final BasicValue DOUBLE_VALUE;
    public static final BasicValue REFERENCE_VALUE = new BasicValue(Type.getObjectType("java/lang/Object"));
    public static final BasicValue RETURNADDRESS_VALUE;
    private final Type type;

    static 
    {
        INT_VALUE = new BasicValue(Type.INT_TYPE);
        FLOAT_VALUE = new BasicValue(Type.FLOAT_TYPE);
        LONG_VALUE = new BasicValue(Type.LONG_TYPE);
        DOUBLE_VALUE = new BasicValue(Type.DOUBLE_TYPE);
        RETURNADDRESS_VALUE = new BasicValue(Type.VOID_TYPE);
    }
}

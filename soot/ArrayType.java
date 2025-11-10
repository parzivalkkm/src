// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayType.java

package soot;

import soot.util.Switch;

// Referenced classes of package soot:
//            RefLikeType, PrimType, RefType, NullType, 
//            TypeSwitch, Type, UnitPrinter

public class ArrayType extends RefLikeType
{

    private ArrayType(Type baseType, int numDimensions)
    {
        if(!(baseType instanceof PrimType) && !(baseType instanceof RefType) && !(baseType instanceof NullType))
            throw new RuntimeException((new StringBuilder()).append("oops, base type must be PrimType or RefType but not '").append(baseType).append("'").toString());
        if(numDimensions < 1)
        {
            throw new RuntimeException((new StringBuilder()).append("attempt to create array with ").append(numDimensions).append(" dimensions").toString());
        } else
        {
            this.baseType = baseType;
            this.numDimensions = numDimensions;
            return;
        }
    }

    public static ArrayType v(Type baseType, int numDimensions)
    {
        if(numDimensions < 0)
            throw new RuntimeException((new StringBuilder()).append("Invalid number of array dimensions: ").append(numDimensions).toString());
        int orgDimensions = numDimensions;
        Type elementType = baseType;
        for(; numDimensions > 0; numDimensions--)
        {
            ArrayType ret = elementType.getArrayType();
            if(ret == null)
            {
                ret = new ArrayType(baseType, (orgDimensions - numDimensions) + 1);
                elementType.setArrayType(ret);
            }
            elementType = ret;
        }

        return (ArrayType)elementType;
    }

    public boolean equals(Object t)
    {
        return t == this;
    }

    public void toString(UnitPrinter up)
    {
        up.type(baseType);
        for(int i = 0; i < numDimensions; i++)
            up.literal("[]");

    }

    public String toString()
    {
        StringBuilder buffer = new StringBuilder();
        buffer.append(baseType.toString());
        for(int i = 0; i < numDimensions; i++)
            buffer.append("[]");

        return buffer.toString();
    }

    public String toQuotedString()
    {
        StringBuilder buffer = new StringBuilder();
        buffer.append(baseType.toQuotedString());
        for(int i = 0; i < numDimensions; i++)
            buffer.append("[]");

        return buffer.toString();
    }

    public int hashCode()
    {
        return baseType.hashCode() + 0x432e0341 * numDimensions;
    }

    public void apply(Switch sw)
    {
        ((TypeSwitch)sw).caseArrayType(this);
    }

    public Type getArrayElementType()
    {
        return getElementType();
    }

    public Type getElementType()
    {
        if(numDimensions > 1)
            return v(baseType, numDimensions - 1);
        else
            return baseType;
    }

    public ArrayType makeArrayType()
    {
        return v(baseType, numDimensions + 1);
    }

    public boolean isAllowedInFinalCode()
    {
        return true;
    }

    public final Type baseType;
    public final int numDimensions;
}

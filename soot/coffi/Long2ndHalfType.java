// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Long2ndHalfType.java

package soot.coffi;

import soot.*;

public class Long2ndHalfType extends Type
{

    public Long2ndHalfType(soot.Singletons.Global g)
    {
    }

    public static Long2ndHalfType v()
    {
        return G.v().soot_coffi_Long2ndHalfType();
    }

    public boolean equals(Type otherType)
    {
        return otherType instanceof Long2ndHalfType;
    }

    public String toString()
    {
        return "long2ndhalf";
    }
}

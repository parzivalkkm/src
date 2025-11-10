// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Double2ndHalfType.java

package soot.coffi;

import soot.*;

public class Double2ndHalfType extends Type
{

    public Double2ndHalfType(soot.Singletons.Global g)
    {
    }

    public static Double2ndHalfType v()
    {
        return G.v().soot_coffi_Double2ndHalfType();
    }

    public boolean equals(Type otherType)
    {
        return otherType instanceof Double2ndHalfType;
    }

    public String toString()
    {
        return "double2ndhalf";
    }
}

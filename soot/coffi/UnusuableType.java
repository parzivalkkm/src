// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnusuableType.java

package soot.coffi;

import soot.*;

public class UnusuableType extends Type
{

    public UnusuableType(soot.Singletons.Global g)
    {
    }

    public static UnusuableType v()
    {
        return G.v().soot_coffi_UnusuableType();
    }

    public boolean equals(Type otherType)
    {
        return otherType instanceof UnusuableType;
    }

    public String toString()
    {
        return "unusuable";
    }
}

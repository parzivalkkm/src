// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WordType.java

package soot.baf;

import soot.*;
import soot.util.Switch;

public class WordType extends Type
{

    public WordType(soot.Singletons.Global g)
    {
    }

    public static WordType v()
    {
        return G.v().soot_baf_WordType();
    }

    public boolean equals(Object t)
    {
        return this == t;
    }

    public int hashCode()
    {
        return 0xb747239f;
    }

    public String toString()
    {
        return "word";
    }

    public void apply(Switch sw)
    {
        throw new RuntimeException("invalid switch case");
    }
}

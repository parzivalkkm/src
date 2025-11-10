// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Unit.java

package fj;


public final class Unit
{

    private Unit()
    {
    }

    public static Unit unit()
    {
        return u;
    }

    private static final Unit u = new Unit();

}

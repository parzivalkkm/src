// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XML.scala

package scala.xml;

import scala.Enumeration;

public final class MinimizeMode$ extends Enumeration
{

    public scala.Enumeration.Value Default()
    {
        return Default;
    }

    public scala.Enumeration.Value Always()
    {
        return Always;
    }

    public scala.Enumeration.Value Never()
    {
        return Never;
    }

    private MinimizeMode$()
    {
    }

    public static final MinimizeMode$ MODULE$ = this;
    private final scala.Enumeration.Value Default = Value();
    private final scala.Enumeration.Value Always = Value();
    private final scala.Enumeration.Value Never = Value();

    static 
    {
        new MinimizeMode$();
    }
}

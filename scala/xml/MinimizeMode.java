// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XML.scala

package scala.xml;

import scala.Enumeration;

// Referenced classes of package scala.xml:
//            MinimizeMode$

public final class MinimizeMode
{

    public static scala.Enumeration.Value Never()
    {
        return MinimizeMode$.MODULE$.Never();
    }

    public static scala.Enumeration.Value Always()
    {
        return MinimizeMode$.MODULE$.Always();
    }

    public static scala.Enumeration.Value Default()
    {
        return MinimizeMode$.MODULE$.Default();
    }

    public static scala.Enumeration.ValueSet. ValueSet()
    {
        return MinimizeMode$.MODULE$.ValueSet();
    }

    public static scala.Enumeration.ValueOrdering. ValueOrdering()
    {
        return MinimizeMode$.MODULE$.ValueOrdering();
    }

    public static scala.Enumeration.Value withName(String s)
    {
        return MinimizeMode$.MODULE$.withName(s);
    }

    public static scala.Enumeration.Value apply(int i)
    {
        return MinimizeMode$.MODULE$.apply(i);
    }

    public static int maxId()
    {
        return MinimizeMode$.MODULE$.maxId();
    }

    public static void nextId_$eq(int i)
    {
        MinimizeMode$.MODULE$.nextId_$eq(i);
    }

    public static int nextId()
    {
        return MinimizeMode$.MODULE$.nextId();
    }

    public static scala.Enumeration.ValueSet values()
    {
        return MinimizeMode$.MODULE$.values();
    }

    public static String toString()
    {
        return MinimizeMode$.MODULE$.toString();
    }

    public static Object readResolve()
    {
        return MinimizeMode$.MODULE$.readResolve();
    }
}

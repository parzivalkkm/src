// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Unit.scala

package scala;

import scala.runtime.BoxedUnit;

// Referenced classes of package scala:
//            Unit$

public abstract class Unit
{

    public static String toString()
    {
        return Unit$.MODULE$.toString();
    }

    public static void unbox(Object obj)
    {
        Unit$.MODULE$.unbox(obj);
    }

    public static BoxedUnit box(BoxedUnit boxedunit)
    {
        return Unit$.MODULE$.box(boxedunit);
    }

    public Unit()
    {
    }
}

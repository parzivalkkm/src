// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Unit.scala

package scala;

import scala.runtime.BoxedUnit;

// Referenced classes of package scala:
//            AnyValCompanion

public final class Unit$
    implements AnyValCompanion
{

    public BoxedUnit box(BoxedUnit x)
    {
        return BoxedUnit.UNIT;
    }

    public void unbox(Object obj)
    {
    }

    public String toString()
    {
        return "object scala.Unit";
    }

    private Unit$()
    {
    }

    public static final Unit$ MODULE$ = this;

    static 
    {
        new Unit$();
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropImpl.scala

package scala.sys;

import scala.Function1;

// Referenced classes of package scala.sys:
//            PropImpl, Prop

public abstract class CreatorImpl
    implements Prop.Creator
{

    public Prop apply(String key)
    {
        return new PropImpl(key, f);
    }

    public CreatorImpl(Function1 f)
    {
        this.f = f;
        super();
    }

    private final Function1 f;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFunction21.scala

package scala.runtime;

import scala.Function1;
import scala.Function21;

public abstract class AbstractFunction21
    implements Function21
{

    public Function1 curried()
    {
        return scala.Function21.class.curried(this);
    }

    public Function1 tupled()
    {
        return scala.Function21.class.tupled(this);
    }

    public String toString()
    {
        return scala.Function21.class.toString(this);
    }

    public AbstractFunction21()
    {
        scala.Function21.class.$init$(this);
    }
}

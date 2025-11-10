// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFunction10.scala

package scala.runtime;

import scala.Function1;
import scala.Function10;

public abstract class AbstractFunction10
    implements Function10
{

    public Function1 curried()
    {
        return scala.Function10.class.curried(this);
    }

    public Function1 tupled()
    {
        return scala.Function10.class.tupled(this);
    }

    public String toString()
    {
        return scala.Function10.class.toString(this);
    }

    public AbstractFunction10()
    {
        scala.Function10.class.$init$(this);
    }
}

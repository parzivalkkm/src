// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFunction11.scala

package scala.runtime;

import scala.Function1;
import scala.Function11;

public abstract class AbstractFunction11
    implements Function11
{

    public Function1 curried()
    {
        return scala.Function11.class.curried(this);
    }

    public Function1 tupled()
    {
        return scala.Function11.class.tupled(this);
    }

    public String toString()
    {
        return scala.Function11.class.toString(this);
    }

    public AbstractFunction11()
    {
        scala.Function11.class.$init$(this);
    }
}

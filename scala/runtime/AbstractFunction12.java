// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFunction12.scala

package scala.runtime;

import scala.Function1;
import scala.Function12;

public abstract class AbstractFunction12
    implements Function12
{

    public Function1 curried()
    {
        return scala.Function12.class.curried(this);
    }

    public Function1 tupled()
    {
        return scala.Function12.class.tupled(this);
    }

    public String toString()
    {
        return scala.Function12.class.toString(this);
    }

    public AbstractFunction12()
    {
        scala.Function12.class.$init$(this);
    }
}

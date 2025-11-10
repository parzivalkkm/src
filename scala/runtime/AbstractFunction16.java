// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFunction16.scala

package scala.runtime;

import scala.Function1;
import scala.Function16;

public abstract class AbstractFunction16
    implements Function16
{

    public Function1 curried()
    {
        return scala.Function16.class.curried(this);
    }

    public Function1 tupled()
    {
        return scala.Function16.class.tupled(this);
    }

    public String toString()
    {
        return scala.Function16.class.toString(this);
    }

    public AbstractFunction16()
    {
        scala.Function16.class.$init$(this);
    }
}

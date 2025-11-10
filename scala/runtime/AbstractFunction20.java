// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFunction20.scala

package scala.runtime;

import scala.Function1;
import scala.Function20;

public abstract class AbstractFunction20
    implements Function20
{

    public Function1 curried()
    {
        return scala.Function20.class.curried(this);
    }

    public Function1 tupled()
    {
        return scala.Function20.class.tupled(this);
    }

    public String toString()
    {
        return scala.Function20.class.toString(this);
    }

    public AbstractFunction20()
    {
        scala.Function20.class.$init$(this);
    }
}

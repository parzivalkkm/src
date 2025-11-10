// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFunction7.scala

package scala.runtime;

import scala.Function1;
import scala.Function7;

public abstract class AbstractFunction7
    implements Function7
{

    public Function1 curried()
    {
        return scala.Function7.class.curried(this);
    }

    public Function1 tupled()
    {
        return scala.Function7.class.tupled(this);
    }

    public String toString()
    {
        return scala.Function7.class.toString(this);
    }

    public AbstractFunction7()
    {
        scala.Function7.class.$init$(this);
    }
}

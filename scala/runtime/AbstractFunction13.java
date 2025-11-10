// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFunction13.scala

package scala.runtime;

import scala.Function1;
import scala.Function13;

public abstract class AbstractFunction13
    implements Function13
{

    public Function1 curried()
    {
        return scala.Function13.class.curried(this);
    }

    public Function1 tupled()
    {
        return scala.Function13.class.tupled(this);
    }

    public String toString()
    {
        return scala.Function13.class.toString(this);
    }

    public AbstractFunction13()
    {
        scala.Function13.class.$init$(this);
    }
}

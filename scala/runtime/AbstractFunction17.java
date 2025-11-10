// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFunction17.scala

package scala.runtime;

import scala.Function1;
import scala.Function17;

public abstract class AbstractFunction17
    implements Function17
{

    public Function1 curried()
    {
        return scala.Function17.class.curried(this);
    }

    public Function1 tupled()
    {
        return scala.Function17.class.tupled(this);
    }

    public String toString()
    {
        return scala.Function17.class.toString(this);
    }

    public AbstractFunction17()
    {
        scala.Function17.class.$init$(this);
    }
}

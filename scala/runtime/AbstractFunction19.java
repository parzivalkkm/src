// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFunction19.scala

package scala.runtime;

import scala.Function1;
import scala.Function19;

public abstract class AbstractFunction19
    implements Function19
{

    public Function1 curried()
    {
        return scala.Function19.class.curried(this);
    }

    public Function1 tupled()
    {
        return scala.Function19.class.tupled(this);
    }

    public String toString()
    {
        return scala.Function19.class.toString(this);
    }

    public AbstractFunction19()
    {
        scala.Function19.class.$init$(this);
    }
}

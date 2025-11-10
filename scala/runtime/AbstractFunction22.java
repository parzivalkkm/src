// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFunction22.scala

package scala.runtime;

import scala.Function1;
import scala.Function22;

public abstract class AbstractFunction22
    implements Function22
{

    public Function1 curried()
    {
        return scala.Function22.class.curried(this);
    }

    public Function1 tupled()
    {
        return scala.Function22.class.tupled(this);
    }

    public String toString()
    {
        return scala.Function22.class.toString(this);
    }

    public AbstractFunction22()
    {
        scala.Function22.class.$init$(this);
    }
}

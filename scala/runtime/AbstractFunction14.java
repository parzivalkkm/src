// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFunction14.scala

package scala.runtime;

import scala.Function1;
import scala.Function14;

public abstract class AbstractFunction14
    implements Function14
{

    public Function1 curried()
    {
        return scala.Function14.class.curried(this);
    }

    public Function1 tupled()
    {
        return scala.Function14.class.tupled(this);
    }

    public String toString()
    {
        return scala.Function14.class.toString(this);
    }

    public AbstractFunction14()
    {
        scala.Function14.class.$init$(this);
    }
}

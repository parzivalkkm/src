// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFunction3.scala

package scala.runtime;

import scala.Function1;
import scala.Function3;

public abstract class AbstractFunction3
    implements Function3
{

    public Function1 curried()
    {
        return scala.Function3.class.curried(this);
    }

    public Function1 tupled()
    {
        return scala.Function3.class.tupled(this);
    }

    public String toString()
    {
        return scala.Function3.class.toString(this);
    }

    public AbstractFunction3()
    {
        scala.Function3.class.$init$(this);
    }
}

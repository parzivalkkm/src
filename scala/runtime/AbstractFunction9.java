// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFunction9.scala

package scala.runtime;

import scala.Function1;
import scala.Function9;

public abstract class AbstractFunction9
    implements Function9
{

    public Function1 curried()
    {
        return scala.Function9.class.curried(this);
    }

    public Function1 tupled()
    {
        return scala.Function9.class.tupled(this);
    }

    public String toString()
    {
        return scala.Function9.class.toString(this);
    }

    public AbstractFunction9()
    {
        scala.Function9.class.$init$(this);
    }
}

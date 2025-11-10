// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFunction5.scala

package scala.runtime;

import scala.Function1;
import scala.Function5;

public abstract class AbstractFunction5
    implements Function5
{

    public Function1 curried()
    {
        return scala.Function5.class.curried(this);
    }

    public Function1 tupled()
    {
        return scala.Function5.class.tupled(this);
    }

    public String toString()
    {
        return scala.Function5.class.toString(this);
    }

    public AbstractFunction5()
    {
        scala.Function5.class.$init$(this);
    }
}

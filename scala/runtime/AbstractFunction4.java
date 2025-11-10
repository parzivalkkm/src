// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFunction4.scala

package scala.runtime;

import scala.Function1;
import scala.Function4;

public abstract class AbstractFunction4
    implements Function4
{

    public Function1 curried()
    {
        return scala.Function4.class.curried(this);
    }

    public Function1 tupled()
    {
        return scala.Function4.class.tupled(this);
    }

    public String toString()
    {
        return scala.Function4.class.toString(this);
    }

    public AbstractFunction4()
    {
        scala.Function4.class.$init$(this);
    }
}

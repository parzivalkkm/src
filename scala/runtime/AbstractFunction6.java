// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFunction6.scala

package scala.runtime;

import scala.Function1;
import scala.Function6;

public abstract class AbstractFunction6
    implements Function6
{

    public Function1 curried()
    {
        return scala.Function6.class.curried(this);
    }

    public Function1 tupled()
    {
        return scala.Function6.class.tupled(this);
    }

    public String toString()
    {
        return scala.Function6.class.toString(this);
    }

    public AbstractFunction6()
    {
        scala.Function6.class.$init$(this);
    }
}

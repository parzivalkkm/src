// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFunction15.scala

package scala.runtime;

import scala.Function1;
import scala.Function15;

public abstract class AbstractFunction15
    implements Function15
{

    public Function1 curried()
    {
        return scala.Function15.class.curried(this);
    }

    public Function1 tupled()
    {
        return scala.Function15.class.tupled(this);
    }

    public String toString()
    {
        return scala.Function15.class.toString(this);
    }

    public AbstractFunction15()
    {
        scala.Function15.class.$init$(this);
    }
}

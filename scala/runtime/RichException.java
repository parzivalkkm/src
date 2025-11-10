// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RichException.scala

package scala.runtime;

import scala.Predef$;
import scala.collection.mutable.ArrayOps;
import scala.compat.Platform$;

public final class RichException
{

    public String getStackTraceString()
    {
        return Predef$.MODULE$.refArrayOps((Object[])exc.getStackTrace()).mkString("", Platform$.MODULE$.EOL(), Platform$.MODULE$.EOL());
    }

    public RichException(Throwable exc)
    {
        this.exc = exc;
        super();
    }

    private final Throwable exc;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringBuilder.scala

package scala.collection.mutable;

import scala.Serializable;

// Referenced classes of package scala.collection.mutable:
//            StringBuilder

public final class StringBuilder$
    implements Serializable
{

    public StringBuilder newBuilder()
    {
        return new StringBuilder();
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private StringBuilder$()
    {
    }

    public static final StringBuilder$ MODULE$ = this;

    static 
    {
        new StringBuilder$();
    }
}

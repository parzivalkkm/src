// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Unparsed.scala

package scala.xml;

import scala.Serializable;
import scala.Some;

// Referenced classes of package scala.xml:
//            Unparsed, Atom

public final class Unparsed$
    implements Serializable
{

    public Unparsed apply(String data)
    {
        return new Unparsed(data);
    }

    public Some unapply(Unparsed x)
    {
        return new Some(x.data());
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Unparsed$()
    {
    }

    public static final Unparsed$ MODULE$ = this;

    static 
    {
        new Unparsed$();
    }
}

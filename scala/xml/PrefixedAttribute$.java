// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrefixedAttribute.scala

package scala.xml;

import scala.*;

// Referenced classes of package scala.xml:
//            PrefixedAttribute

public final class PrefixedAttribute$
    implements Serializable
{

    public Some unapply(PrefixedAttribute x)
    {
        return new Some(new Tuple4(x.pre(), x.key(), x.value(), x.next()));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private PrefixedAttribute$()
    {
    }

    public static final PrefixedAttribute$ MODULE$ = this;

    static 
    {
        new PrefixedAttribute$();
    }
}

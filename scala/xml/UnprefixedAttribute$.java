// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnprefixedAttribute.scala

package scala.xml;

import scala.*;

// Referenced classes of package scala.xml:
//            UnprefixedAttribute

public final class UnprefixedAttribute$
    implements Serializable
{

    public Some unapply(UnprefixedAttribute x)
    {
        return new Some(new Tuple3(x.key(), x.value(), x.next()));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private UnprefixedAttribute$()
    {
    }

    public static final UnprefixedAttribute$ MODULE$ = this;

    static 
    {
        new UnprefixedAttribute$();
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLEvent.scala

package scala.xml.pull;

import scala.*;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.xml.pull:
//            EvText

public final class EvText$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "EvText";
    }

    public EvText apply(String text)
    {
        return new EvText(text);
    }

    public Option unapply(EvText x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.text()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1)
    {
        return apply((String)v1);
    }

    private EvText$()
    {
    }

    public static final EvText$ MODULE$ = this;

    static 
    {
        new EvText$();
    }
}

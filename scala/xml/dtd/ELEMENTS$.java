// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContentModel.scala

package scala.xml.dtd;

import scala.*;
import scala.runtime.AbstractFunction1;
import scala.util.regexp.Base;

// Referenced classes of package scala.xml.dtd:
//            ELEMENTS

public final class ELEMENTS$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "ELEMENTS";
    }

    public ELEMENTS apply(scala.util.regexp.Base.RegExp r)
    {
        return new ELEMENTS(r);
    }

    public Option unapply(ELEMENTS x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.r()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1)
    {
        return apply((scala.util.regexp.Base.RegExp)v1);
    }

    private ELEMENTS$()
    {
    }

    public static final ELEMENTS$ MODULE$ = this;

    static 
    {
        new ELEMENTS$();
    }
}

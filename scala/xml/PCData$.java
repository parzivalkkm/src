// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PCData.scala

package scala.xml;

import scala.*;

// Referenced classes of package scala.xml:
//            PCData, Atom

public final class PCData$
    implements Serializable
{

    public PCData apply(String data)
    {
        return new PCData(data);
    }

    public Option unapply(Object other)
    {
        Object obj;
        if(other instanceof PCData)
        {
            PCData pcdata = (PCData)other;
            obj = new Some(pcdata.data());
        } else
        {
            obj = None$.MODULE$;
        }
        return ((Option) (obj));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private PCData$()
    {
    }

    public static final PCData$ MODULE$ = this;

    static 
    {
        new PCData$();
    }
}

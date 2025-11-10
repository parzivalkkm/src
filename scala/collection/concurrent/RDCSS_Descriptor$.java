// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrieMap.scala

package scala.collection.concurrent;

import scala.*;

// Referenced classes of package scala.collection.concurrent:
//            RDCSS_Descriptor, INode, MainNode

public final class RDCSS_Descriptor$
    implements Serializable
{

    public final String toString()
    {
        return "RDCSS_Descriptor";
    }

    public RDCSS_Descriptor apply(INode old, MainNode expectedmain, INode nv)
    {
        return new RDCSS_Descriptor(old, expectedmain, nv);
    }

    public Option unapply(RDCSS_Descriptor x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple3(x$0.old(), x$0.expectedmain(), x$0.nv())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private RDCSS_Descriptor$()
    {
    }

    public static final RDCSS_Descriptor$ MODULE$ = this;

    static 
    {
        new RDCSS_Descriptor$();
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Group.scala

package scala.xml;

import scala.*;
import scala.collection.Seq;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.xml:
//            Group

public final class Group$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "Group";
    }

    public Group apply(Seq nodes)
    {
        return new Group(nodes);
    }

    public Option unapply(Group x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.nodes()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1)
    {
        return apply((Seq)v1);
    }

    private Group$()
    {
    }

    public static final Group$ MODULE$ = this;

    static 
    {
        new Group$();
    }
}

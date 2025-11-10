// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RichBoolean.scala

package scala.runtime;

import scala.math.Ordering;

// Referenced classes of package scala.runtime:
//            OrderedProxy, RichBoolean$, BoxesRunTime

public final class RichBoolean
    implements OrderedProxy
{

    public static boolean equals$extension(boolean flag, Object obj)
    {
        return RichBoolean$.MODULE$.equals$extension(flag, obj);
    }

    public static int hashCode$extension(boolean flag)
    {
        return RichBoolean$.MODULE$.hashCode$extension(flag);
    }

    public static scala.math.Ordering.Boolean. ord$extension(boolean flag)
    {
        return RichBoolean$.MODULE$.ord$extension(flag);
    }

    public int compare(Object y)
    {
        return OrderedProxy.class.compare(this, y);
    }

    public String toString()
    {
        return scala.Proxy.class.toString(this);
    }

    public boolean $less(Object that)
    {
        return scala.math.Ordered.class.$less(this, that);
    }

    public boolean $greater(Object that)
    {
        return scala.math.Ordered.class.$greater(this, that);
    }

    public boolean $less$eq(Object that)
    {
        return scala.math.Ordered.class.$less$eq(this, that);
    }

    public boolean $greater$eq(Object that)
    {
        return scala.math.Ordered.class.$greater$eq(this, that);
    }

    public int compareTo(Object that)
    {
        return scala.math.Ordered.class.compareTo(this, that);
    }

    public boolean self()
    {
        return self;
    }

    public scala.math.Ordering.Boolean. ord()
    {
        return RichBoolean$.MODULE$.ord$extension(self());
    }

    public int hashCode()
    {
        return RichBoolean$.MODULE$.hashCode$extension(self());
    }

    public boolean equals(Object x$1)
    {
        return RichBoolean$.MODULE$.equals$extension(self(), x$1);
    }

    public volatile Ordering ord()
    {
        return RichBoolean$.MODULE$.ord$extension(self());
    }

    public volatile Object self()
    {
        return BoxesRunTime.boxToBoolean(self());
    }

    public RichBoolean(boolean self)
    {
        this.self = self;
        super();
        scala.math.Ordered.class.$init$(this);
        scala.Proxy.class.$init$(this);
    }

    private final boolean self;
}

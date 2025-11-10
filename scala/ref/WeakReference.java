// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WeakReference.scala

package scala.ref;

import java.lang.ref.Reference;
import scala.Option;

// Referenced classes of package scala.ref:
//            ReferenceWrapper, WeakReference$, WeakReferenceWithWrapper, ReferenceQueue

public class WeakReference
    implements ReferenceWrapper
{

    public static Option unapply(WeakReference weakreference)
    {
        return WeakReference$.MODULE$.unapply(weakreference);
    }

    public Option get()
    {
        return ReferenceWrapper.class.get(this);
    }

    public Object apply()
    {
        return ReferenceWrapper.class.apply(this);
    }

    public void clear()
    {
        ReferenceWrapper.class.clear(this);
    }

    public boolean enqueue()
    {
        return ReferenceWrapper.class.enqueue(this);
    }

    public boolean isEnqueued()
    {
        return ReferenceWrapper.class.isEnqueued(this);
    }

    public Reference self()
    {
        return ReferenceWrapper.class.self(this);
    }

    public int hashCode()
    {
        return scala.Proxy.class.hashCode(this);
    }

    public boolean equals(Object that)
    {
        return scala.Proxy.class.equals(this, that);
    }

    public String toString()
    {
        return scala.Proxy.class.toString(this);
    }

    public boolean apply$mcZ$sp()
    {
        return scala.Function0.class.apply$mcZ$sp(this);
    }

    public byte apply$mcB$sp()
    {
        return scala.Function0.class.apply$mcB$sp(this);
    }

    public char apply$mcC$sp()
    {
        return scala.Function0.class.apply$mcC$sp(this);
    }

    public double apply$mcD$sp()
    {
        return scala.Function0.class.apply$mcD$sp(this);
    }

    public float apply$mcF$sp()
    {
        return scala.Function0.class.apply$mcF$sp(this);
    }

    public int apply$mcI$sp()
    {
        return scala.Function0.class.apply$mcI$sp(this);
    }

    public long apply$mcJ$sp()
    {
        return scala.Function0.class.apply$mcJ$sp(this);
    }

    public short apply$mcS$sp()
    {
        return scala.Function0.class.apply$mcS$sp(this);
    }

    public void apply$mcV$sp()
    {
        scala.Function0.class.apply$mcV$sp(this);
    }

    public java.lang.ref.WeakReference underlying()
    {
        return underlying;
    }

    public volatile Object self()
    {
        return self();
    }

    public volatile Reference underlying()
    {
        return underlying();
    }

    public WeakReference(Object value, ReferenceQueue queue)
    {
        scala.Function0.class.$init$(this);
        Reference.class.$init$(this);
        scala.Proxy.class.$init$(this);
        ReferenceWrapper.class.$init$(this);
        underlying = new WeakReferenceWithWrapper(value, queue, this);
    }

    public WeakReference(Object value)
    {
        this(value, null);
    }

    private final java.lang.ref.WeakReference underlying;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WeakReference.scala

package scala.ref;

import java.lang.ref.Reference;
import scala.*;

// Referenced classes of package scala.ref:
//            WeakReference

public final class WeakReference$
{

    public WeakReference apply(Object value)
    {
        return new WeakReference(value);
    }

    public Option unapply(WeakReference wr)
    {
        Object x = wr.underlying().get();
        return ((Option) (x != null ? new Some(x) : None$.MODULE$));
    }

    private WeakReference$()
    {
    }

    public static final WeakReference$ MODULE$ = this;

    static 
    {
        new WeakReference$();
    }
}

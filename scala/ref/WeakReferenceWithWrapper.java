// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WeakReference.scala

package scala.ref;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

// Referenced classes of package scala.ref:
//            ReferenceWithWrapper, ReferenceQueue, WeakReference, ReferenceWrapper

public class WeakReferenceWithWrapper extends WeakReference
    implements ReferenceWithWrapper
{

    public scala.ref.WeakReference wrapper()
    {
        return wrapper;
    }

    public volatile ReferenceWrapper wrapper()
    {
        return wrapper();
    }

    public WeakReferenceWithWrapper(Object value, scala.ref.ReferenceQueue queue, scala.ref.WeakReference wrapper)
    {
        this.wrapper = wrapper;
        super(value, queue != null ? queue.underlying() : null);
    }

    private final scala.ref.WeakReference wrapper;
}

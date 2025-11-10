// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SoftReference.scala

package scala.ref;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;

// Referenced classes of package scala.ref:
//            ReferenceWithWrapper, ReferenceQueue, SoftReference, ReferenceWrapper

public class SoftReferenceWithWrapper extends SoftReference
    implements ReferenceWithWrapper
{

    public scala.ref.SoftReference wrapper()
    {
        return wrapper;
    }

    public volatile ReferenceWrapper wrapper()
    {
        return wrapper();
    }

    public SoftReferenceWithWrapper(Object value, scala.ref.ReferenceQueue queue, scala.ref.SoftReference wrapper)
    {
        this.wrapper = wrapper;
        super(value, queue != null ? queue.underlying() : null);
    }

    private final scala.ref.SoftReference wrapper;
}

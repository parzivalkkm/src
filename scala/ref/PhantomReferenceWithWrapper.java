// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PhantomReference.scala

package scala.ref;

import java.lang.ref.PhantomReference;

// Referenced classes of package scala.ref:
//            ReferenceWithWrapper, ReferenceQueue, PhantomReference, ReferenceWrapper

public class PhantomReferenceWithWrapper extends PhantomReference
    implements ReferenceWithWrapper
{

    public scala.ref.PhantomReference wrapper()
    {
        return wrapper;
    }

    public volatile ReferenceWrapper wrapper()
    {
        return wrapper();
    }

    public PhantomReferenceWithWrapper(Object value, ReferenceQueue queue, scala.ref.PhantomReference wrapper)
    {
        this.wrapper = wrapper;
        super(value, queue.underlying());
    }

    private final scala.ref.PhantomReference wrapper;
}

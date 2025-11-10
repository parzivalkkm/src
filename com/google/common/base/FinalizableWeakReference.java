// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FinalizableWeakReference.java

package com.google.common.base;

import java.lang.ref.WeakReference;

// Referenced classes of package com.google.common.base:
//            FinalizableReference, FinalizableReferenceQueue

public abstract class FinalizableWeakReference extends WeakReference
    implements FinalizableReference
{

    protected FinalizableWeakReference(Object referent, FinalizableReferenceQueue queue)
    {
        super(referent, queue.queue);
        queue.cleanUp();
    }
}

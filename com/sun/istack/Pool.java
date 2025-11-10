// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Pool.java

package com.sun.istack;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentLinkedQueue;

public interface Pool
{
    public static abstract class Impl
        implements Pool
    {

        public final Object take()
        {
            Object t = getQueue().poll();
            if(t == null)
                return create();
            else
                return t;
        }

        public final void recycle(Object t)
        {
            getQueue().offer(t);
        }

        private ConcurrentLinkedQueue getQueue()
        {
            WeakReference q = queue;
            ConcurrentLinkedQueue d;
            if(q != null)
            {
                d = (ConcurrentLinkedQueue)q.get();
                if(d != null)
                    return d;
            }
            d = new ConcurrentLinkedQueue();
            queue = new WeakReference(d);
            return d;
        }

        protected abstract Object create();

        private volatile WeakReference queue;

        public Impl()
        {
        }
    }


    public abstract Object take();

    public abstract void recycle(Object obj);
}

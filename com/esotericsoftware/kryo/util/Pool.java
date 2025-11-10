// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Pool.java

package com.esotericsoftware.kryo.util;

import java.util.*;
import java.util.concurrent.LinkedBlockingQueue;

public abstract class Pool
{
    /* member class not found */
    class SoftReferenceQueue {}

    public static interface Poolable
    {

        public abstract void reset();
    }


    public Pool(boolean threadSafe, boolean softReferences)
    {
        this(threadSafe, softReferences, 0x7fffffff);
    }

    public Pool(boolean threadSafe, boolean softReferences, final int maximumCapacity)
    {
        Queue queue;
        if(threadSafe)
            queue = new LinkedBlockingQueue(maximumCapacity) {

                public boolean add(Object o)
                {
                    return super.offer(o);
                }

                final Pool this$0;

            
            {
                this.this$0 = Pool.this;
                super(arg0);
            }
            }
;
        else
        if(softReferences)
            queue = new LinkedList() {

                public boolean add(Object object)
                {
                    if(size() >= maximumCapacity)
                    {
                        return false;
                    } else
                    {
                        super.add(object);
                        return true;
                    }
                }

                final int val$maximumCapacity;
                final Pool this$0;

            
            {
                this.this$0 = Pool.this;
                maximumCapacity = i;
                super();
            }
            }
;
        else
            queue = new ArrayDeque() {

                public boolean offer(Object object)
                {
                    if(size() >= maximumCapacity)
                    {
                        return false;
                    } else
                    {
                        super.offer(object);
                        return true;
                    }
                }

                final int val$maximumCapacity;
                final Pool this$0;

            
            {
                this.this$0 = Pool.this;
                maximumCapacity = i;
                super();
            }
            }
;
        freeObjects = ((Queue) (softReferences ? ((Queue) (new SoftReferenceQueue(queue))) : queue));
    }

    protected abstract Object create();

    public Object obtain()
    {
        Object object = freeObjects.poll();
        return object == null ? create() : object;
    }

    public void free(Object object)
    {
        if(object == null)
            throw new IllegalArgumentException("object cannot be null.");
        reset(object);
        if(!freeObjects.offer(object) && (freeObjects instanceof SoftReferenceQueue))
        {
            ((SoftReferenceQueue)freeObjects).cleanOne();
            freeObjects.offer(object);
        }
        peak = Math.max(peak, freeObjects.size());
    }

    protected void reset(Object object)
    {
        if(object instanceof Poolable)
            ((Poolable)object).reset();
    }

    public void clear()
    {
        freeObjects.clear();
    }

    public void clean()
    {
        if(freeObjects instanceof SoftReferenceQueue)
            ((SoftReferenceQueue)freeObjects).clean();
    }

    public int getFree()
    {
        return freeObjects.size();
    }

    public int getPeak()
    {
        return peak;
    }

    public void resetPeak()
    {
        peak = 0;
    }

    private final Queue freeObjects;
    private int peak;
}

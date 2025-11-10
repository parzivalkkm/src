// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PairwiseEquivalence.java

package com.google.common.base;

import java.io.Serializable;
import java.util.Iterator;

// Referenced classes of package com.google.common.base:
//            Equivalence, Preconditions

final class PairwiseEquivalence extends Equivalence
    implements Serializable
{

    PairwiseEquivalence(Equivalence elementEquivalence)
    {
        this.elementEquivalence = (Equivalence)Preconditions.checkNotNull(elementEquivalence);
    }

    protected boolean doEquivalent(Iterable iterableA, Iterable iterableB)
    {
        Iterator iteratorA = iterableA.iterator();
        Iterator iteratorB;
        for(iteratorB = iterableB.iterator(); iteratorA.hasNext() && iteratorB.hasNext();)
            if(!elementEquivalence.equivalent(iteratorA.next(), iteratorB.next()))
                return false;

        return !iteratorA.hasNext() && !iteratorB.hasNext();
    }

    protected int doHash(Iterable iterable)
    {
        int hash = 0x13381;
        for(Iterator iterator = iterable.iterator(); iterator.hasNext();)
        {
            Object element = iterator.next();
            hash = hash * 24943 + elementEquivalence.hash(element);
        }

        return hash;
    }

    public boolean equals(Object object)
    {
        if(object instanceof PairwiseEquivalence)
        {
            PairwiseEquivalence that = (PairwiseEquivalence)object;
            return elementEquivalence.equals(that.elementEquivalence);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return elementEquivalence.hashCode() ^ 0x46a3eb07;
    }

    public String toString()
    {
        return (new StringBuilder()).append(elementEquivalence).append(".pairwise()").toString();
    }

    protected volatile int doHash(Object obj)
    {
        return doHash((Iterable)obj);
    }

    protected volatile boolean doEquivalent(Object obj, Object obj1)
    {
        return doEquivalent((Iterable)obj, (Iterable)obj1);
    }

    final Equivalence elementEquivalence;
    private static final long serialVersionUID = 1L;
}

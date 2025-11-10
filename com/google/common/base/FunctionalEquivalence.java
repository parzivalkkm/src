// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FunctionalEquivalence.java

package com.google.common.base;

import java.io.Serializable;

// Referenced classes of package com.google.common.base:
//            Equivalence, Function, Preconditions, Objects

final class FunctionalEquivalence extends Equivalence
    implements Serializable
{

    FunctionalEquivalence(Function function, Equivalence resultEquivalence)
    {
        this.function = (Function)Preconditions.checkNotNull(function);
        this.resultEquivalence = (Equivalence)Preconditions.checkNotNull(resultEquivalence);
    }

    protected boolean doEquivalent(Object a, Object b)
    {
        return resultEquivalence.equivalent(function.apply(a), function.apply(b));
    }

    protected int doHash(Object a)
    {
        return resultEquivalence.hash(function.apply(a));
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(obj instanceof FunctionalEquivalence)
        {
            FunctionalEquivalence that = (FunctionalEquivalence)obj;
            return function.equals(that.function) && resultEquivalence.equals(that.resultEquivalence);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return Objects.hashCode(new Object[] {
            function, resultEquivalence
        });
    }

    public String toString()
    {
        return (new StringBuilder()).append(resultEquivalence).append(".onResultOf(").append(function).append(")").toString();
    }

    private static final long serialVersionUID = 0L;
    private final Function function;
    private final Equivalence resultEquivalence;
}

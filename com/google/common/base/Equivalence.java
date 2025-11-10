// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Equivalence.java

package com.google.common.base;

import java.io.Serializable;

// Referenced classes of package com.google.common.base:
//            FunctionalEquivalence, PairwiseEquivalence, Function, Predicate, 
//            Preconditions, Objects

public abstract class Equivalence
{
    static final class Identity extends Equivalence
        implements Serializable
    {

        protected boolean doEquivalent(Object a, Object b)
        {
            return false;
        }

        protected int doHash(Object o)
        {
            return System.identityHashCode(o);
        }

        private Object readResolve()
        {
            return INSTANCE;
        }

        static final Identity INSTANCE = new Identity();
        private static final long serialVersionUID = 1L;


        Identity()
        {
        }
    }

    static final class Equals extends Equivalence
        implements Serializable
    {

        protected boolean doEquivalent(Object a, Object b)
        {
            return a.equals(b);
        }

        protected int doHash(Object o)
        {
            return o.hashCode();
        }

        private Object readResolve()
        {
            return INSTANCE;
        }

        static final Equals INSTANCE = new Equals();
        private static final long serialVersionUID = 1L;


        Equals()
        {
        }
    }

    private static final class EquivalentToPredicate
        implements Predicate, Serializable
    {

        public boolean apply(Object input)
        {
            return equivalence.equivalent(input, target);
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj instanceof EquivalentToPredicate)
            {
                EquivalentToPredicate that = (EquivalentToPredicate)obj;
                return equivalence.equals(that.equivalence) && Objects.equal(target, that.target);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return Objects.hashCode(new Object[] {
                equivalence, target
            });
        }

        public String toString()
        {
            return (new StringBuilder()).append(equivalence).append(".equivalentTo(").append(target).append(")").toString();
        }

        private final Equivalence equivalence;
        private final Object target;
        private static final long serialVersionUID = 0L;

        EquivalentToPredicate(Equivalence equivalence, Object target)
        {
            this.equivalence = (Equivalence)Preconditions.checkNotNull(equivalence);
            this.target = target;
        }
    }

    public static final class Wrapper
        implements Serializable
    {

        public Object get()
        {
            return reference;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(obj instanceof Wrapper)
            {
                Wrapper that = (Wrapper)obj;
                if(this.equivalence.equals(that.equivalence))
                {
                    Equivalence equivalence = this.equivalence;
                    return equivalence.equivalent(reference, that.reference);
                }
            }
            return false;
        }

        public int hashCode()
        {
            return equivalence.hash(reference);
        }

        public String toString()
        {
            return (new StringBuilder()).append(equivalence).append(".wrap(").append(reference).append(")").toString();
        }

        private final Equivalence equivalence;
        private final Object reference;
        private static final long serialVersionUID = 0L;

        private Wrapper(Equivalence equivalence, Object reference)
        {
            this.equivalence = (Equivalence)Preconditions.checkNotNull(equivalence);
            this.reference = reference;
        }

    }


    protected Equivalence()
    {
    }

    public final boolean equivalent(Object a, Object b)
    {
        if(a == b)
            return true;
        if(a == null || b == null)
            return false;
        else
            return doEquivalent(a, b);
    }

    protected abstract boolean doEquivalent(Object obj, Object obj1);

    public final int hash(Object t)
    {
        if(t == null)
            return 0;
        else
            return doHash(t);
    }

    protected abstract int doHash(Object obj);

    public final Equivalence onResultOf(Function function)
    {
        return new FunctionalEquivalence(function, this);
    }

    public final Wrapper wrap(Object reference)
    {
        return new Wrapper(this, reference);
    }

    public final Equivalence pairwise()
    {
        return new PairwiseEquivalence(this);
    }

    public final Predicate equivalentTo(Object target)
    {
        return new EquivalentToPredicate(this, target);
    }

    public static Equivalence equals()
    {
        return Equals.INSTANCE;
    }

    public static Equivalence identity()
    {
        return Identity.INSTANCE;
    }
}

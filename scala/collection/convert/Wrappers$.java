// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Wrappers.scala

package scala.collection.convert;

import scala.Serializable;

// Referenced classes of package scala.collection.convert:
//            Wrappers

public final class Wrappers$
    implements Wrappers, Serializable
{

    private Wrappers.IteratorWrapper. IteratorWrapper$lzycompute()
    {
        Wrappers$ wrappers$ = this;
        JVM INSTR monitorenter ;
        if(IteratorWrapper$module == null)
            IteratorWrapper$module = new Wrappers.IteratorWrapper.(this);
        this;
        JVM INSTR monitorexit ;
        return IteratorWrapper$module;
        wrappers$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Wrappers.IteratorWrapper. IteratorWrapper()
    {
        return IteratorWrapper$module != null ? IteratorWrapper$module : IteratorWrapper$lzycompute();
    }

    private Wrappers.JIteratorWrapper. JIteratorWrapper$lzycompute()
    {
        Wrappers$ wrappers$ = this;
        JVM INSTR monitorenter ;
        if(JIteratorWrapper$module == null)
            JIteratorWrapper$module = new Wrappers.JIteratorWrapper.(this);
        this;
        JVM INSTR monitorexit ;
        return JIteratorWrapper$module;
        wrappers$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Wrappers.JIteratorWrapper. JIteratorWrapper()
    {
        return JIteratorWrapper$module != null ? JIteratorWrapper$module : JIteratorWrapper$lzycompute();
    }

    private Wrappers.JEnumerationWrapper. JEnumerationWrapper$lzycompute()
    {
        Wrappers$ wrappers$ = this;
        JVM INSTR monitorenter ;
        if(JEnumerationWrapper$module == null)
            JEnumerationWrapper$module = new Wrappers.JEnumerationWrapper.(this);
        this;
        JVM INSTR monitorexit ;
        return JEnumerationWrapper$module;
        wrappers$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Wrappers.JEnumerationWrapper. JEnumerationWrapper()
    {
        return JEnumerationWrapper$module != null ? JEnumerationWrapper$module : JEnumerationWrapper$lzycompute();
    }

    private Wrappers.IterableWrapper. IterableWrapper$lzycompute()
    {
        Wrappers$ wrappers$ = this;
        JVM INSTR monitorenter ;
        if(IterableWrapper$module == null)
            IterableWrapper$module = new Wrappers.IterableWrapper.(this);
        this;
        JVM INSTR monitorexit ;
        return IterableWrapper$module;
        wrappers$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Wrappers.IterableWrapper. IterableWrapper()
    {
        return IterableWrapper$module != null ? IterableWrapper$module : IterableWrapper$lzycompute();
    }

    private Wrappers.JIterableWrapper. JIterableWrapper$lzycompute()
    {
        Wrappers$ wrappers$ = this;
        JVM INSTR monitorenter ;
        if(JIterableWrapper$module == null)
            JIterableWrapper$module = new Wrappers.JIterableWrapper.(this);
        this;
        JVM INSTR monitorexit ;
        return JIterableWrapper$module;
        wrappers$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Wrappers.JIterableWrapper. JIterableWrapper()
    {
        return JIterableWrapper$module != null ? JIterableWrapper$module : JIterableWrapper$lzycompute();
    }

    private Wrappers.JCollectionWrapper. JCollectionWrapper$lzycompute()
    {
        Wrappers$ wrappers$ = this;
        JVM INSTR monitorenter ;
        if(JCollectionWrapper$module == null)
            JCollectionWrapper$module = new Wrappers.JCollectionWrapper.(this);
        this;
        JVM INSTR monitorexit ;
        return JCollectionWrapper$module;
        wrappers$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Wrappers.JCollectionWrapper. JCollectionWrapper()
    {
        return JCollectionWrapper$module != null ? JCollectionWrapper$module : JCollectionWrapper$lzycompute();
    }

    private Wrappers.SeqWrapper. SeqWrapper$lzycompute()
    {
        Wrappers$ wrappers$ = this;
        JVM INSTR monitorenter ;
        if(SeqWrapper$module == null)
            SeqWrapper$module = new Wrappers.SeqWrapper.(this);
        this;
        JVM INSTR monitorexit ;
        return SeqWrapper$module;
        wrappers$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Wrappers.SeqWrapper. SeqWrapper()
    {
        return SeqWrapper$module != null ? SeqWrapper$module : SeqWrapper$lzycompute();
    }

    private Wrappers.MutableSeqWrapper. MutableSeqWrapper$lzycompute()
    {
        Wrappers$ wrappers$ = this;
        JVM INSTR monitorenter ;
        if(MutableSeqWrapper$module == null)
            MutableSeqWrapper$module = new Wrappers.MutableSeqWrapper.(this);
        this;
        JVM INSTR monitorexit ;
        return MutableSeqWrapper$module;
        wrappers$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Wrappers.MutableSeqWrapper. MutableSeqWrapper()
    {
        return MutableSeqWrapper$module != null ? MutableSeqWrapper$module : MutableSeqWrapper$lzycompute();
    }

    private Wrappers.MutableBufferWrapper. MutableBufferWrapper$lzycompute()
    {
        Wrappers$ wrappers$ = this;
        JVM INSTR monitorenter ;
        if(MutableBufferWrapper$module == null)
            MutableBufferWrapper$module = new Wrappers.MutableBufferWrapper.(this);
        this;
        JVM INSTR monitorexit ;
        return MutableBufferWrapper$module;
        wrappers$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Wrappers.MutableBufferWrapper. MutableBufferWrapper()
    {
        return MutableBufferWrapper$module != null ? MutableBufferWrapper$module : MutableBufferWrapper$lzycompute();
    }

    private Wrappers.JListWrapper. JListWrapper$lzycompute()
    {
        Wrappers$ wrappers$ = this;
        JVM INSTR monitorenter ;
        if(JListWrapper$module == null)
            JListWrapper$module = new Wrappers.JListWrapper.(this);
        this;
        JVM INSTR monitorexit ;
        return JListWrapper$module;
        wrappers$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Wrappers.JListWrapper. JListWrapper()
    {
        return JListWrapper$module != null ? JListWrapper$module : JListWrapper$lzycompute();
    }

    private Wrappers.MutableSetWrapper. MutableSetWrapper$lzycompute()
    {
        Wrappers$ wrappers$ = this;
        JVM INSTR monitorenter ;
        if(MutableSetWrapper$module == null)
            MutableSetWrapper$module = new Wrappers.MutableSetWrapper.(this);
        this;
        JVM INSTR monitorexit ;
        return MutableSetWrapper$module;
        wrappers$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Wrappers.MutableSetWrapper. MutableSetWrapper()
    {
        return MutableSetWrapper$module != null ? MutableSetWrapper$module : MutableSetWrapper$lzycompute();
    }

    private Wrappers.JSetWrapper. JSetWrapper$lzycompute()
    {
        Wrappers$ wrappers$ = this;
        JVM INSTR monitorenter ;
        if(JSetWrapper$module == null)
            JSetWrapper$module = new Wrappers.JSetWrapper.(this);
        this;
        JVM INSTR monitorexit ;
        return JSetWrapper$module;
        wrappers$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Wrappers.JSetWrapper. JSetWrapper()
    {
        return JSetWrapper$module != null ? JSetWrapper$module : JSetWrapper$lzycompute();
    }

    private Wrappers.MutableMapWrapper. MutableMapWrapper$lzycompute()
    {
        Wrappers$ wrappers$ = this;
        JVM INSTR monitorenter ;
        if(MutableMapWrapper$module == null)
            MutableMapWrapper$module = new Wrappers.MutableMapWrapper.(this);
        this;
        JVM INSTR monitorexit ;
        return MutableMapWrapper$module;
        wrappers$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Wrappers.MutableMapWrapper. MutableMapWrapper()
    {
        return MutableMapWrapper$module != null ? MutableMapWrapper$module : MutableMapWrapper$lzycompute();
    }

    private Wrappers.JMapWrapper. JMapWrapper$lzycompute()
    {
        Wrappers$ wrappers$ = this;
        JVM INSTR monitorenter ;
        if(JMapWrapper$module == null)
            JMapWrapper$module = new Wrappers.JMapWrapper.(this);
        this;
        JVM INSTR monitorexit ;
        return JMapWrapper$module;
        wrappers$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Wrappers.JMapWrapper. JMapWrapper()
    {
        return JMapWrapper$module != null ? JMapWrapper$module : JMapWrapper$lzycompute();
    }

    private Wrappers.JConcurrentMapDeprecatedWrapper. JConcurrentMapDeprecatedWrapper$lzycompute()
    {
        Wrappers$ wrappers$ = this;
        JVM INSTR monitorenter ;
        if(JConcurrentMapDeprecatedWrapper$module == null)
            JConcurrentMapDeprecatedWrapper$module = new Wrappers.JConcurrentMapDeprecatedWrapper.(this);
        this;
        JVM INSTR monitorexit ;
        return JConcurrentMapDeprecatedWrapper$module;
        wrappers$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Wrappers.JConcurrentMapDeprecatedWrapper. JConcurrentMapDeprecatedWrapper()
    {
        return JConcurrentMapDeprecatedWrapper$module != null ? JConcurrentMapDeprecatedWrapper$module : JConcurrentMapDeprecatedWrapper$lzycompute();
    }

    private Wrappers.JConcurrentMapWrapper. JConcurrentMapWrapper$lzycompute()
    {
        Wrappers$ wrappers$ = this;
        JVM INSTR monitorenter ;
        if(JConcurrentMapWrapper$module == null)
            JConcurrentMapWrapper$module = new Wrappers.JConcurrentMapWrapper.(this);
        this;
        JVM INSTR monitorexit ;
        return JConcurrentMapWrapper$module;
        wrappers$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Wrappers.JConcurrentMapWrapper. JConcurrentMapWrapper()
    {
        return JConcurrentMapWrapper$module != null ? JConcurrentMapWrapper$module : JConcurrentMapWrapper$lzycompute();
    }

    private Wrappers.DictionaryWrapper. DictionaryWrapper$lzycompute()
    {
        Wrappers$ wrappers$ = this;
        JVM INSTR monitorenter ;
        if(DictionaryWrapper$module == null)
            DictionaryWrapper$module = new Wrappers.DictionaryWrapper.(this);
        this;
        JVM INSTR monitorexit ;
        return DictionaryWrapper$module;
        wrappers$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Wrappers.DictionaryWrapper. DictionaryWrapper()
    {
        return DictionaryWrapper$module != null ? DictionaryWrapper$module : DictionaryWrapper$lzycompute();
    }

    private Wrappers.JDictionaryWrapper. JDictionaryWrapper$lzycompute()
    {
        Wrappers$ wrappers$ = this;
        JVM INSTR monitorenter ;
        if(JDictionaryWrapper$module == null)
            JDictionaryWrapper$module = new Wrappers.JDictionaryWrapper.(this);
        this;
        JVM INSTR monitorexit ;
        return JDictionaryWrapper$module;
        wrappers$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Wrappers.JDictionaryWrapper. JDictionaryWrapper()
    {
        return JDictionaryWrapper$module != null ? JDictionaryWrapper$module : JDictionaryWrapper$lzycompute();
    }

    private Wrappers.JPropertiesWrapper. JPropertiesWrapper$lzycompute()
    {
        Wrappers$ wrappers$ = this;
        JVM INSTR monitorenter ;
        if(JPropertiesWrapper$module == null)
            JPropertiesWrapper$module = new Wrappers.JPropertiesWrapper.(this);
        this;
        JVM INSTR monitorexit ;
        return JPropertiesWrapper$module;
        wrappers$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Wrappers.JPropertiesWrapper. JPropertiesWrapper()
    {
        return JPropertiesWrapper$module != null ? JPropertiesWrapper$module : JPropertiesWrapper$lzycompute();
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Wrappers$()
    {
        Wrappers.class.$init$(this);
    }

    public static final Wrappers$ MODULE$ = this;
    public static final long serialVersionUID = 0xaeb4b38a2cdabc81L;
    private volatile Wrappers.IteratorWrapper. IteratorWrapper$module;
    private volatile Wrappers.JIteratorWrapper. JIteratorWrapper$module;
    private volatile Wrappers.JEnumerationWrapper. JEnumerationWrapper$module;
    private volatile Wrappers.IterableWrapper. IterableWrapper$module;
    private volatile Wrappers.JIterableWrapper. JIterableWrapper$module;
    private volatile Wrappers.JCollectionWrapper. JCollectionWrapper$module;
    private volatile Wrappers.SeqWrapper. SeqWrapper$module;
    private volatile Wrappers.MutableSeqWrapper. MutableSeqWrapper$module;
    private volatile Wrappers.MutableBufferWrapper. MutableBufferWrapper$module;
    private volatile Wrappers.JListWrapper. JListWrapper$module;
    private volatile Wrappers.MutableSetWrapper. MutableSetWrapper$module;
    private volatile Wrappers.JSetWrapper. JSetWrapper$module;
    private volatile Wrappers.MutableMapWrapper. MutableMapWrapper$module;
    private volatile Wrappers.JMapWrapper. JMapWrapper$module;
    private volatile Wrappers.JConcurrentMapDeprecatedWrapper. JConcurrentMapDeprecatedWrapper$module;
    private volatile Wrappers.JConcurrentMapWrapper. JConcurrentMapWrapper$module;
    private volatile Wrappers.DictionaryWrapper. DictionaryWrapper$module;
    private volatile Wrappers.JDictionaryWrapper. JDictionaryWrapper$module;
    private volatile Wrappers.JPropertiesWrapper. JPropertiesWrapper$module;

    static 
    {
        new Wrappers$();
    }
}

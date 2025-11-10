// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IndexedSeq.scala

package scala.collection;

import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenTraversableFactory;
import scala.collection.generic.SeqFactory;
import scala.collection.mutable.Builder;

public final class IndexedSeq$ extends SeqFactory
{

    private scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom ReusableCBF$lzycompute()
    {
        IndexedSeq$ indexedseq$ = this;
        JVM INSTR monitorenter ;
        if(!bitmap$0)
        {
            ReusableCBF = new scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom() {

                public Builder apply()
                {
                    return IndexedSeq$.MODULE$.newBuilder();
                }

            }
;
            bitmap$0 = true;
        }
        this;
        JVM INSTR monitorexit ;
        return ReusableCBF;
        indexedseq$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom ReusableCBF()
    {
        return bitmap$0 ? ReusableCBF : ReusableCBF$lzycompute();
    }

    public Builder newBuilder()
    {
        return scala.collection.immutable.IndexedSeq$.MODULE$.newBuilder();
    }

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    private IndexedSeq$()
    {
    }

    public static final IndexedSeq$ MODULE$ = this;
    private scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom ReusableCBF;
    private volatile boolean bitmap$0;

    static 
    {
        new IndexedSeq$();
    }
}

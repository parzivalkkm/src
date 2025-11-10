// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongMap.scala

package scala.collection.immutable;

import scala.MatchError;
import scala.Tuple2;
import scala.collection.generic.BitOperations;

// Referenced classes of package scala.collection.immutable:
//            LongMap, IndexedSeq

public final class LongMapUtils$
    implements scala.collection.generic.BitOperations.Long
{

    public boolean zero(long i, long mask)
    {
        return scala.collection.generic.BitOperations.Long.class.zero(this, i, mask);
    }

    public long mask(long i, long mask)
    {
        return scala.collection.generic.BitOperations.Long.class.mask(this, i, mask);
    }

    public boolean hasMatch(long key, long prefix, long m)
    {
        return scala.collection.generic.BitOperations.Long.class.hasMatch(this, key, prefix, m);
    }

    public boolean unsignedCompare(long i, long j)
    {
        return scala.collection.generic.BitOperations.Long.class.unsignedCompare(this, i, j);
    }

    public boolean shorter(long m1, long m2)
    {
        return scala.collection.generic.BitOperations.Long.class.shorter(this, m1, m2);
    }

    public long complement(long i)
    {
        return scala.collection.generic.BitOperations.Long.class.complement(this, i);
    }

    public IndexedSeq bits(long num)
    {
        return scala.collection.generic.BitOperations.Long.class.bits(this, num);
    }

    public String bitString(long num, String sep)
    {
        return scala.collection.generic.BitOperations.Long.class.bitString(this, num, sep);
    }

    public long highestOneBit(long j)
    {
        return scala.collection.generic.BitOperations.Long.class.highestOneBit(this, j);
    }

    public String bitString$default$2()
    {
        return scala.collection.generic.BitOperations.Long.class.bitString$default$2(this);
    }

    public long branchMask(long i, long j)
    {
        return highestOneBit(i ^ j);
    }

    public LongMap join(long p1, LongMap t1, long p2, LongMap t2)
    {
        long m = branchMask(p1, p2);
        long p = mask(p1, m);
        return zero(p1, m) ? new LongMap.Bin(p, m, t1, t2) : new LongMap.Bin(p, m, t2, t1);
    }

    public LongMap bin(long prefix, long mask, LongMap left, LongMap right)
    {
        Tuple2 tuple2;
        tuple2 = new Tuple2(left, right);
        if(tuple2 == null)
            break MISSING_BLOCK_LABEL_62;
        LongMap.Nil..MODULE$;
        Object obj;
        obj = tuple2._2();
        if(LongMap.Nil..MODULE$ != null)
            break MISSING_BLOCK_LABEL_41;
        JVM INSTR pop ;
        if(obj != null)
            break MISSING_BLOCK_LABEL_62;
        break MISSING_BLOCK_LABEL_49;
        obj;
        equals();
        JVM INSTR ifeq 62;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_49;
_L2:
        break MISSING_BLOCK_LABEL_62;
        Object obj1;
        obj1 = (LongMap)tuple2._1();
        break MISSING_BLOCK_LABEL_143;
        if(tuple2 == null)
            break MISSING_BLOCK_LABEL_111;
        LongMap.Nil..MODULE$;
        Object obj2;
        obj2 = tuple2._1();
        if(LongMap.Nil..MODULE$ != null)
            break MISSING_BLOCK_LABEL_90;
        JVM INSTR pop ;
        if(obj2 != null)
            break MISSING_BLOCK_LABEL_111;
        break MISSING_BLOCK_LABEL_98;
        obj2;
        equals();
        JVM INSTR ifeq 111;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_98;
_L4:
        break MISSING_BLOCK_LABEL_111;
        obj1 = (LongMap)tuple2._2();
        break MISSING_BLOCK_LABEL_143;
        if(tuple2 == null)
            break MISSING_BLOCK_LABEL_146;
        obj1 = new LongMap.Bin(prefix, mask, (LongMap)tuple2._1(), (LongMap)tuple2._2());
        return ((LongMap) (obj1));
        throw new MatchError(tuple2);
    }

    private LongMapUtils$()
    {
        scala.collection.generic.BitOperations.Long.class.$init$(this);
    }

    public static final LongMapUtils$ MODULE$ = this;

    static 
    {
        new LongMapUtils$();
    }
}

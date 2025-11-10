// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntMap.scala

package scala.collection.immutable;

import scala.MatchError;
import scala.Tuple2;
import scala.collection.generic.BitOperations;

// Referenced classes of package scala.collection.immutable:
//            IntMap, IndexedSeq

public final class IntMapUtils$
    implements scala.collection.generic.BitOperations.Int
{

    public boolean zero(int i, int mask)
    {
        return scala.collection.generic.BitOperations.Int.class.zero(this, i, mask);
    }

    public int mask(int i, int mask)
    {
        return scala.collection.generic.BitOperations.Int.class.mask(this, i, mask);
    }

    public boolean hasMatch(int key, int prefix, int m)
    {
        return scala.collection.generic.BitOperations.Int.class.hasMatch(this, key, prefix, m);
    }

    public boolean unsignedCompare(int i, int j)
    {
        return scala.collection.generic.BitOperations.Int.class.unsignedCompare(this, i, j);
    }

    public boolean shorter(int m1, int m2)
    {
        return scala.collection.generic.BitOperations.Int.class.shorter(this, m1, m2);
    }

    public int complement(int i)
    {
        return scala.collection.generic.BitOperations.Int.class.complement(this, i);
    }

    public IndexedSeq bits(int num)
    {
        return scala.collection.generic.BitOperations.Int.class.bits(this, num);
    }

    public String bitString(int num, String sep)
    {
        return scala.collection.generic.BitOperations.Int.class.bitString(this, num, sep);
    }

    public int highestOneBit(int j)
    {
        return scala.collection.generic.BitOperations.Int.class.highestOneBit(this, j);
    }

    public String bitString$default$2()
    {
        return scala.collection.generic.BitOperations.Int.class.bitString$default$2(this);
    }

    public int branchMask(int i, int j)
    {
        return highestOneBit(i ^ j);
    }

    public IntMap join(int p1, IntMap t1, int p2, IntMap t2)
    {
        int m = branchMask(p1, p2);
        int p = mask(p1, m);
        return zero(p1, m) ? new IntMap.Bin(p, m, t1, t2) : new IntMap.Bin(p, m, t2, t1);
    }

    public IntMap bin(int prefix, int mask, IntMap left, IntMap right)
    {
        Tuple2 tuple2;
        tuple2 = new Tuple2(left, right);
        if(tuple2 == null)
            break MISSING_BLOCK_LABEL_61;
        IntMap.Nil..MODULE$;
        Object obj;
        obj = tuple2._2();
        if(IntMap.Nil..MODULE$ != null)
            break MISSING_BLOCK_LABEL_40;
        JVM INSTR pop ;
        if(obj != null)
            break MISSING_BLOCK_LABEL_61;
        break MISSING_BLOCK_LABEL_48;
        obj;
        equals();
        JVM INSTR ifeq 61;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_48;
_L2:
        break MISSING_BLOCK_LABEL_61;
        Object obj1;
        obj1 = (IntMap)tuple2._1();
        break MISSING_BLOCK_LABEL_142;
        if(tuple2 == null)
            break MISSING_BLOCK_LABEL_110;
        IntMap.Nil..MODULE$;
        Object obj2;
        obj2 = tuple2._1();
        if(IntMap.Nil..MODULE$ != null)
            break MISSING_BLOCK_LABEL_89;
        JVM INSTR pop ;
        if(obj2 != null)
            break MISSING_BLOCK_LABEL_110;
        break MISSING_BLOCK_LABEL_97;
        obj2;
        equals();
        JVM INSTR ifeq 110;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_97;
_L4:
        break MISSING_BLOCK_LABEL_110;
        obj1 = (IntMap)tuple2._2();
        break MISSING_BLOCK_LABEL_142;
        if(tuple2 == null)
            break MISSING_BLOCK_LABEL_145;
        obj1 = new IntMap.Bin(prefix, mask, (IntMap)tuple2._1(), (IntMap)tuple2._2());
        return ((IntMap) (obj1));
        throw new MatchError(tuple2);
    }

    private IntMapUtils$()
    {
        scala.collection.generic.BitOperations.Int.class.$init$(this);
    }

    public static final IntMapUtils$ MODULE$ = this;

    static 
    {
        new IntMapUtils$();
    }
}

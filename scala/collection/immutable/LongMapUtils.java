// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongMap.scala

package scala.collection.immutable;


// Referenced classes of package scala.collection.immutable:
//            LongMapUtils$, IndexedSeq, LongMap

public final class LongMapUtils
{

    public static String bitString$default$2()
    {
        return LongMapUtils$.MODULE$.bitString$default$2();
    }

    public static long highestOneBit(long l)
    {
        return LongMapUtils$.MODULE$.highestOneBit(l);
    }

    public static String bitString(long l, String s)
    {
        return LongMapUtils$.MODULE$.bitString(l, s);
    }

    public static IndexedSeq bits(long l)
    {
        return LongMapUtils$.MODULE$.bits(l);
    }

    public static long complement(long l)
    {
        return LongMapUtils$.MODULE$.complement(l);
    }

    public static boolean shorter(long l, long l1)
    {
        return LongMapUtils$.MODULE$.shorter(l, l1);
    }

    public static boolean unsignedCompare(long l, long l1)
    {
        return LongMapUtils$.MODULE$.unsignedCompare(l, l1);
    }

    public static boolean hasMatch(long l, long l1, long l2)
    {
        return LongMapUtils$.MODULE$.hasMatch(l, l1, l2);
    }

    public static long mask(long l, long l1)
    {
        return LongMapUtils$.MODULE$.mask(l, l1);
    }

    public static boolean zero(long l, long l1)
    {
        return LongMapUtils$.MODULE$.zero(l, l1);
    }

    public static LongMap bin(long l, long l1, LongMap longmap, LongMap longmap1)
    {
        return LongMapUtils$.MODULE$.bin(l, l1, longmap, longmap1);
    }

    public static LongMap join(long l, LongMap longmap, long l1, LongMap longmap1)
    {
        return LongMapUtils$.MODULE$.join(l, longmap, l1, longmap1);
    }

    public static long branchMask(long l, long l1)
    {
        return LongMapUtils$.MODULE$.branchMask(l, l1);
    }
}

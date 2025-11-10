// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntMap.scala

package scala.collection.immutable;


// Referenced classes of package scala.collection.immutable:
//            IntMapUtils$, IndexedSeq, IntMap

public final class IntMapUtils
{

    public static String bitString$default$2()
    {
        return IntMapUtils$.MODULE$.bitString$default$2();
    }

    public static int highestOneBit(int i)
    {
        return IntMapUtils$.MODULE$.highestOneBit(i);
    }

    public static String bitString(int i, String s)
    {
        return IntMapUtils$.MODULE$.bitString(i, s);
    }

    public static IndexedSeq bits(int i)
    {
        return IntMapUtils$.MODULE$.bits(i);
    }

    public static int complement(int i)
    {
        return IntMapUtils$.MODULE$.complement(i);
    }

    public static boolean shorter(int i, int j)
    {
        return IntMapUtils$.MODULE$.shorter(i, j);
    }

    public static boolean unsignedCompare(int i, int j)
    {
        return IntMapUtils$.MODULE$.unsignedCompare(i, j);
    }

    public static boolean hasMatch(int i, int j, int k)
    {
        return IntMapUtils$.MODULE$.hasMatch(i, j, k);
    }

    public static int mask(int i, int j)
    {
        return IntMapUtils$.MODULE$.mask(i, j);
    }

    public static boolean zero(int i, int j)
    {
        return IntMapUtils$.MODULE$.zero(i, j);
    }

    public static IntMap bin(int i, int j, IntMap intmap, IntMap intmap1)
    {
        return IntMapUtils$.MODULE$.bin(i, j, intmap, intmap1);
    }

    public static IntMap join(int i, IntMap intmap, int j, IntMap intmap1)
    {
        return IntMapUtils$.MODULE$.join(i, intmap, j, intmap1);
    }

    public static int branchMask(int i, int j)
    {
        return IntMapUtils$.MODULE$.branchMask(i, j);
    }
}

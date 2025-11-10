// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProtobufLists.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            AbstractProtobufList, BooleanArrayList, IntArrayList, LongArrayList, 
//            FloatArrayList, DoubleArrayList, ProtobufArrayList, Internal

final class ProtobufLists
{

    private ProtobufLists()
    {
    }

    public static Internal.ProtobufList emptyProtobufList()
    {
        return ProtobufArrayList.emptyList();
    }

    public static Internal.ProtobufList mutableCopy(Internal.ProtobufList list)
    {
        int size = list.size();
        return list.mutableCopyWithCapacity(size != 0 ? size * 2 : 10);
    }

    public static Internal.BooleanList emptyBooleanList()
    {
        return BooleanArrayList.emptyList();
    }

    public static Internal.BooleanList newBooleanList()
    {
        return new BooleanArrayList();
    }

    public static Internal.IntList emptyIntList()
    {
        return IntArrayList.emptyList();
    }

    public static Internal.IntList newIntList()
    {
        return new IntArrayList();
    }

    public static Internal.LongList emptyLongList()
    {
        return LongArrayList.emptyList();
    }

    public static Internal.LongList newLongList()
    {
        return new LongArrayList();
    }

    public static Internal.FloatList emptyFloatList()
    {
        return FloatArrayList.emptyList();
    }

    public static Internal.FloatList newFloatList()
    {
        return new FloatArrayList();
    }

    public static Internal.DoubleList emptyDoubleList()
    {
        return DoubleArrayList.emptyList();
    }

    public static Internal.DoubleList newDoubleList()
    {
        return new DoubleArrayList();
    }
}

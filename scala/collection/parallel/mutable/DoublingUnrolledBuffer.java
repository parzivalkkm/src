// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnrolledParArrayCombiner.scala

package scala.collection.parallel.mutable;

import scala.collection.mutable.UnrolledBuffer;
import scala.reflect.ClassTag;

public class DoublingUnrolledBuffer extends UnrolledBuffer
{

    public int calcNextLength(int sz)
    {
        return sz >= 10000 ? sz : sz * 2;
    }

    public scala.collection.mutable.UnrolledBuffer.Unrolled newUnrolled()
    {
        return new scala.collection.mutable.UnrolledBuffer.Unrolled(0, super.tag().newArray(4), null, this, super.tag());
    }

    public DoublingUnrolledBuffer(ClassTag t)
    {
        super(t);
    }
}

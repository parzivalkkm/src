// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection.parallel.mutable;

import scala.collection.mutable.ArraySeq;

public class ExposedArraySeq extends ArraySeq
{

    public Object[] array()
    {
        return array;
    }

    public int length()
    {
        return length;
    }

    public String stringPrefix()
    {
        return "ArraySeq";
    }

    public ExposedArraySeq(Object arr[], int sz)
    {
        super(sz);
        array = arr;
    }

    private final Object array[];
    private final int length = super.length();
}

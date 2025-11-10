// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection.parallel.mutable;


public interface SizeMapUtils
{

    public abstract int calcNumElems(int i, int j, int k, int l);

    public abstract int countElems(int i, int j);

    public abstract int countBucketSizes(int i, int j);
}

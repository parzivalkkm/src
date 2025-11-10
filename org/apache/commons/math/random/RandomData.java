// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomData.java

package org.apache.commons.math.random;

import java.util.Collection;

public interface RandomData
{

    public abstract String nextHexString(int i);

    public abstract int nextInt(int i, int j);

    public abstract long nextLong(long l, long l1);

    public abstract String nextSecureHexString(int i);

    public abstract int nextSecureInt(int i, int j);

    public abstract long nextSecureLong(long l, long l1);

    public abstract long nextPoisson(double d);

    public abstract double nextGaussian(double d, double d1);

    public abstract double nextExponential(double d);

    public abstract double nextUniform(double d, double d1);

    public abstract int[] nextPermutation(int i, int j);

    public abstract Object[] nextSample(Collection collection, int i);
}

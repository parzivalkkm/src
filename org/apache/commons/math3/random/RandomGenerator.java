// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomGenerator.java

package org.apache.commons.math3.random;


public interface RandomGenerator
{

    public abstract void setSeed(int i);

    public abstract void setSeed(int ai[]);

    public abstract void setSeed(long l);

    public abstract void nextBytes(byte abyte0[]);

    public abstract int nextInt();

    public abstract int nextInt(int i);

    public abstract long nextLong();

    public abstract boolean nextBoolean();

    public abstract float nextFloat();

    public abstract double nextDouble();

    public abstract double nextGaussian();
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RealVectorChangingVisitor.java

package org.apache.commons.math3.linear;


public interface RealVectorChangingVisitor
{

    public abstract void start(int i, int j, int k);

    public abstract double visit(int i, double d);

    public abstract double end();
}

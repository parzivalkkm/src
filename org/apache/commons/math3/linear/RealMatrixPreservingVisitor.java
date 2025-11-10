// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RealMatrixPreservingVisitor.java

package org.apache.commons.math3.linear;


public interface RealMatrixPreservingVisitor
{

    public abstract void start(int i, int j, int k, int l, int i1, int j1);

    public abstract void visit(int i, int j, double d);

    public abstract double end();
}

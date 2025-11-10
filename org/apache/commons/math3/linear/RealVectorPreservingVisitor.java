// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RealVectorPreservingVisitor.java

package org.apache.commons.math3.linear;


public interface RealVectorPreservingVisitor
{

    public abstract void start(int i, int j, int k);

    public abstract void visit(int i, double d);

    public abstract double end();
}

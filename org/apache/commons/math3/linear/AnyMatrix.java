// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnyMatrix.java

package org.apache.commons.math3.linear;


public interface AnyMatrix
{

    public abstract boolean isSquare();

    public abstract int getRowDimension();

    public abstract int getColumnDimension();
}

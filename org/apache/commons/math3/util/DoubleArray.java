// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DoubleArray.java

package org.apache.commons.math3.util;


public interface DoubleArray
{

    public abstract int getNumElements();

    public abstract double getElement(int i);

    public abstract void setElement(int i, double d);

    public abstract void addElement(double d);

    public abstract void addElements(double ad[]);

    public abstract double addElementRolling(double d);

    public abstract double[] getElements();

    public abstract void clear();
}

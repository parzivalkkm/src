// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Values2D.java

package org.jfree.data;


public interface Values2D
{

    public abstract int getRowCount();

    public abstract int getColumnCount();

    public abstract Number getValue(int i, int j);
}

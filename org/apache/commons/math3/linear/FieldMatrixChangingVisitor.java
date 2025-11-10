// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldMatrixChangingVisitor.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.FieldElement;

public interface FieldMatrixChangingVisitor
{

    public abstract void start(int i, int j, int k, int l, int i1, int j1);

    public abstract FieldElement visit(int i, int j, FieldElement fieldelement);

    public abstract FieldElement end();
}

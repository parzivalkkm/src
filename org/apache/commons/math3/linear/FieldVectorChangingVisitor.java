// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldVectorChangingVisitor.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.FieldElement;

public interface FieldVectorChangingVisitor
{

    public abstract void start(int i, int j, int k);

    public abstract FieldElement visit(int i, FieldElement fieldelement);

    public abstract FieldElement end();
}

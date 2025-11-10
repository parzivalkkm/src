// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RealMatrixChangingVisitor.java

package org.apache.commons.math.linear;


// Referenced classes of package org.apache.commons.math.linear:
//            MatrixVisitorException

public interface RealMatrixChangingVisitor
{

    public abstract void start(int i, int j, int k, int l, int i1, int j1);

    public abstract double visit(int i, int j, double d)
        throws MatrixVisitorException;

    public abstract double end();
}

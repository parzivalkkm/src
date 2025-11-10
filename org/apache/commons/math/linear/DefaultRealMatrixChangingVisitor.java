// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultRealMatrixChangingVisitor.java

package org.apache.commons.math.linear;


// Referenced classes of package org.apache.commons.math.linear:
//            RealMatrixChangingVisitor, MatrixVisitorException

public class DefaultRealMatrixChangingVisitor
    implements RealMatrixChangingVisitor
{

    public DefaultRealMatrixChangingVisitor()
    {
    }

    public void start(int i, int j, int k, int l, int i1, int j1)
    {
    }

    public double visit(int row, int column, double value)
        throws MatrixVisitorException
    {
        return value;
    }

    public double end()
    {
        return 0.0D;
    }
}

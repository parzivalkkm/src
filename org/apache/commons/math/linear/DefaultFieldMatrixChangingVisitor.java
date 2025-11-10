// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultFieldMatrixChangingVisitor.java

package org.apache.commons.math.linear;

import org.apache.commons.math.FieldElement;

// Referenced classes of package org.apache.commons.math.linear:
//            FieldMatrixChangingVisitor, MatrixVisitorException

public class DefaultFieldMatrixChangingVisitor
    implements FieldMatrixChangingVisitor
{

    public DefaultFieldMatrixChangingVisitor(FieldElement zero)
    {
        this.zero = zero;
    }

    public void start(int i, int j, int k, int l, int i1, int j1)
    {
    }

    public FieldElement visit(int row, int column, FieldElement value)
        throws MatrixVisitorException
    {
        return value;
    }

    public FieldElement end()
    {
        return zero;
    }

    private final FieldElement zero;
}

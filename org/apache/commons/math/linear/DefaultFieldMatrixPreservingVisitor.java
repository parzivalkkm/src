// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultFieldMatrixPreservingVisitor.java

package org.apache.commons.math.linear;

import org.apache.commons.math.FieldElement;

// Referenced classes of package org.apache.commons.math.linear:
//            FieldMatrixPreservingVisitor, MatrixVisitorException

public class DefaultFieldMatrixPreservingVisitor
    implements FieldMatrixPreservingVisitor
{

    public DefaultFieldMatrixPreservingVisitor(FieldElement zero)
    {
        this.zero = zero;
    }

    public void start(int i, int j, int k, int l, int i1, int j1)
    {
    }

    public void visit(int i, int j, FieldElement fieldelement)
        throws MatrixVisitorException
    {
    }

    public FieldElement end()
    {
        return zero;
    }

    private final FieldElement zero;
}

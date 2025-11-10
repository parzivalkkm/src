// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BoundarySizeVisitor.java

package org.apache.commons.math3.geometry.partitioning;


// Referenced classes of package org.apache.commons.math3.geometry.partitioning:
//            BoundaryAttribute, BSPTreeVisitor, BSPTree, SubHyperplane

class BoundarySizeVisitor
    implements BSPTreeVisitor
{

    public BoundarySizeVisitor()
    {
        boundarySize = 0.0D;
    }

    public BSPTreeVisitor.Order visitOrder(BSPTree node)
    {
        return BSPTreeVisitor.Order.MINUS_SUB_PLUS;
    }

    public void visitInternalNode(BSPTree node)
    {
        BoundaryAttribute attribute = (BoundaryAttribute)node.getAttribute();
        if(attribute.getPlusOutside() != null)
            boundarySize += attribute.getPlusOutside().getSize();
        if(attribute.getPlusInside() != null)
            boundarySize += attribute.getPlusInside().getSize();
    }

    public void visitLeafNode(BSPTree bsptree)
    {
    }

    public double getSize()
    {
        return boundarySize;
    }

    private double boundarySize;
}

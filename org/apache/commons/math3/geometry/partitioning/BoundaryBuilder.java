// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BoundaryBuilder.java

package org.apache.commons.math3.geometry.partitioning;


// Referenced classes of package org.apache.commons.math3.geometry.partitioning:
//            Characterization, NodesSet, BoundaryAttribute, BSPTreeVisitor, 
//            BSPTree, SubHyperplane

class BoundaryBuilder
    implements BSPTreeVisitor
{

    BoundaryBuilder()
    {
    }

    public BSPTreeVisitor.Order visitOrder(BSPTree node)
    {
        return BSPTreeVisitor.Order.PLUS_MINUS_SUB;
    }

    public void visitInternalNode(BSPTree node)
    {
        SubHyperplane plusOutside = null;
        SubHyperplane plusInside = null;
        NodesSet splitters = null;
        Characterization plusChar = new Characterization(node.getPlus(), node.getCut().copySelf());
        if(plusChar.touchOutside())
        {
            Characterization minusChar = new Characterization(node.getMinus(), plusChar.outsideTouching());
            if(minusChar.touchInside())
            {
                plusOutside = minusChar.insideTouching();
                splitters = new NodesSet();
                splitters.addAll(minusChar.getInsideSplitters());
                splitters.addAll(plusChar.getOutsideSplitters());
            }
        }
        if(plusChar.touchInside())
        {
            Characterization minusChar = new Characterization(node.getMinus(), plusChar.insideTouching());
            if(minusChar.touchOutside())
            {
                plusInside = minusChar.outsideTouching();
                if(splitters == null)
                    splitters = new NodesSet();
                splitters.addAll(minusChar.getOutsideSplitters());
                splitters.addAll(plusChar.getInsideSplitters());
            }
        }
        if(splitters != null)
        {
            for(BSPTree up = node.getParent(); up != null; up = up.getParent())
                splitters.add(up);

        }
        node.setAttribute(new BoundaryAttribute(plusOutside, plusInside, splitters));
    }

    public void visitLeafNode(BSPTree bsptree)
    {
    }
}

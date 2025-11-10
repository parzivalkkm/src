// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BoundaryProjector.java

package org.apache.commons.math3.geometry.partitioning;

import java.util.*;
import org.apache.commons.math3.geometry.Point;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.geometry.partitioning:
//            Region, BoundaryProjection, BoundaryAttribute, AbstractSubHyperplane, 
//            Embedding, BSPTreeVisitor, BSPTree, SubHyperplane, 
//            Hyperplane

class BoundaryProjector
    implements BSPTreeVisitor
{

    public BoundaryProjector(Point original)
    {
        this.original = original;
        projected = null;
        leaf = null;
        offset = (1.0D / 0.0D);
    }

    public BSPTreeVisitor.Order visitOrder(BSPTree node)
    {
        if(node.getCut().getHyperplane().getOffset(original) <= 0.0D)
            return BSPTreeVisitor.Order.MINUS_SUB_PLUS;
        else
            return BSPTreeVisitor.Order.PLUS_SUB_MINUS;
    }

    public void visitInternalNode(BSPTree node)
    {
        Hyperplane hyperplane = node.getCut().getHyperplane();
        double signedOffset = hyperplane.getOffset(original);
        if(FastMath.abs(signedOffset) < offset)
        {
            Point regular = hyperplane.project(original);
            List boundaryParts = boundaryRegions(node);
            boolean regularFound = false;
            Iterator i$ = boundaryParts.iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Region part = (Region)i$.next();
                if(!regularFound && belongsToPart(regular, hyperplane, part))
                {
                    projected = regular;
                    offset = FastMath.abs(signedOffset);
                    regularFound = true;
                }
            } while(true);
            if(!regularFound)
            {
                i$ = boundaryParts.iterator();
                do
                {
                    if(!i$.hasNext())
                        break;
                    Region part = (Region)i$.next();
                    Point spI = singularProjection(regular, hyperplane, part);
                    if(spI != null)
                    {
                        double distance = original.distance(spI);
                        if(distance < offset)
                        {
                            projected = spI;
                            offset = distance;
                        }
                    }
                } while(true);
            }
        }
    }

    public void visitLeafNode(BSPTree node)
    {
        if(leaf == null)
            leaf = node;
    }

    public BoundaryProjection getProjection()
    {
        offset = FastMath.copySign(offset, ((Boolean)leaf.getAttribute()).booleanValue() ? -1D : 1.0D);
        return new BoundaryProjection(original, projected, offset);
    }

    private List boundaryRegions(BSPTree node)
    {
        List regions = new ArrayList(2);
        BoundaryAttribute ba = (BoundaryAttribute)node.getAttribute();
        addRegion(ba.getPlusInside(), regions);
        addRegion(ba.getPlusOutside(), regions);
        return regions;
    }

    private void addRegion(SubHyperplane sub, List list)
    {
        if(sub != null)
        {
            Region region = ((AbstractSubHyperplane)sub).getRemainingRegion();
            if(region != null)
                list.add(region);
        }
    }

    private boolean belongsToPart(Point point, Hyperplane hyperplane, Region part)
    {
        Embedding embedding = (Embedding)hyperplane;
        return part.checkPoint(embedding.toSubSpace(point)) != Region.Location.OUTSIDE;
    }

    private Point singularProjection(Point point, Hyperplane hyperplane, Region part)
    {
        Embedding embedding = (Embedding)hyperplane;
        BoundaryProjection bp = part.projectToBoundary(embedding.toSubSpace(point));
        return bp.getProjected() != null ? embedding.toSpace(bp.getProjected()) : null;
    }

    private final Point original;
    private Point projected;
    private BSPTree leaf;
    private double offset;
}

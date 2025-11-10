// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractSubHyperplane.java

package org.apache.commons.math3.geometry.partitioning;

import java.util.*;

// Referenced classes of package org.apache.commons.math3.geometry.partitioning:
//            RegionFactory, BSPTree, BoundaryAttribute, NodesSet, 
//            SubHyperplane, Hyperplane, Region, Transform, 
//            Side

public abstract class AbstractSubHyperplane
    implements SubHyperplane
{

    protected AbstractSubHyperplane(Hyperplane hyperplane, Region remainingRegion)
    {
        this.hyperplane = hyperplane;
        this.remainingRegion = remainingRegion;
    }

    protected abstract AbstractSubHyperplane buildNew(Hyperplane hyperplane1, Region region);

    public AbstractSubHyperplane copySelf()
    {
        return buildNew(hyperplane.copySelf(), remainingRegion);
    }

    public Hyperplane getHyperplane()
    {
        return hyperplane;
    }

    public Region getRemainingRegion()
    {
        return remainingRegion;
    }

    public double getSize()
    {
        return remainingRegion.getSize();
    }

    public AbstractSubHyperplane reunite(SubHyperplane other)
    {
        AbstractSubHyperplane o = (AbstractSubHyperplane)other;
        return buildNew(hyperplane, (new RegionFactory()).union(remainingRegion, o.remainingRegion));
    }

    public AbstractSubHyperplane applyTransform(Transform transform)
    {
        Hyperplane tHyperplane = transform.apply(hyperplane);
        Map map = new HashMap();
        BSPTree tTree = recurseTransform(remainingRegion.getTree(false), tHyperplane, transform, map);
        Iterator i$ = map.entrySet().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)i$.next();
            if(((BSPTree)entry.getKey()).getCut() != null)
            {
                BoundaryAttribute original = (BoundaryAttribute)((BSPTree)entry.getKey()).getAttribute();
                if(original != null)
                {
                    BoundaryAttribute transformed = (BoundaryAttribute)((BSPTree)entry.getValue()).getAttribute();
                    Iterator i$ = original.getSplitters().iterator();
                    while(i$.hasNext()) 
                    {
                        BSPTree splitter = (BSPTree)i$.next();
                        transformed.getSplitters().add((BSPTree)map.get(splitter));
                    }
                }
            }
        } while(true);
        return buildNew(tHyperplane, remainingRegion.buildNew(tTree));
    }

    private BSPTree recurseTransform(BSPTree node, Hyperplane transformed, Transform transform, Map map)
    {
        BSPTree transformedNode;
        if(node.getCut() == null)
        {
            transformedNode = new BSPTree(node.getAttribute());
        } else
        {
            BoundaryAttribute attribute = (BoundaryAttribute)node.getAttribute();
            if(attribute != null)
            {
                SubHyperplane tPO = attribute.getPlusOutside() != null ? transform.apply(attribute.getPlusOutside(), hyperplane, transformed) : null;
                SubHyperplane tPI = attribute.getPlusInside() != null ? transform.apply(attribute.getPlusInside(), hyperplane, transformed) : null;
                attribute = new BoundaryAttribute(tPO, tPI, new NodesSet());
            }
            transformedNode = new BSPTree(transform.apply(node.getCut(), hyperplane, transformed), recurseTransform(node.getPlus(), transformed, transform, map), recurseTransform(node.getMinus(), transformed, transform, map), attribute);
        }
        map.put(node, transformedNode);
        return transformedNode;
    }

    public abstract Side side(Hyperplane hyperplane1);

    public abstract SubHyperplane.SplitSubHyperplane split(Hyperplane hyperplane1);

    public boolean isEmpty()
    {
        return remainingRegion.isEmpty();
    }

    public volatile SubHyperplane reunite(SubHyperplane x0)
    {
        return reunite(x0);
    }

    public volatile SubHyperplane copySelf()
    {
        return copySelf();
    }

    private final Hyperplane hyperplane;
    private final Region remainingRegion;
}

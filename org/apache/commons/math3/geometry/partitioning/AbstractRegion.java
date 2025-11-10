// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractRegion.java

package org.apache.commons.math3.geometry.partitioning;

import java.util.*;
import org.apache.commons.math3.geometry.Point;
import org.apache.commons.math3.geometry.Vector;

// Referenced classes of package org.apache.commons.math3.geometry.partitioning:
//            BSPTree, SubHyperplane, RegionFactory, BoundaryProjector, 
//            BoundaryBuilder, BoundarySizeVisitor, InsideFinder, BoundaryAttribute, 
//            AbstractSubHyperplane, NodesSet, Region, Hyperplane, 
//            Side, BoundaryProjection, Transform, BSPTreeVisitor

public abstract class AbstractRegion
    implements Region
{

    protected AbstractRegion(double tolerance)
    {
        tree = new BSPTree(Boolean.TRUE);
        this.tolerance = tolerance;
    }

    protected AbstractRegion(BSPTree tree, double tolerance)
    {
        this.tree = tree;
        this.tolerance = tolerance;
    }

    protected AbstractRegion(Collection boundary, double tolerance)
    {
        this.tolerance = tolerance;
        if(boundary.size() == 0)
        {
            tree = new BSPTree(Boolean.TRUE);
        } else
        {
            TreeSet ordered = new TreeSet(new Comparator() {

                public int compare(SubHyperplane o1, SubHyperplane o2)
                {
                    double size1 = o1.getSize();
                    double size2 = o2.getSize();
                    return size2 >= size1 ? ((int) (o1 != o2 ? 1 : 0)) : -1;
                }

                public volatile int compare(Object x0, Object x1)
                {
                    return compare((SubHyperplane)x0, (SubHyperplane)x1);
                }

                final AbstractRegion this$0;

            
            {
                this$0 = AbstractRegion.this;
                super();
            }
            }
);
            ordered.addAll(boundary);
            tree = new BSPTree();
            insertCuts(tree, ordered);
            tree.visit(new BSPTreeVisitor() {

                public BSPTreeVisitor.Order visitOrder(BSPTree node)
                {
                    return BSPTreeVisitor.Order.PLUS_SUB_MINUS;
                }

                public void visitInternalNode(BSPTree bsptree)
                {
                }

                public void visitLeafNode(BSPTree node)
                {
                    if(node.getParent() == null || node == node.getParent().getMinus())
                        node.setAttribute(Boolean.TRUE);
                    else
                        node.setAttribute(Boolean.FALSE);
                }

                final AbstractRegion this$0;

            
            {
                this$0 = AbstractRegion.this;
                super();
            }
            }
);
        }
    }

    public AbstractRegion(Hyperplane hyperplanes[], double tolerance)
    {
        this.tolerance = tolerance;
        if(hyperplanes == null || hyperplanes.length == 0)
        {
            tree = new BSPTree(Boolean.FALSE);
        } else
        {
            tree = hyperplanes[0].wholeSpace().getTree(false);
            BSPTree node = tree;
            node.setAttribute(Boolean.TRUE);
            Hyperplane arr$[] = hyperplanes;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                Hyperplane hyperplane = arr$[i$];
                if(node.insertCut(hyperplane))
                {
                    node.setAttribute(null);
                    node.getPlus().setAttribute(Boolean.FALSE);
                    node = node.getMinus();
                    node.setAttribute(Boolean.TRUE);
                }
            }

        }
    }

    public abstract AbstractRegion buildNew(BSPTree bsptree);

    public double getTolerance()
    {
        return tolerance;
    }

    private void insertCuts(BSPTree node, Collection boundary)
    {
        Iterator iterator = boundary.iterator();
        Hyperplane inserted = null;
        do
        {
            if(inserted != null || !iterator.hasNext())
                break;
            inserted = ((SubHyperplane)iterator.next()).getHyperplane();
            if(!node.insertCut(inserted.copySelf()))
                inserted = null;
        } while(true);
        if(!iterator.hasNext())
            return;
        ArrayList plusList = new ArrayList();
        ArrayList minusList = new ArrayList();
        do
            if(iterator.hasNext())
            {
                SubHyperplane other = (SubHyperplane)iterator.next();
                static class _cls3
                {

                    static final int $SwitchMap$org$apache$commons$math3$geometry$partitioning$Side[];

                    static 
                    {
                        $SwitchMap$org$apache$commons$math3$geometry$partitioning$Side = new int[Side.values().length];
                        try
                        {
                            $SwitchMap$org$apache$commons$math3$geometry$partitioning$Side[Side.PLUS.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError ex) { }
                        try
                        {
                            $SwitchMap$org$apache$commons$math3$geometry$partitioning$Side[Side.MINUS.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError ex) { }
                        try
                        {
                            $SwitchMap$org$apache$commons$math3$geometry$partitioning$Side[Side.BOTH.ordinal()] = 3;
                        }
                        catch(NoSuchFieldError ex) { }
                    }
                }

                switch(_cls3..SwitchMap.org.apache.commons.math3.geometry.partitioning.Side[other.side(inserted).ordinal()])
                {
                case 1: // '\001'
                    plusList.add(other);
                    break;

                case 2: // '\002'
                    minusList.add(other);
                    break;

                case 3: // '\003'
                    SubHyperplane.SplitSubHyperplane split = other.split(inserted);
                    plusList.add(split.getPlus());
                    minusList.add(split.getMinus());
                    break;
                }
            } else
            {
                insertCuts(node.getPlus(), ((Collection) (plusList)));
                insertCuts(node.getMinus(), ((Collection) (minusList)));
                return;
            }
        while(true);
    }

    public AbstractRegion copySelf()
    {
        return buildNew(tree.copySelf());
    }

    public boolean isEmpty()
    {
        return isEmpty(tree);
    }

    public boolean isEmpty(BSPTree node)
    {
        if(node.getCut() == null)
            return !((Boolean)node.getAttribute()).booleanValue();
        else
            return isEmpty(node.getMinus()) && isEmpty(node.getPlus());
    }

    public boolean isFull()
    {
        return isFull(tree);
    }

    public boolean isFull(BSPTree node)
    {
        if(node.getCut() == null)
            return ((Boolean)node.getAttribute()).booleanValue();
        else
            return isFull(node.getMinus()) && isFull(node.getPlus());
    }

    public boolean contains(Region region)
    {
        return (new RegionFactory()).difference(region, this).isEmpty();
    }

    public BoundaryProjection projectToBoundary(Point point)
    {
        BoundaryProjector projector = new BoundaryProjector(point);
        getTree(true).visit(projector);
        return projector.getProjection();
    }

    public Region.Location checkPoint(Vector point)
    {
        return checkPoint(((Point) (point)));
    }

    public Region.Location checkPoint(Point point)
    {
        return checkPoint(tree, point);
    }

    protected Region.Location checkPoint(BSPTree node, Vector point)
    {
        return checkPoint(node, ((Point) (point)));
    }

    protected Region.Location checkPoint(BSPTree node, Point point)
    {
        BSPTree cell = node.getCell(point, tolerance);
        if(cell.getCut() == null)
        {
            return ((Boolean)cell.getAttribute()).booleanValue() ? Region.Location.INSIDE : Region.Location.OUTSIDE;
        } else
        {
            Region.Location minusCode = checkPoint(cell.getMinus(), point);
            Region.Location plusCode = checkPoint(cell.getPlus(), point);
            return minusCode != plusCode ? Region.Location.BOUNDARY : minusCode;
        }
    }

    public BSPTree getTree(boolean includeBoundaryAttributes)
    {
        if(includeBoundaryAttributes && tree.getCut() != null && tree.getAttribute() == null)
            tree.visit(new BoundaryBuilder());
        return tree;
    }

    public double getBoundarySize()
    {
        BoundarySizeVisitor visitor = new BoundarySizeVisitor();
        getTree(true).visit(visitor);
        return visitor.getSize();
    }

    public double getSize()
    {
        if(barycenter == null)
            computeGeometricalProperties();
        return size;
    }

    protected void setSize(double size)
    {
        this.size = size;
    }

    public Point getBarycenter()
    {
        if(barycenter == null)
            computeGeometricalProperties();
        return barycenter;
    }

    protected void setBarycenter(Vector barycenter)
    {
        setBarycenter(((Point) (barycenter)));
    }

    protected void setBarycenter(Point barycenter)
    {
        this.barycenter = barycenter;
    }

    protected abstract void computeGeometricalProperties();

    public Side side(Hyperplane hyperplane)
    {
        InsideFinder finder = new InsideFinder(this);
        finder.recurseSides(tree, hyperplane.wholeHyperplane());
        return finder.plusFound() ? finder.minusFound() ? Side.BOTH : Side.PLUS : finder.minusFound() ? Side.MINUS : Side.HYPER;
    }

    public SubHyperplane intersection(SubHyperplane sub)
    {
        return recurseIntersection(tree, sub);
    }

    private SubHyperplane recurseIntersection(BSPTree node, SubHyperplane sub)
    {
        if(node.getCut() == null)
            return ((Boolean)node.getAttribute()).booleanValue() ? sub.copySelf() : null;
        Hyperplane hyperplane = node.getCut().getHyperplane();
        switch(_cls3..SwitchMap.org.apache.commons.math3.geometry.partitioning.Side[sub.side(hyperplane).ordinal()])
        {
        case 1: // '\001'
            return recurseIntersection(node.getPlus(), sub);

        case 2: // '\002'
            return recurseIntersection(node.getMinus(), sub);

        case 3: // '\003'
            SubHyperplane.SplitSubHyperplane split = sub.split(hyperplane);
            SubHyperplane plus = recurseIntersection(node.getPlus(), split.getPlus());
            SubHyperplane minus = recurseIntersection(node.getMinus(), split.getMinus());
            if(plus == null)
                return minus;
            if(minus == null)
                return plus;
            else
                return plus.reunite(minus);
        }
        return recurseIntersection(node.getPlus(), recurseIntersection(node.getMinus(), sub));
    }

    public AbstractRegion applyTransform(Transform transform)
    {
        Map map = new HashMap();
        BSPTree transformedTree = recurseTransform(getTree(false), transform, map);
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
        return buildNew(transformedTree);
    }

    private BSPTree recurseTransform(BSPTree node, Transform transform, Map map)
    {
        BSPTree transformedNode;
        if(node.getCut() == null)
        {
            transformedNode = new BSPTree(node.getAttribute());
        } else
        {
            SubHyperplane sub = node.getCut();
            SubHyperplane tSub = ((AbstractSubHyperplane)sub).applyTransform(transform);
            BoundaryAttribute attribute = (BoundaryAttribute)node.getAttribute();
            if(attribute != null)
            {
                SubHyperplane tPO = attribute.getPlusOutside() != null ? ((SubHyperplane) (((AbstractSubHyperplane)attribute.getPlusOutside()).applyTransform(transform))) : null;
                SubHyperplane tPI = attribute.getPlusInside() != null ? ((SubHyperplane) (((AbstractSubHyperplane)attribute.getPlusInside()).applyTransform(transform))) : null;
                attribute = new BoundaryAttribute(tPO, tPI, new NodesSet());
            }
            transformedNode = new BSPTree(tSub, recurseTransform(node.getPlus(), transform, map), recurseTransform(node.getMinus(), transform, map), attribute);
        }
        map.put(node, transformedNode);
        return transformedNode;
    }

    public volatile Region copySelf()
    {
        return copySelf();
    }

    public volatile Region buildNew(BSPTree x0)
    {
        return buildNew(x0);
    }

    private BSPTree tree;
    private final double tolerance;
    private double size;
    private Point barycenter;
}

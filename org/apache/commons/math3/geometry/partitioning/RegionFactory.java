// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegionFactory.java

package org.apache.commons.math3.geometry.partitioning;

import java.util.*;

// Referenced classes of package org.apache.commons.math3.geometry.partitioning:
//            BSPTree, BoundaryAttribute, NodesSet, Hyperplane, 
//            Region, SubHyperplane, BSPTreeVisitor

public class RegionFactory
{
    private class VanishingToLeaf
        implements BSPTree.VanishingCutHandler
    {

        public BSPTree fixNode(BSPTree node)
        {
            if(node.getPlus().getAttribute().equals(node.getMinus().getAttribute()))
                return new BSPTree(node.getPlus().getAttribute());
            else
                return new BSPTree(Boolean.valueOf(inside));
        }

        private final boolean inside;
        final RegionFactory this$0;

        public VanishingToLeaf(boolean inside)
        {
            this$0 = RegionFactory.this;
            super();
            this.inside = inside;
        }
    }

    private class NodesCleaner
        implements BSPTreeVisitor
    {

        public BSPTreeVisitor.Order visitOrder(BSPTree node)
        {
            return BSPTreeVisitor.Order.PLUS_SUB_MINUS;
        }

        public void visitInternalNode(BSPTree node)
        {
            node.setAttribute(null);
        }

        public void visitLeafNode(BSPTree bsptree)
        {
        }

        final RegionFactory this$0;

        private NodesCleaner()
        {
            this$0 = RegionFactory.this;
            super();
        }

    }

    private class DifferenceMerger
        implements BSPTree.LeafMerger, BSPTree.VanishingCutHandler
    {

        public BSPTree merge(BSPTree leaf, BSPTree tree, BSPTree parentTree, boolean isPlusChild, boolean leafFromInstance)
        {
            if(((Boolean)leaf.getAttribute()).booleanValue())
            {
                BSPTree argTree = recurseComplement(leafFromInstance ? tree : leaf);
                argTree.insertInTree(parentTree, isPlusChild, this);
                return argTree;
            } else
            {
                BSPTree instanceTree = leafFromInstance ? leaf : tree;
                instanceTree.insertInTree(parentTree, isPlusChild, this);
                return instanceTree;
            }
        }

        public BSPTree fixNode(BSPTree node)
        {
            BSPTree cell = node.pruneAroundConvexCell(Boolean.TRUE, Boolean.FALSE, null);
            Region r = region1.buildNew(cell);
            org.apache.commons.math3.geometry.Point p = r.getBarycenter();
            return new BSPTree(Boolean.valueOf(region1.checkPoint(p) == Region.Location.INSIDE && region2.checkPoint(p) == Region.Location.OUTSIDE));
        }

        private final Region region1;
        private final Region region2;
        final RegionFactory this$0;

        public DifferenceMerger(Region region1, Region region2)
        {
            this$0 = RegionFactory.this;
            super();
            this.region1 = region1.copySelf();
            this.region2 = region2.copySelf();
        }
    }

    private class XorMerger
        implements BSPTree.LeafMerger
    {

        public BSPTree merge(BSPTree leaf, BSPTree tree, BSPTree parentTree, boolean isPlusChild, boolean leafFromInstance)
        {
            BSPTree t = tree;
            if(((Boolean)leaf.getAttribute()).booleanValue())
                t = recurseComplement(t);
            t.insertInTree(parentTree, isPlusChild, new VanishingToLeaf(true));
            return t;
        }

        final RegionFactory this$0;

        private XorMerger()
        {
            this$0 = RegionFactory.this;
            super();
        }

    }

    private class IntersectionMerger
        implements BSPTree.LeafMerger
    {

        public BSPTree merge(BSPTree leaf, BSPTree tree, BSPTree parentTree, boolean isPlusChild, boolean leafFromInstance)
        {
            if(((Boolean)leaf.getAttribute()).booleanValue())
            {
                tree.insertInTree(parentTree, isPlusChild, new VanishingToLeaf(true));
                return tree;
            } else
            {
                leaf.insertInTree(parentTree, isPlusChild, new VanishingToLeaf(false));
                return leaf;
            }
        }

        final RegionFactory this$0;

        private IntersectionMerger()
        {
            this$0 = RegionFactory.this;
            super();
        }

    }

    private class UnionMerger
        implements BSPTree.LeafMerger
    {

        public BSPTree merge(BSPTree leaf, BSPTree tree, BSPTree parentTree, boolean isPlusChild, boolean leafFromInstance)
        {
            if(((Boolean)leaf.getAttribute()).booleanValue())
            {
                leaf.insertInTree(parentTree, isPlusChild, new VanishingToLeaf(true));
                return leaf;
            } else
            {
                tree.insertInTree(parentTree, isPlusChild, new VanishingToLeaf(false));
                return tree;
            }
        }

        final RegionFactory this$0;

        private UnionMerger()
        {
            this$0 = RegionFactory.this;
            super();
        }

    }


    public RegionFactory()
    {
    }

    public transient Region buildConvex(Hyperplane hyperplanes[])
    {
        if(hyperplanes == null || hyperplanes.length == 0)
            return null;
        Region region = hyperplanes[0].wholeSpace();
        BSPTree node = region.getTree(false);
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

        return region;
    }

    public Region union(Region region1, Region region2)
    {
        BSPTree tree = region1.getTree(false).merge(region2.getTree(false), new UnionMerger());
        tree.visit(nodeCleaner);
        return region1.buildNew(tree);
    }

    public Region intersection(Region region1, Region region2)
    {
        BSPTree tree = region1.getTree(false).merge(region2.getTree(false), new IntersectionMerger());
        tree.visit(nodeCleaner);
        return region1.buildNew(tree);
    }

    public Region xor(Region region1, Region region2)
    {
        BSPTree tree = region1.getTree(false).merge(region2.getTree(false), new XorMerger());
        tree.visit(nodeCleaner);
        return region1.buildNew(tree);
    }

    public Region difference(Region region1, Region region2)
    {
        BSPTree tree = region1.getTree(false).merge(region2.getTree(false), new DifferenceMerger(region1, region2));
        tree.visit(nodeCleaner);
        return region1.buildNew(tree);
    }

    public Region getComplement(Region region)
    {
        return region.buildNew(recurseComplement(region.getTree(false)));
    }

    private BSPTree recurseComplement(BSPTree node)
    {
        Map map = new HashMap();
        BSPTree transformedTree = recurseComplement(node, map);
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
        return transformedTree;
    }

    private BSPTree recurseComplement(BSPTree node, Map map)
    {
        BSPTree transformedNode;
        if(node.getCut() == null)
        {
            transformedNode = new BSPTree(((Boolean)node.getAttribute()).booleanValue() ? ((Object) (Boolean.FALSE)) : ((Object) (Boolean.TRUE)));
        } else
        {
            BoundaryAttribute attribute = (BoundaryAttribute)node.getAttribute();
            if(attribute != null)
            {
                SubHyperplane plusOutside = attribute.getPlusInside() != null ? attribute.getPlusInside().copySelf() : null;
                SubHyperplane plusInside = attribute.getPlusOutside() != null ? attribute.getPlusOutside().copySelf() : null;
                attribute = new BoundaryAttribute(plusOutside, plusInside, new NodesSet());
            }
            transformedNode = new BSPTree(node.getCut().copySelf(), recurseComplement(node.getPlus(), map), recurseComplement(node.getMinus(), map), attribute);
        }
        map.put(node, transformedNode);
        return transformedNode;
    }

    private final NodesCleaner nodeCleaner = new NodesCleaner();

}

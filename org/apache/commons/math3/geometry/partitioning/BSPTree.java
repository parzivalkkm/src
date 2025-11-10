// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BSPTree.java

package org.apache.commons.math3.geometry.partitioning;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math3.exception.MathIllegalStateException;
import org.apache.commons.math3.exception.MathInternalError;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.geometry.Point;
import org.apache.commons.math3.geometry.Vector;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.geometry.partitioning:
//            Hyperplane, SubHyperplane, BSPTreeVisitor, Side

public class BSPTree
{
    public static interface VanishingCutHandler
    {

        public abstract BSPTree fixNode(BSPTree bsptree);
    }

    public static interface LeafMerger
    {

        public abstract BSPTree merge(BSPTree bsptree, BSPTree bsptree1, BSPTree bsptree2, boolean flag, boolean flag1);
    }


    public BSPTree()
    {
        cut = null;
        plus = null;
        minus = null;
        parent = null;
        attribute = null;
    }

    public BSPTree(Object attribute)
    {
        cut = null;
        plus = null;
        minus = null;
        parent = null;
        this.attribute = attribute;
    }

    public BSPTree(SubHyperplane cut, BSPTree plus, BSPTree minus, Object attribute)
    {
        this.cut = cut;
        this.plus = plus;
        this.minus = minus;
        parent = null;
        this.attribute = attribute;
        plus.parent = this;
        minus.parent = this;
    }

    public boolean insertCut(Hyperplane hyperplane)
    {
        if(cut != null)
        {
            plus.parent = null;
            minus.parent = null;
        }
        SubHyperplane chopped = fitToCell(hyperplane.wholeHyperplane());
        if(chopped == null || chopped.isEmpty())
        {
            cut = null;
            plus = null;
            minus = null;
            return false;
        } else
        {
            cut = chopped;
            plus = new BSPTree();
            plus.parent = this;
            minus = new BSPTree();
            minus.parent = this;
            return true;
        }
    }

    public BSPTree copySelf()
    {
        if(cut == null)
            return new BSPTree(attribute);
        else
            return new BSPTree(cut.copySelf(), plus.copySelf(), minus.copySelf(), attribute);
    }

    public SubHyperplane getCut()
    {
        return cut;
    }

    public BSPTree getPlus()
    {
        return plus;
    }

    public BSPTree getMinus()
    {
        return minus;
    }

    public BSPTree getParent()
    {
        return parent;
    }

    public void setAttribute(Object attribute)
    {
        this.attribute = attribute;
    }

    public Object getAttribute()
    {
        return attribute;
    }

    public void visit(BSPTreeVisitor visitor)
    {
        static class _cls2
        {

            static final int $SwitchMap$org$apache$commons$math3$geometry$partitioning$BSPTreeVisitor$Order[];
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
                $SwitchMap$org$apache$commons$math3$geometry$partitioning$BSPTreeVisitor$Order = new int[BSPTreeVisitor.Order.values().length];
                try
                {
                    $SwitchMap$org$apache$commons$math3$geometry$partitioning$BSPTreeVisitor$Order[BSPTreeVisitor.Order.PLUS_MINUS_SUB.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$geometry$partitioning$BSPTreeVisitor$Order[BSPTreeVisitor.Order.PLUS_SUB_MINUS.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$geometry$partitioning$BSPTreeVisitor$Order[BSPTreeVisitor.Order.MINUS_PLUS_SUB.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$geometry$partitioning$BSPTreeVisitor$Order[BSPTreeVisitor.Order.MINUS_SUB_PLUS.ordinal()] = 4;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$geometry$partitioning$BSPTreeVisitor$Order[BSPTreeVisitor.Order.SUB_PLUS_MINUS.ordinal()] = 5;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$geometry$partitioning$BSPTreeVisitor$Order[BSPTreeVisitor.Order.SUB_MINUS_PLUS.ordinal()] = 6;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        if(cut == null)
            visitor.visitLeafNode(this);
        else
            switch(_cls2..SwitchMap.org.apache.commons.math3.geometry.partitioning.BSPTreeVisitor.Order[visitor.visitOrder(this).ordinal()])
            {
            case 1: // '\001'
                plus.visit(visitor);
                minus.visit(visitor);
                visitor.visitInternalNode(this);
                break;

            case 2: // '\002'
                plus.visit(visitor);
                visitor.visitInternalNode(this);
                minus.visit(visitor);
                break;

            case 3: // '\003'
                minus.visit(visitor);
                plus.visit(visitor);
                visitor.visitInternalNode(this);
                break;

            case 4: // '\004'
                minus.visit(visitor);
                visitor.visitInternalNode(this);
                plus.visit(visitor);
                break;

            case 5: // '\005'
                visitor.visitInternalNode(this);
                plus.visit(visitor);
                minus.visit(visitor);
                break;

            case 6: // '\006'
                visitor.visitInternalNode(this);
                minus.visit(visitor);
                plus.visit(visitor);
                break;

            default:
                throw new MathInternalError();
            }
    }

    private SubHyperplane fitToCell(SubHyperplane sub)
    {
        SubHyperplane s = sub;
        for(BSPTree tree = this; tree.parent != null && s != null; tree = tree.parent)
            if(tree == tree.parent.plus)
                s = s.split(tree.parent.cut.getHyperplane()).getPlus();
            else
                s = s.split(tree.parent.cut.getHyperplane()).getMinus();

        return s;
    }

    /**
     * @deprecated Method getCell is deprecated
     */

    public BSPTree getCell(Vector point)
    {
        return getCell(((Point) (point)), 1E-010D);
    }

    public BSPTree getCell(Point point, double tolerance)
    {
        if(cut == null)
            return this;
        double offset = cut.getHyperplane().getOffset(point);
        if(FastMath.abs(offset) < tolerance)
            return this;
        if(offset <= 0.0D)
            return minus.getCell(point, tolerance);
        else
            return plus.getCell(point, tolerance);
    }

    public List getCloseCuts(Point point, double maxOffset)
    {
        List close = new ArrayList();
        recurseCloseCuts(point, maxOffset, close);
        return close;
    }

    private void recurseCloseCuts(Point point, double maxOffset, List close)
    {
        if(cut != null)
        {
            double offset = cut.getHyperplane().getOffset(point);
            if(offset < -maxOffset)
                minus.recurseCloseCuts(point, maxOffset, close);
            else
            if(offset > maxOffset)
            {
                plus.recurseCloseCuts(point, maxOffset, close);
            } else
            {
                close.add(this);
                minus.recurseCloseCuts(point, maxOffset, close);
                plus.recurseCloseCuts(point, maxOffset, close);
            }
        }
    }

    private void condense()
    {
        if(cut != null && plus.cut == null && minus.cut == null && (plus.attribute == null && minus.attribute == null || plus.attribute != null && plus.attribute.equals(minus.attribute)))
        {
            attribute = plus.attribute != null ? plus.attribute : minus.attribute;
            cut = null;
            plus = null;
            minus = null;
        }
    }

    public BSPTree merge(BSPTree tree, LeafMerger leafMerger)
    {
        return merge(tree, leafMerger, null, false);
    }

    private BSPTree merge(BSPTree tree, LeafMerger leafMerger, BSPTree parentTree, boolean isPlusChild)
    {
        if(cut == null)
            return leafMerger.merge(this, tree, parentTree, isPlusChild, true);
        if(tree.cut == null)
            return leafMerger.merge(tree, this, parentTree, isPlusChild, false);
        BSPTree merged = tree.split(cut);
        if(parentTree != null)
        {
            merged.parent = parentTree;
            if(isPlusChild)
                parentTree.plus = merged;
            else
                parentTree.minus = merged;
        }
        plus.merge(merged.plus, leafMerger, merged, true);
        minus.merge(merged.minus, leafMerger, merged, false);
        merged.condense();
        if(merged.cut != null)
            merged.cut = merged.fitToCell(merged.cut.getHyperplane().wholeHyperplane());
        return merged;
    }

    public BSPTree split(SubHyperplane sub)
    {
        if(cut == null)
            return new BSPTree(sub, copySelf(), new BSPTree(attribute), null);
        Hyperplane cHyperplane = cut.getHyperplane();
        Hyperplane sHyperplane = sub.getHyperplane();
        switch(_cls2..SwitchMap.org.apache.commons.math3.geometry.partitioning.Side[sub.side(cHyperplane).ordinal()])
        {
        case 1: // '\001'
        {
            BSPTree split = plus.split(sub);
            if(cut.side(sHyperplane) == Side.PLUS)
            {
                split.plus = new BSPTree(cut.copySelf(), split.plus, minus.copySelf(), attribute);
                split.plus.condense();
                split.plus.parent = split;
            } else
            {
                split.minus = new BSPTree(cut.copySelf(), split.minus, minus.copySelf(), attribute);
                split.minus.condense();
                split.minus.parent = split;
            }
            return split;
        }

        case 2: // '\002'
        {
            BSPTree split = minus.split(sub);
            if(cut.side(sHyperplane) == Side.PLUS)
            {
                split.plus = new BSPTree(cut.copySelf(), plus.copySelf(), split.plus, attribute);
                split.plus.condense();
                split.plus.parent = split;
            } else
            {
                split.minus = new BSPTree(cut.copySelf(), plus.copySelf(), split.minus, attribute);
                split.minus.condense();
                split.minus.parent = split;
            }
            return split;
        }

        case 3: // '\003'
        {
            SubHyperplane.SplitSubHyperplane cutParts = cut.split(sHyperplane);
            SubHyperplane.SplitSubHyperplane subParts = sub.split(cHyperplane);
            BSPTree split = new BSPTree(sub, plus.split(subParts.getPlus()), minus.split(subParts.getMinus()), null);
            split.plus.cut = cutParts.getPlus();
            split.minus.cut = cutParts.getMinus();
            BSPTree tmp = split.plus.minus;
            split.plus.minus = split.minus.plus;
            split.plus.minus.parent = split.plus;
            split.minus.plus = tmp;
            split.minus.plus.parent = split.minus;
            split.plus.condense();
            split.minus.condense();
            return split;
        }
        }
        return cHyperplane.sameOrientationAs(sHyperplane) ? new BSPTree(sub, plus.copySelf(), minus.copySelf(), attribute) : new BSPTree(sub, minus.copySelf(), plus.copySelf(), attribute);
    }

    /**
     * @deprecated Method insertInTree is deprecated
     */

    public void insertInTree(BSPTree parentTree, boolean isPlusChild)
    {
        insertInTree(parentTree, isPlusChild, new VanishingCutHandler() {

            public BSPTree fixNode(BSPTree node)
            {
                throw new MathIllegalStateException(LocalizedFormats.NULL_NOT_ALLOWED, new Object[0]);
            }

            final BSPTree this$0;

            
            {
                this$0 = BSPTree.this;
                super();
            }
        }
);
    }

    public void insertInTree(BSPTree parentTree, boolean isPlusChild, VanishingCutHandler vanishingHandler)
    {
        parent = parentTree;
        if(parentTree != null)
            if(isPlusChild)
                parentTree.plus = this;
            else
                parentTree.minus = this;
        if(cut != null)
        {
            for(BSPTree tree = this; tree.parent != null; tree = tree.parent)
            {
                Hyperplane hyperplane = tree.parent.cut.getHyperplane();
                if(tree == tree.parent.plus)
                {
                    cut = cut.split(hyperplane).getPlus();
                    plus.chopOffMinus(hyperplane, vanishingHandler);
                    minus.chopOffMinus(hyperplane, vanishingHandler);
                } else
                {
                    cut = cut.split(hyperplane).getMinus();
                    plus.chopOffPlus(hyperplane, vanishingHandler);
                    minus.chopOffPlus(hyperplane, vanishingHandler);
                }
                if(cut == null)
                {
                    BSPTree fixed = vanishingHandler.fixNode(this);
                    cut = fixed.cut;
                    plus = fixed.plus;
                    minus = fixed.minus;
                    attribute = fixed.attribute;
                }
            }

            condense();
        }
    }

    public BSPTree pruneAroundConvexCell(Object cellAttribute, Object otherLeafsAttributes, Object internalAttributes)
    {
        BSPTree tree = new BSPTree(cellAttribute);
        for(BSPTree current = this; current.parent != null; current = current.parent)
        {
            SubHyperplane parentCut = current.parent.cut.copySelf();
            BSPTree sibling = new BSPTree(otherLeafsAttributes);
            if(current == current.parent.plus)
                tree = new BSPTree(parentCut, tree, sibling, internalAttributes);
            else
                tree = new BSPTree(parentCut, sibling, tree, internalAttributes);
        }

        return tree;
    }

    private void chopOffMinus(Hyperplane hyperplane, VanishingCutHandler vanishingHandler)
    {
        if(cut != null)
        {
            cut = cut.split(hyperplane).getPlus();
            plus.chopOffMinus(hyperplane, vanishingHandler);
            minus.chopOffMinus(hyperplane, vanishingHandler);
            if(cut == null)
            {
                BSPTree fixed = vanishingHandler.fixNode(this);
                cut = fixed.cut;
                plus = fixed.plus;
                minus = fixed.minus;
                attribute = fixed.attribute;
            }
        }
    }

    private void chopOffPlus(Hyperplane hyperplane, VanishingCutHandler vanishingHandler)
    {
        if(cut != null)
        {
            cut = cut.split(hyperplane).getMinus();
            plus.chopOffPlus(hyperplane, vanishingHandler);
            minus.chopOffPlus(hyperplane, vanishingHandler);
            if(cut == null)
            {
                BSPTree fixed = vanishingHandler.fixNode(this);
                cut = fixed.cut;
                plus = fixed.plus;
                minus = fixed.minus;
                attribute = fixed.attribute;
            }
        }
    }

    private SubHyperplane cut;
    private BSPTree plus;
    private BSPTree minus;
    private BSPTree parent;
    private Object attribute;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Dot.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            AbstractDot, ASTNode, Expr, Access, 
//            TypeAccess, PackageAccess

public class Dot extends AbstractDot
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public Dot clone()
        throws CloneNotSupportedException
    {
        Dot node = (Dot)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public Dot copy()
    {
        try
        {
            Dot node = clone();
            node.parent = null;
            if(children != null)
                node.children = (ASTNode[])(ASTNode[])children.clone();
            return node;
        }
        catch(CloneNotSupportedException e)
        {
            throw new Error((new StringBuilder()).append("Error: clone not supported for ").append(getClass().getName()).toString());
        }
    }

    public Dot fullCopy()
    {
        Dot tree = copy();
        if(children != null)
        {
            for(int i = 0; i < children.length; i++)
            {
                ASTNode child = children[i];
                if(child != null)
                {
                    child = child.fullCopy();
                    tree.setChild(child, i);
                }
            }

        }
        return tree;
    }

    public Dot lastDot()
    {
        Dot node;
        for(node = this; node.getRightNoTransform() instanceof Dot; node = (Dot)node.getRightNoTransform());
        return node;
    }

    public Dot qualifiesAccess(Access access)
    {
        Dot lastDot = lastDot();
        Expr l = lastDot.getRightNoTransform();
        Dot dot = new Dot(lastDot.getRightNoTransform(), access);
        dot.setStart(l.getStart());
        dot.setEnd(access.getEnd());
        lastDot.setRight(dot);
        return this;
    }

    private Access qualifyTailWith(Access expr)
    {
        if(getRight() instanceof AbstractDot)
        {
            AbstractDot dot = (AbstractDot)getRight();
            return expr.qualifiesAccess(dot.getRight());
        } else
        {
            return expr;
        }
    }

    public Access extractLast()
    {
        return lastDot().getRightNoTransform();
    }

    public void replaceLast(Access access)
    {
        lastDot().setRight(access);
    }

    public Dot()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public Dot(Expr p0, Access p1)
    {
        setChild(p0, 0);
        setChild(p1, 1);
    }

    protected int numChildren()
    {
        return 2;
    }

    public boolean mayHaveRewrite()
    {
        return true;
    }

    public void setLeft(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getLeft()
    {
        return (Expr)getChild(0);
    }

    public Expr getLeftNoTransform()
    {
        return (Expr)getChildNoTransform(0);
    }

    public void setRight(Access node)
    {
        setChild(node, 1);
    }

    public Access getRight()
    {
        return (Access)getChild(1);
    }

    public Access getRightNoTransform()
    {
        return (Access)getChildNoTransform(1);
    }

    public ASTNode rewriteTo()
    {
        if(!duringSyntacticClassification() && leftSide().isPackageAccess() && rightSide().isPackageAccess())
        {
            state().duringNameResolution++;
            ASTNode result = rewriteRule0();
            state().duringNameResolution--;
            return result;
        }
        if(!duringSyntacticClassification() && leftSide().isPackageAccess() && !((Access)leftSide()).hasPrevExpr() && (rightSide() instanceof TypeAccess))
        {
            state().duringNameResolution++;
            ASTNode result = rewriteRule1();
            state().duringNameResolution--;
            return result;
        } else
        {
            return super.rewriteTo();
        }
    }

    private Access rewriteRule0()
    {
        PackageAccess left = (PackageAccess)leftSide();
        PackageAccess right = (PackageAccess)rightSide();
        left.setPackage((new StringBuilder()).append(left.getPackage()).append(".").append(right.getPackage()).toString());
        left.setEnd(right.end());
        return qualifyTailWith(left);
    }

    private Access rewriteRule1()
    {
        PackageAccess left = (PackageAccess)leftSide();
        TypeAccess right = (TypeAccess)rightSide();
        right.setPackage(left.getPackage());
        right.setStart(left.start());
        return qualifyTailWith(right);
    }

    public volatile AbstractDot fullCopy()
    {
        return fullCopy();
    }

    public volatile AbstractDot copy()
    {
        return copy();
    }

    public volatile AbstractDot clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Access clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Expr clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile ASTNode fullCopy()
    {
        return fullCopy();
    }

    public volatile ASTNode copy()
    {
        return copy();
    }

    public volatile ASTNode clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Symbol clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }
}

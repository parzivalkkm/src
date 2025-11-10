// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AssignMinusExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            AssignAdditiveExpr, ASTNode, Expr, TypeDecl, 
//            Body, AssignExpr

public class AssignMinusExpr extends AssignAdditiveExpr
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

    public AssignMinusExpr clone()
        throws CloneNotSupportedException
    {
        AssignMinusExpr node = (AssignMinusExpr)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public AssignMinusExpr copy()
    {
        try
        {
            AssignMinusExpr node = clone();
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

    public AssignMinusExpr fullCopy()
    {
        AssignMinusExpr tree = copy();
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

    public void typeCheck()
    {
        if(sourceType().isBoolean() || getDest().type().isBoolean())
            error("Operator - does not operate on boolean types");
        super.typeCheck();
    }

    public Value createAssignOp(Body b, Value fst, Value snd)
    {
        return b.newSubExpr(asImmediate(b, fst), asImmediate(b, snd), this);
    }

    public AssignMinusExpr()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public AssignMinusExpr(Expr p0, Expr p1)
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
        return false;
    }

    public void setDest(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getDest()
    {
        return (Expr)getChild(0);
    }

    public Expr getDestNoTransform()
    {
        return (Expr)getChildNoTransform(0);
    }

    public void setSource(Expr node)
    {
        setChild(node, 1);
    }

    public Expr getSource()
    {
        return (Expr)getChild(1);
    }

    public Expr getSourceNoTransform()
    {
        return (Expr)getChildNoTransform(1);
    }

    public String printOp()
    {
        ASTNode.State state = state();
        return " -= ";
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile AssignAdditiveExpr clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile AssignExpr clone()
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

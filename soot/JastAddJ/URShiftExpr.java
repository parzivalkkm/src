// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   URShiftExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            ShiftExpr, ASTNode, Expr, Body, 
//            TypeDecl, Constant, Binary

public class URShiftExpr extends ShiftExpr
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

    public URShiftExpr clone()
        throws CloneNotSupportedException
    {
        URShiftExpr node = (URShiftExpr)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public URShiftExpr copy()
    {
        try
        {
            URShiftExpr node = clone();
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

    public URShiftExpr fullCopy()
    {
        URShiftExpr tree = copy();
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

    public Value eval(Body b)
    {
        return emitShiftExpr(b);
    }

    public Value emitOperation(Body b, Value left, Value right)
    {
        return asLocal(b, b.newUshrExpr(asImmediate(b, left), asImmediate(b, right), this));
    }

    public URShiftExpr()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public URShiftExpr(Expr p0, Expr p1)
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

    public void setLeftOperand(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getLeftOperand()
    {
        return (Expr)getChild(0);
    }

    public Expr getLeftOperandNoTransform()
    {
        return (Expr)getChildNoTransform(0);
    }

    public void setRightOperand(Expr node)
    {
        setChild(node, 1);
    }

    public Expr getRightOperand()
    {
        return (Expr)getChild(1);
    }

    public Expr getRightOperandNoTransform()
    {
        return (Expr)getChildNoTransform(1);
    }

    public Constant constant()
    {
        ASTNode.State state = state();
        return type().urshift(getLeftOperand().constant(), getRightOperand().constant());
    }

    public String printOp()
    {
        ASTNode.State state = state();
        return " >>> ";
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile ShiftExpr clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Binary clone()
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

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AssignSimpleExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            AssignExpr, ASTNode, Expr, TypeDecl, 
//            Body

public class AssignSimpleExpr extends AssignExpr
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

    public AssignSimpleExpr clone()
        throws CloneNotSupportedException
    {
        AssignSimpleExpr node = (AssignSimpleExpr)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public AssignSimpleExpr copy()
    {
        try
        {
            AssignSimpleExpr node = clone();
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

    public AssignSimpleExpr fullCopy()
    {
        AssignSimpleExpr tree = copy();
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
        if(!getDest().isVariable())
            error("left hand side is not a variable");
        else
        if(!sourceType().assignConversionTo(getDest().type(), getSource()) && !sourceType().isUnknown())
            error((new StringBuilder()).append("can not assign ").append(getDest()).append(" of type ").append(getDest().type().typeName()).append(" a value of type ").append(sourceType().typeName()).toString());
    }

    public Value eval(Body b)
    {
        Value lvalue = getDest().eval(b);
        Value rvalue = asRValue(b, getSource().type().emitCastTo(b, getSource(), getDest().type()));
        return getDest().emitStore(b, lvalue, asImmediate(b, rvalue), this);
    }

    public void checkWarnings()
    {
        if(!withinSuppressWarnings("unchecked"))
            checkUncheckedConversion(getSource().type(), getDest().type());
    }

    public AssignSimpleExpr()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public AssignSimpleExpr(Expr p0, Expr p1)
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
        return " = ";
    }

    public TypeDecl sourceType()
    {
        ASTNode.State state = state();
        return getSource().type();
    }

    public boolean withinSuppressWarnings(String s)
    {
        ASTNode.State state = state();
        boolean withinSuppressWarnings_String_value = getParent().Define_boolean_withinSuppressWarnings(this, null, s);
        return withinSuppressWarnings_String_value;
    }

    public boolean Define_boolean_isDest(ASTNode caller, ASTNode child)
    {
        if(caller == getDestNoTransform())
            return true;
        else
            return super.Define_boolean_isDest(caller, child);
    }

    public boolean Define_boolean_isSource(ASTNode caller, ASTNode child)
    {
        if(caller == getDestNoTransform())
            return false;
        else
            return super.Define_boolean_isSource(caller, child);
    }

    public TypeDecl Define_TypeDecl_assignConvertedType(ASTNode caller, ASTNode child)
    {
        if(caller == getSourceNoTransform())
            return getDest().type();
        else
            return getParent().Define_TypeDecl_assignConvertedType(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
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

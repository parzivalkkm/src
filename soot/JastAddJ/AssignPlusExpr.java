// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AssignPlusExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.*;

// Referenced classes of package soot.JastAddJ:
//            AssignAdditiveExpr, TypeDecl, ASTNode, Expr, 
//            Body, MethodDecl, AssignExpr

public class AssignPlusExpr extends AssignAdditiveExpr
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

    public AssignPlusExpr clone()
        throws CloneNotSupportedException
    {
        AssignPlusExpr node = (AssignPlusExpr)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public AssignPlusExpr copy()
    {
        try
        {
            AssignPlusExpr node = clone();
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

    public AssignPlusExpr fullCopy()
    {
        AssignPlusExpr tree = copy();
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
        {
            error("left hand side is not a variable");
        } else
        {
            if(getSource().type().isUnknown() || getDest().type().isUnknown())
                return;
            if(getDest().type().isString() && !getSource().type().isVoid())
                return;
            if(getSource().type().isBoolean() || getDest().type().isBoolean())
            {
                error("Operator + does not operate on boolean types");
            } else
            {
                if(getSource().type().isPrimitive() && getDest().type().isPrimitive())
                    return;
                error((new StringBuilder()).append("can not assign ").append(getDest()).append(" of type ").append(getDest().type().typeName()).append(" a value of type ").append(sourceType().typeName()).toString());
            }
        }
    }

    public Value eval(Body b)
    {
        TypeDecl dest = getDest().type();
        TypeDecl source = getSource().type();
        if(dest.isString())
        {
            Value lvalue = getDest().eval(b);
            Value v = asImmediate(b, lvalue);
            Local local = b.newTemp(b.newNewExpr(lookupType("java.lang", "StringBuffer").sootRef(), this));
            b.setLine(this);
            b.add(b.newInvokeStmt(b.newSpecialInvokeExpr(local, Scene.v().getMethod("<java.lang.StringBuffer: void <init>(java.lang.String)>").makeRef(), v, this), this));
            Local rightResult = b.newTemp(b.newVirtualInvokeExpr(local, lookupType("java.lang", "StringBuffer").methodWithArgs("append", new TypeDecl[] {
                source.stringPromotion()
            }).sootRef(), asImmediate(b, getSource().eval(b)), this));
            Local result = b.newTemp(b.newVirtualInvokeExpr(rightResult, Scene.v().getMethod("<java.lang.StringBuffer: java.lang.String toString()>").makeRef(), this));
            Value v2 = (lvalue instanceof Local) ? lvalue : (Value)lvalue.clone();
            getDest().emitStore(b, v2, result, this);
            return result;
        } else
        {
            return super.eval(b);
        }
    }

    public Value createAssignOp(Body b, Value fst, Value snd)
    {
        return b.newAddExpr(asImmediate(b, fst), asImmediate(b, snd), this);
    }

    public AssignPlusExpr()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public AssignPlusExpr(Expr p0, Expr p1)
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
        return " += ";
    }

    public TypeDecl sourceType()
    {
        ASTNode.State state = state();
        TypeDecl left = getDest().type();
        TypeDecl right = getSource().type();
        if(!left.isString() && !right.isString())
            return super.sourceType();
        if(left.isVoid() || right.isVoid())
            return unknownType();
        else
            return left.isString() ? left : right;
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

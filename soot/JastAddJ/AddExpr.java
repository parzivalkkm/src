// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AddExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.*;
import soot.jimple.StringConstant;

// Referenced classes of package soot.JastAddJ:
//            AdditiveExpr, TypeDecl, ASTNode, Expr, 
//            Body, Constant, MethodDecl, ArithmeticExpr, 
//            Binary

public class AddExpr extends AdditiveExpr
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        type_computed = false;
        type_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public AddExpr clone()
        throws CloneNotSupportedException
    {
        AddExpr node = (AddExpr)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public AddExpr copy()
    {
        try
        {
            AddExpr node = clone();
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

    public AddExpr fullCopy()
    {
        AddExpr tree = copy();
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
        TypeDecl left = getLeftOperand().type();
        TypeDecl right = getRightOperand().type();
        if(!left.isString() && !right.isString())
            super.typeCheck();
        else
        if(left.isVoid())
            error("The type void of the left hand side is not numeric");
        else
        if(right.isVoid())
            error("The type void of the right hand side is not numeric");
    }

    public Value emitOperation(Body b, Value left, Value right)
    {
        return asLocal(b, b.newAddExpr(asImmediate(b, left), asImmediate(b, right), this));
    }

    public Value eval(Body b)
    {
        if(type().isString() && isConstant())
            return StringConstant.v(constant().stringValue());
        if(isStringAdd())
        {
            Local v;
            if(firstStringAddPart())
            {
                v = b.newTemp(b.newNewExpr(lookupType("java.lang", "StringBuffer").sootRef(), this));
                b.setLine(this);
                b.add(b.newInvokeStmt(b.newSpecialInvokeExpr(v, Scene.v().getMethod("<java.lang.StringBuffer: void <init>()>").makeRef(), this), this));
                b.setLine(this);
                b.add(b.newInvokeStmt(b.newVirtualInvokeExpr(v, lookupType("java.lang", "StringBuffer").methodWithArgs("append", new TypeDecl[] {
                    getLeftOperand().type().stringPromotion()
                }).sootRef(), asImmediate(b, getLeftOperand().eval(b)), this), this));
            } else
            {
                v = (Local)getLeftOperand().eval(b);
            }
            b.setLine(this);
            b.add(b.newInvokeStmt(b.newVirtualInvokeExpr(v, lookupType("java.lang", "StringBuffer").methodWithArgs("append", new TypeDecl[] {
                getRightOperand().type().stringPromotion()
            }).sootRef(), asImmediate(b, getRightOperand().eval(b)), this), this));
            if(lastStringAddPart())
                return b.newTemp(b.newVirtualInvokeExpr(v, Scene.v().getMethod("<java.lang.StringBuffer: java.lang.String toString()>").makeRef(), this));
            else
                return v;
        } else
        {
            return b.newAddExpr(b.newTemp(getLeftOperand().type().emitCastTo(b, getLeftOperand(), type())), asImmediate(b, getRightOperand().type().emitCastTo(b, getRightOperand(), type())), this);
        }
    }

    public AddExpr()
    {
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public AddExpr(Expr p0, Expr p1)
    {
        type_computed = false;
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
        return type().add(getLeftOperand().constant(), getRightOperand().constant());
    }

    public String printOp()
    {
        ASTNode.State state = state();
        return " + ";
    }

    public TypeDecl type()
    {
        if(type_computed)
            return type_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        type_value = type_compute();
        if(isFinal && num == state().boundariesCrossed)
            type_computed = true;
        return type_value;
    }

    private TypeDecl type_compute()
    {
        TypeDecl left = getLeftOperand().type();
        TypeDecl right = getRightOperand().type();
        if(!left.isString() && !right.isString())
            return super.type();
        if(left.isVoid() || right.isVoid())
            return unknownType();
        else
            return left.isString() ? left : right;
    }

    public boolean isStringAdd()
    {
        ASTNode.State state = state();
        return type().isString() && !isConstant();
    }

    public boolean firstStringAddPart()
    {
        ASTNode.State state = state();
        return type().isString() && !getLeftOperand().isStringAdd();
    }

    public boolean lastStringAddPart()
    {
        ASTNode.State state = state();
        return !getParent().isStringAdd();
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile AdditiveExpr clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile ArithmeticExpr clone()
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

    protected boolean type_computed;
    protected TypeDecl type_value;
}

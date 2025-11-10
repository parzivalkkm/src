// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RelationalExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Local;
import soot.Value;
import soot.jimple.Stmt;

// Referenced classes of package soot.JastAddJ:
//            Binary, GEExpr, GTExpr, ASTNode, 
//            Expr, TypeDecl, Body, BooleanType

public abstract class RelationalExpr extends Binary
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

    public RelationalExpr clone()
        throws CloneNotSupportedException
    {
        RelationalExpr node = (RelationalExpr)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public void typeCheck()
    {
        if(!getLeftOperand().type().isNumericType())
            error((new StringBuilder()).append(getLeftOperand().type().typeName()).append(" is not numeric").toString());
        if(!getRightOperand().type().isNumericType())
            error((new StringBuilder()).append(getRightOperand().type().typeName()).append(" is not numeric").toString());
    }

    public Value eval(Body b)
    {
        return emitBooleanCondition(b);
    }

    public void emitEvalBranch(Body b)
    {
        b.setLine(this);
        if(isTrue())
            b.add(b.newGotoStmt(true_label(), this));
        else
        if(isFalse())
        {
            b.add(b.newGotoStmt(false_label(), this));
        } else
        {
            TypeDecl type = getLeftOperand().type();
            if(type.isNumericType())
            {
                type = binaryNumericPromotedType();
                Value left = getLeftOperand().type().emitCastTo(b, getLeftOperand(), type);
                Value right = getRightOperand().type().emitCastTo(b, getRightOperand(), type);
                if(type.isDouble() || type.isFloat() || type.isLong())
                {
                    Local l;
                    if(type.isDouble() || type.isFloat())
                    {
                        if((this instanceof GEExpr) || (this instanceof GTExpr))
                            l = asLocal(b, b.newCmplExpr(asImmediate(b, left), asImmediate(b, right), this));
                        else
                            l = asLocal(b, b.newCmpgExpr(asImmediate(b, left), asImmediate(b, right), this));
                    } else
                    {
                        l = asLocal(b, b.newCmpExpr(asImmediate(b, left), asImmediate(b, right), this));
                    }
                    b.add(b.newIfStmt(comparisonInv(b, l, BooleanType.emitConstant(false)), false_label(), this));
                    b.add(b.newGotoStmt(true_label(), this));
                } else
                {
                    b.add(b.newIfStmt(comparison(b, left, right), true_label(), this));
                    b.add(b.newGotoStmt(false_label(), this));
                }
            } else
            {
                Value left = getLeftOperand().eval(b);
                Value right = getRightOperand().eval(b);
                b.add(b.newIfStmt(comparison(b, left, right), true_label(), this));
                b.add(b.newGotoStmt(false_label(), this));
            }
        }
    }

    public Value comparison(Body b, Value left, Value right)
    {
        throw new Error((new StringBuilder()).append("comparison not supported for ").append(getClass().getName()).toString());
    }

    public Value comparisonInv(Body b, Value left, Value right)
    {
        throw new Error((new StringBuilder()).append("comparisonInv not supported for ").append(getClass().getName()).toString());
    }

    public RelationalExpr()
    {
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public RelationalExpr(Expr p0, Expr p1)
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
        return typeBoolean();
    }

    public boolean definesLabel()
    {
        ASTNode.State state = state();
        return false;
    }

    public Stmt Define_soot_jimple_Stmt_condition_false_label(ASTNode caller, ASTNode child)
    {
        if(caller == getRightOperandNoTransform())
            return false_label();
        if(caller == getLeftOperandNoTransform())
            return false_label();
        else
            return getParent().Define_soot_jimple_Stmt_condition_false_label(this, caller);
    }

    public Stmt Define_soot_jimple_Stmt_condition_true_label(ASTNode caller, ASTNode child)
    {
        if(caller == getRightOperandNoTransform())
            return true_label();
        if(caller == getLeftOperandNoTransform())
            return true_label();
        else
            return getParent().Define_soot_jimple_Stmt_condition_true_label(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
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

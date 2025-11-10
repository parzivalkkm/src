// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PostfixExpr.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            Unary, ASTNode, Expr, Variable, 
//            TypeDecl, NameType

public abstract class PostfixExpr extends Unary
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

    public PostfixExpr clone()
        throws CloneNotSupportedException
    {
        PostfixExpr node = (PostfixExpr)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public void definiteAssignment()
    {
        if(getOperand().isVariable())
        {
            Variable v = getOperand().varDecl();
            if(v != null && v.isFinal())
                error((new StringBuilder()).append("++ and -- can not be applied to final variable ").append(v).toString());
        }
    }

    protected boolean checkDUeverywhere(Variable v)
    {
        if(getOperand().isVariable() && getOperand().varDecl() == v && !isDAbefore(v))
            return false;
        else
            return super.checkDUeverywhere(v);
    }

    public void typeCheck()
    {
        if(!getOperand().isVariable())
            error("postfix expressions only work on variables");
        else
        if(!getOperand().type().isNumericType())
            error("postfix expressions only operates on numeric types");
    }

    public PostfixExpr()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public PostfixExpr(Expr p0)
    {
        setChild(p0, 0);
    }

    protected int numChildren()
    {
        return 1;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setOperand(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getOperand()
    {
        return (Expr)getChild(0);
    }

    public Expr getOperandNoTransform()
    {
        return (Expr)getChildNoTransform(0);
    }

    public boolean Define_boolean_isDest(ASTNode caller, ASTNode child)
    {
        if(caller == getOperandNoTransform())
            return true;
        else
            return getParent().Define_boolean_isDest(this, caller);
    }

    public boolean Define_boolean_isIncOrDec(ASTNode caller, ASTNode child)
    {
        if(caller == getOperandNoTransform())
            return true;
        else
            return getParent().Define_boolean_isIncOrDec(this, caller);
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getOperandNoTransform())
            return NameType.EXPRESSION_NAME;
        else
            return getParent().Define_NameType_nameType(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile Unary clone()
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
}

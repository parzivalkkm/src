// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntegerLiteral.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            NumericLiteral, Constant, ASTNode, IntType, 
//            TypeDecl, Body, Literal, PrimaryExpr, 
//            Expr

public class IntegerLiteral extends NumericLiteral
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        type_computed = false;
        type_value = null;
        constant_computed = false;
        constant_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public IntegerLiteral clone()
        throws CloneNotSupportedException
    {
        IntegerLiteral node = (IntegerLiteral)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.constant_computed = false;
        node.constant_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public IntegerLiteral copy()
    {
        try
        {
            IntegerLiteral node = clone();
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

    public IntegerLiteral fullCopy()
    {
        IntegerLiteral tree = copy();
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

    public IntegerLiteral(int i)
    {
        this(Integer.toString(i));
    }

    public Value eval(Body b)
    {
        return IntType.emitConstant(constant().intValue());
    }

    public IntegerLiteral()
    {
        type_computed = false;
        constant_computed = false;
    }

    public void init$Children()
    {
    }

    public IntegerLiteral(String p0)
    {
        type_computed = false;
        constant_computed = false;
        setLITERAL(p0);
    }

    public IntegerLiteral(Symbol p0)
    {
        type_computed = false;
        constant_computed = false;
        setLITERAL(p0);
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return true;
    }

    public void setLITERAL(String value)
    {
        tokenString_LITERAL = value;
    }

    public void setLITERAL(Symbol symbol)
    {
        if(symbol.value != null && !(symbol.value instanceof String))
        {
            throw new UnsupportedOperationException("setLITERAL is only valid for String lexemes");
        } else
        {
            tokenString_LITERAL = (String)symbol.value;
            LITERALstart = symbol.getStart();
            LITERALend = symbol.getEnd();
            return;
        }
    }

    public String getLITERAL()
    {
        return tokenString_LITERAL == null ? "" : tokenString_LITERAL;
    }

    public void typeCheck()
    {
        if(constant().error)
            error((new StringBuilder()).append("The integer literal \"").append(getLITERAL()).append("\" is too large for type int.").toString());
    }

    public boolean isPositive()
    {
        ASTNode.State state = state();
        return !getLITERAL().startsWith("-");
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
        return typeInt();
    }

    public Constant constant()
    {
        if(constant_computed)
            return constant_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        constant_value = constant_compute();
        if(isFinal && num == state().boundariesCrossed)
            constant_computed = true;
        return constant_value;
    }

    private Constant constant_compute()
    {
        long l = 0L;
        try
        {
            l = parseLong();
        }
        catch(NumberFormatException e)
        {
            Constant c = Constant.create(0L);
            c.error = true;
            return c;
        }
        Constant c = Constant.create((int)l);
        if(l != (0xffffffffL & (long)(int)l) && l != (long)(int)l)
            c.error = true;
        return c;
    }

    public boolean needsRewrite()
    {
        ASTNode.State state = state();
        return false;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile NumericLiteral fullCopy()
    {
        return fullCopy();
    }

    public volatile NumericLiteral copy()
    {
        return copy();
    }

    public volatile NumericLiteral clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Literal clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile PrimaryExpr clone()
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
    protected boolean constant_computed;
    protected Constant constant_value;
}

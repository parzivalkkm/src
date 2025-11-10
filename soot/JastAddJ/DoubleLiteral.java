// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DoubleLiteral.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Value;
import soot.jimple.DoubleConstant;

// Referenced classes of package soot.JastAddJ:
//            NumericLiteral, ASTNode, Constant, TypeDecl, 
//            Body, Literal, PrimaryExpr, Expr

public class DoubleLiteral extends NumericLiteral
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        type_computed = false;
        type_value = null;
        isZero_computed = false;
        constant_computed = false;
        constant_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public DoubleLiteral clone()
        throws CloneNotSupportedException
    {
        DoubleLiteral node = (DoubleLiteral)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.isZero_computed = false;
        node.constant_computed = false;
        node.constant_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public DoubleLiteral copy()
    {
        try
        {
            DoubleLiteral node = clone();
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

    public DoubleLiteral fullCopy()
    {
        DoubleLiteral tree = copy();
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
        if(!isZero() && constant().doubleValue() == 0.0D)
            error((new StringBuilder()).append("It is an error for nonzero floating-point ").append(getLITERAL()).append(" to round to zero").toString());
        if(constant().doubleValue() == (-1.0D / 0.0D) || constant().doubleValue() == (1.0D / 0.0D))
            error((new StringBuilder()).append("It is an error for floating-point ").append(getLITERAL()).append(" to round to an infinity").toString());
    }

    public Value eval(Body b)
    {
        return DoubleConstant.v(constant().doubleValue());
    }

    public DoubleLiteral()
    {
        type_computed = false;
        isZero_computed = false;
        constant_computed = false;
    }

    public void init$Children()
    {
    }

    public DoubleLiteral(String p0)
    {
        type_computed = false;
        isZero_computed = false;
        constant_computed = false;
        setLITERAL(p0);
    }

    public DoubleLiteral(Symbol p0)
    {
        type_computed = false;
        isZero_computed = false;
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

    public void toString(StringBuffer s)
    {
        super.toString(s);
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
        return typeDouble();
    }

    public boolean isZero()
    {
        if(isZero_computed)
            return isZero_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isZero_value = isZero_compute();
        if(isFinal && num == state().boundariesCrossed)
            isZero_computed = true;
        return isZero_value;
    }

    private boolean isZero_compute()
    {
        int i = 0;
        do
        {
            if(i >= digits.length())
                break;
            char c = digits.charAt(i);
            if(c == 'e' || c == 'p')
                break;
            if(c != '0' && c != '.')
                return false;
            i++;
        } while(true);
        return true;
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
        try
        {
            return Constant.create(Double.parseDouble(getDigits()));
        }
        catch(NumberFormatException e)
        {
            Constant c = Constant.create(0.0D);
            c.error = true;
            return c;
        }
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
    protected boolean isZero_computed;
    protected boolean isZero_value;
    protected boolean constant_computed;
    protected Constant constant_value;
}

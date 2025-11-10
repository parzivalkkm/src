// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullLiteral.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Value;
import soot.jimple.NullConstant;

// Referenced classes of package soot.JastAddJ:
//            Literal, ASTNode, TypeDecl, Body, 
//            PrimaryExpr, Expr

public class NullLiteral extends Literal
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

    public NullLiteral clone()
        throws CloneNotSupportedException
    {
        NullLiteral node = (NullLiteral)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public NullLiteral copy()
    {
        try
        {
            NullLiteral node = clone();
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

    public NullLiteral fullCopy()
    {
        NullLiteral tree = copy();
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
        return NullConstant.v();
    }

    public NullLiteral()
    {
        type_computed = false;
    }

    public void init$Children()
    {
    }

    public NullLiteral(String p0)
    {
        type_computed = false;
        setLITERAL(p0);
    }

    public NullLiteral(Symbol p0)
    {
        type_computed = false;
        setLITERAL(p0);
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return false;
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

    public boolean isConstant()
    {
        ASTNode.State state = state();
        return false;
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
        return typeNull();
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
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
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharacterLiteral.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            Literal, ASTNode, Constant, IntType, 
//            TypeDecl, Body, PrimaryExpr, Expr

public class CharacterLiteral extends Literal
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        constant_computed = false;
        constant_value = null;
        type_computed = false;
        type_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public CharacterLiteral clone()
        throws CloneNotSupportedException
    {
        CharacterLiteral node = (CharacterLiteral)super.clone();
        node.constant_computed = false;
        node.constant_value = null;
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public CharacterLiteral copy()
    {
        try
        {
            CharacterLiteral node = clone();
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

    public CharacterLiteral fullCopy()
    {
        CharacterLiteral tree = copy();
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

    public void toString(StringBuffer s)
    {
        s.append((new StringBuilder()).append("'").append(escape(getLITERAL())).append("'").toString());
    }

    public Value eval(Body b)
    {
        return IntType.emitConstant(constant().intValue());
    }

    public CharacterLiteral()
    {
        constant_computed = false;
        type_computed = false;
    }

    public void init$Children()
    {
    }

    public CharacterLiteral(String p0)
    {
        constant_computed = false;
        type_computed = false;
        setLITERAL(p0);
    }

    public CharacterLiteral(Symbol p0)
    {
        constant_computed = false;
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
        return Constant.create(getLITERAL().charAt(0));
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
        return typeChar();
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

    protected boolean constant_computed;
    protected Constant constant_value;
    protected boolean type_computed;
    protected TypeDecl type_value;
}

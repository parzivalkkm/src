// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            PrimaryExpr, ASTNode, Expr, TypeDecl, 
//            Body, Constant, Variable

public class ParExpr extends PrimaryExpr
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

    public ParExpr clone()
        throws CloneNotSupportedException
    {
        ParExpr node = (ParExpr)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ParExpr copy()
    {
        try
        {
            ParExpr node = clone();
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

    public ParExpr fullCopy()
    {
        ParExpr tree = copy();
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
        s.append("(");
        getExpr().toString(s);
        s.append(")");
    }

    public void typeCheck()
    {
        if(getExpr().isTypeAccess())
            error((new StringBuilder()).append("").append(getExpr()).append(" is a type and may not be used in parenthesized expression").toString());
    }

    public void emitEvalBranch(Body b)
    {
        getExpr().emitEvalBranch(b);
    }

    public Value eval(Body b)
    {
        return getExpr().eval(b);
    }

    public ParExpr()
    {
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public ParExpr(Expr p0)
    {
        type_computed = false;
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

    public void setExpr(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getExpr()
    {
        return (Expr)getChild(0);
    }

    public Expr getExprNoTransform()
    {
        return (Expr)getChildNoTransform(0);
    }

    public Constant constant()
    {
        ASTNode.State state = state();
        return getExpr().constant();
    }

    public boolean isConstant()
    {
        ASTNode.State state = state();
        return getExpr().isConstant();
    }

    public Variable varDecl()
    {
        ASTNode.State state = state();
        return getExpr().varDecl();
    }

    public boolean isDAafterTrue(Variable v)
    {
        ASTNode.State state = state();
        return getExpr().isDAafterTrue(v) || isFalse();
    }

    public boolean isDAafterFalse(Variable v)
    {
        ASTNode.State state = state();
        return getExpr().isDAafterFalse(v) || isTrue();
    }

    public boolean isDAafter(Variable v)
    {
        ASTNode.State state = state();
        return getExpr().isDAafter(v);
    }

    public boolean isDUafterTrue(Variable v)
    {
        ASTNode.State state = state();
        return getExpr().isDUafterTrue(v);
    }

    public boolean isDUafterFalse(Variable v)
    {
        ASTNode.State state = state();
        return getExpr().isDUafterFalse(v);
    }

    public boolean isDUafter(Variable v)
    {
        ASTNode.State state = state();
        return getExpr().isDUafter(v);
    }

    public boolean isSuperAccess()
    {
        ASTNode.State state = state();
        return getExpr().isSuperAccess();
    }

    public boolean isThisAccess()
    {
        ASTNode.State state = state();
        return getExpr().isThisAccess();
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
        return getExpr().isTypeAccess() ? unknownType() : getExpr().type();
    }

    public boolean isVariable()
    {
        ASTNode.State state = state();
        return getExpr().isVariable();
    }

    public boolean staticContextQualifier()
    {
        ASTNode.State state = state();
        return getExpr().staticContextQualifier();
    }

    public boolean definesLabel()
    {
        ASTNode.State state = state();
        return getParent().definesLabel();
    }

    public boolean canBeTrue()
    {
        ASTNode.State state = state();
        return getExpr().canBeTrue();
    }

    public boolean canBeFalse()
    {
        ASTNode.State state = state();
        return getExpr().canBeFalse();
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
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

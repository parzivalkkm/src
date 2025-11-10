// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CastExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Value;
import soot.jimple.NullConstant;

// Referenced classes of package soot.JastAddJ:
//            Expr, ASTNode, Access, TypeDecl, 
//            NameType, Body, Constant, Variable

public class CastExpr extends Expr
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

    public CastExpr clone()
        throws CloneNotSupportedException
    {
        CastExpr node = (CastExpr)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public CastExpr copy()
    {
        try
        {
            CastExpr node = clone();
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

    public CastExpr fullCopy()
    {
        CastExpr tree = copy();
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
        getTypeAccess().toString(s);
        s.append(")");
        getExpr().toString(s);
    }

    public void typeCheck()
    {
        TypeDecl expr = getExpr().type();
        TypeDecl type = getTypeAccess().type();
        if(!expr.isUnknown())
        {
            if(!expr.castingConversionTo(type))
                error((new StringBuilder()).append(expr.typeName()).append(" can not be cast into ").append(type.typeName()).toString());
            if(!getTypeAccess().isTypeAccess())
                error((new StringBuilder()).append("").append(getTypeAccess()).append(" is not a type access in cast expression").toString());
        }
    }

    public Value eval(Body b)
    {
        if(isConstant())
            return emitConstant(constant());
        Value operand = getExpr().eval(b);
        if(operand == NullConstant.v())
            return getExpr().type().emitCastTo(b, operand, type(), this);
        else
            return getExpr().type().emitCastTo(b, asLocal(b, operand), type(), this);
    }

    public void checkWarnings()
    {
        if(!withinSuppressWarnings("unchecked"))
            checkUncheckedConversion(getExpr().type(), getTypeAccess().type());
    }

    public CastExpr()
    {
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public CastExpr(Access p0, Expr p1)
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

    public void setTypeAccess(Access node)
    {
        setChild(node, 0);
    }

    public Access getTypeAccess()
    {
        return (Access)getChild(0);
    }

    public Access getTypeAccessNoTransform()
    {
        return (Access)getChildNoTransform(0);
    }

    public void setExpr(Expr node)
    {
        setChild(node, 1);
    }

    public Expr getExpr()
    {
        return (Expr)getChild(1);
    }

    public Expr getExprNoTransform()
    {
        return (Expr)getChildNoTransform(1);
    }

    public Constant constant()
    {
        ASTNode.State state = state();
        return type().cast(getExpr().constant());
    }

    public boolean isConstant()
    {
        ASTNode.State state = state();
        return getExpr().isConstant() && (getTypeAccess().type().isPrimitive() || getTypeAccess().type().isString());
    }

    public boolean isDAafter(Variable v)
    {
        ASTNode.State state = state();
        return getExpr().isDAafter(v);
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
        return getTypeAccess().type();
    }

    public boolean staticContextQualifier()
    {
        ASTNode.State state = state();
        return getExpr().staticContextQualifier();
    }

    public boolean withinSuppressWarnings(String s)
    {
        ASTNode.State state = state();
        boolean withinSuppressWarnings_String_value = getParent().Define_boolean_withinSuppressWarnings(this, null, s);
        return withinSuppressWarnings_String_value;
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeAccessNoTransform())
            return NameType.TYPE_NAME;
        else
            return getParent().Define_NameType_nameType(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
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

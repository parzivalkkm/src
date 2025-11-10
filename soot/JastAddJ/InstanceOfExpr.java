// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstanceOfExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            Expr, ASTNode, Access, TypeDecl, 
//            Body, NameType, Variable

public class InstanceOfExpr extends Expr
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

    public InstanceOfExpr clone()
        throws CloneNotSupportedException
    {
        InstanceOfExpr node = (InstanceOfExpr)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public InstanceOfExpr copy()
    {
        try
        {
            InstanceOfExpr node = clone();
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

    public InstanceOfExpr fullCopy()
    {
        InstanceOfExpr tree = copy();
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
        getExpr().toString(s);
        s.append(" instanceof ");
        getTypeAccess().toString(s);
    }

    public void typeCheck()
    {
        TypeDecl relationalExpr = getExpr().type();
        TypeDecl referenceType = getTypeAccess().type();
        if(!relationalExpr.isUnknown())
        {
            if(!relationalExpr.isReferenceType() && !relationalExpr.isNull())
                error("The relational expression in instance of must be reference or null type");
            if(!referenceType.isReferenceType())
                error("The reference expression in instance of must be reference type");
            if(!relationalExpr.castingConversionTo(referenceType))
                error((new StringBuilder()).append("The type ").append(relationalExpr.typeName()).append(" of the relational expression ").append(getExpr()).append(" can not be cast into the type ").append(referenceType.typeName()).toString());
            if(getExpr().isTypeAccess())
                error((new StringBuilder()).append("The relational expression ").append(getExpr()).append(" must not be a type name").toString());
        }
    }

    public Value eval(Body b)
    {
        return b.newInstanceOfExpr(asImmediate(b, getExpr().eval(b)), getTypeAccess().type().getSootType(), this);
    }

    public InstanceOfExpr()
    {
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public InstanceOfExpr(Expr p0, Access p1)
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

    public void setTypeAccess(Access node)
    {
        setChild(node, 1);
    }

    public Access getTypeAccess()
    {
        return (Access)getChild(1);
    }

    public Access getTypeAccessNoTransform()
    {
        return (Access)getChildNoTransform(1);
    }

    public boolean isConstant()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isDAafterFalse(Variable v)
    {
        ASTNode.State state = state();
        return isDAafter(v);
    }

    public boolean isDAafterTrue(Variable v)
    {
        ASTNode.State state = state();
        return isDAafter(v);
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

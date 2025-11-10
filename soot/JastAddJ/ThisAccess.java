// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThisAccess.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            Access, ParTypeDecl, TypeDecl, ASTNode, 
//            Expr, SimpleSet, NameType, Body

public class ThisAccess extends Access
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        decl_computed = false;
        decl_value = null;
        type_computed = false;
        type_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ThisAccess clone()
        throws CloneNotSupportedException
    {
        ThisAccess node = (ThisAccess)super.clone();
        node.decl_computed = false;
        node.decl_value = null;
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ThisAccess copy()
    {
        try
        {
            ThisAccess node = clone();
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

    public ThisAccess fullCopy()
    {
        ThisAccess tree = copy();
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
        s.append("this");
    }

    public void nameCheck()
    {
        if(inExplicitConstructorInvocation() && hostType() == type())
            error("this may not be accessed in an explicit constructor invocation");
        else
        if(isQualified())
        {
            if(inStaticContext())
                error("qualified this may not occur in static context");
            else
            if(!hostType().isInnerTypeOf(decl()) && hostType() != decl())
                error((new StringBuilder()).append("qualified this must name an enclosing type: ").append(getParent()).toString());
        } else
        if(!isQualified() && inStaticContext())
            error((new StringBuilder()).append("this may not be accessed in static context: ").append(enclosingStmt()).toString());
    }

    public Value eval(Body b)
    {
        return emitThis(b, decl());
    }

    public ThisAccess()
    {
        decl_computed = false;
        type_computed = false;
    }

    public void init$Children()
    {
    }

    public ThisAccess(String p0)
    {
        decl_computed = false;
        type_computed = false;
        setID(p0);
    }

    public ThisAccess(Symbol p0)
    {
        decl_computed = false;
        type_computed = false;
        setID(p0);
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setID(String value)
    {
        tokenString_ID = value;
    }

    public void setID(Symbol symbol)
    {
        if(symbol.value != null && !(symbol.value instanceof String))
        {
            throw new UnsupportedOperationException("setID is only valid for String lexemes");
        } else
        {
            tokenString_ID = (String)symbol.value;
            IDstart = symbol.getStart();
            IDend = symbol.getEnd();
            return;
        }
    }

    public String getID()
    {
        return tokenString_ID == null ? "" : tokenString_ID;
    }

    private TypeDecl refined_TypeScopePropagation_ThisAccess_decl()
    {
        return isQualified() ? qualifier().type() : hostType();
    }

    public SimpleSet decls()
    {
        ASTNode.State state = state();
        return SimpleSet.emptySet;
    }

    public TypeDecl decl()
    {
        if(decl_computed)
            return decl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        decl_value = decl_compute();
        if(isFinal && num == state().boundariesCrossed)
            decl_computed = true;
        return decl_value;
    }

    private TypeDecl decl_compute()
    {
        TypeDecl typeDecl = refined_TypeScopePropagation_ThisAccess_decl();
        if(typeDecl instanceof ParTypeDecl)
            typeDecl = ((ParTypeDecl)typeDecl).genericDecl();
        return typeDecl;
    }

    public boolean isThisAccess()
    {
        ASTNode.State state = state();
        return true;
    }

    public NameType predNameType()
    {
        ASTNode.State state = state();
        return NameType.TYPE_NAME;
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
        return decl();
    }

    public boolean inExplicitConstructorInvocation()
    {
        ASTNode.State state = state();
        boolean inExplicitConstructorInvocation_value = getParent().Define_boolean_inExplicitConstructorInvocation(this, null);
        return inExplicitConstructorInvocation_value;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile Access clone()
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

    protected String tokenString_ID;
    public int IDstart;
    public int IDend;
    protected boolean decl_computed;
    protected TypeDecl decl_value;
    protected boolean type_computed;
    protected TypeDecl type_value;
}

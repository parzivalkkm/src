// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParameterDeclarationSubstituted.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            ParameterDeclaration, ASTNode, Modifiers, Access, 
//            Variable

public class ParameterDeclarationSubstituted extends ParameterDeclaration
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        sourceVariableDecl_computed = false;
        sourceVariableDecl_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ParameterDeclarationSubstituted clone()
        throws CloneNotSupportedException
    {
        ParameterDeclarationSubstituted node = (ParameterDeclarationSubstituted)super.clone();
        node.sourceVariableDecl_computed = false;
        node.sourceVariableDecl_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ParameterDeclarationSubstituted copy()
    {
        try
        {
            ParameterDeclarationSubstituted node = clone();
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

    public ParameterDeclarationSubstituted fullCopy()
    {
        ParameterDeclarationSubstituted tree = copy();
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

    public ParameterDeclarationSubstituted()
    {
        sourceVariableDecl_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public ParameterDeclarationSubstituted(Modifiers p0, Access p1, String p2, ParameterDeclaration p3)
    {
        sourceVariableDecl_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
        setOriginal(p3);
    }

    public ParameterDeclarationSubstituted(Modifiers p0, Access p1, Symbol p2, ParameterDeclaration p3)
    {
        sourceVariableDecl_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
        setOriginal(p3);
    }

    protected int numChildren()
    {
        return 2;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setModifiers(Modifiers node)
    {
        setChild(node, 0);
    }

    public Modifiers getModifiers()
    {
        return (Modifiers)getChild(0);
    }

    public Modifiers getModifiersNoTransform()
    {
        return (Modifiers)getChildNoTransform(0);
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

    public void setOriginal(ParameterDeclaration value)
    {
        tokenParameterDeclaration_Original = value;
    }

    public ParameterDeclaration getOriginal()
    {
        return tokenParameterDeclaration_Original;
    }

    public Variable sourceVariableDecl()
    {
        if(sourceVariableDecl_computed)
            return sourceVariableDecl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        sourceVariableDecl_value = sourceVariableDecl_compute();
        if(isFinal && num == state().boundariesCrossed)
            sourceVariableDecl_computed = true;
        return sourceVariableDecl_value;
    }

    private Variable sourceVariableDecl_compute()
    {
        return getOriginal().sourceVariableDecl();
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile ParameterDeclaration fullCopy()
    {
        return fullCopy();
    }

    public volatile ParameterDeclaration copy()
    {
        return copy();
    }

    public volatile ParameterDeclaration clone()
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

    protected ParameterDeclaration tokenParameterDeclaration_Original;
    protected boolean sourceVariableDecl_computed;
    protected Variable sourceVariableDecl_value;
}

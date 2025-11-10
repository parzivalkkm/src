// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldDeclarationSubstituted.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            FieldDeclaration, ASTNode, Opt, Modifiers, 
//            Access, Expr, Variable, MemberDecl, 
//            BodyDecl

public class FieldDeclarationSubstituted extends FieldDeclaration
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

    public FieldDeclarationSubstituted clone()
        throws CloneNotSupportedException
    {
        FieldDeclarationSubstituted node = (FieldDeclarationSubstituted)super.clone();
        node.sourceVariableDecl_computed = false;
        node.sourceVariableDecl_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public FieldDeclarationSubstituted copy()
    {
        try
        {
            FieldDeclarationSubstituted node = clone();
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

    public FieldDeclarationSubstituted fullCopy()
    {
        FieldDeclarationSubstituted tree = copy();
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

    public FieldDeclarationSubstituted()
    {
        sourceVariableDecl_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new Opt(), 2);
    }

    public FieldDeclarationSubstituted(Modifiers p0, Access p1, String p2, Opt p3, FieldDeclaration p4)
    {
        sourceVariableDecl_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
        setChild(p3, 2);
        setOriginal(p4);
    }

    public FieldDeclarationSubstituted(Modifiers p0, Access p1, Symbol p2, Opt p3, FieldDeclaration p4)
    {
        sourceVariableDecl_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
        setChild(p3, 2);
        setOriginal(p4);
    }

    protected int numChildren()
    {
        return 3;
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

    public void setInitOpt(Opt opt)
    {
        setChild(opt, 2);
    }

    public boolean hasInit()
    {
        return getInitOpt().getNumChild() != 0;
    }

    public Expr getInit()
    {
        return (Expr)getInitOpt().getChild(0);
    }

    public void setInit(Expr node)
    {
        getInitOpt().setChild(node, 0);
    }

    public Opt getInitOpt()
    {
        return (Opt)getChild(2);
    }

    public Opt getInitOptNoTransform()
    {
        return (Opt)getChildNoTransform(2);
    }

    public void setOriginal(FieldDeclaration value)
    {
        tokenFieldDeclaration_Original = value;
    }

    public FieldDeclaration getOriginal()
    {
        return tokenFieldDeclaration_Original;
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

    public FieldDeclaration erasedField()
    {
        ASTNode.State state = state();
        return getOriginal().erasedField();
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile FieldDeclaration fullCopy()
    {
        return fullCopy();
    }

    public volatile FieldDeclaration copy()
    {
        return copy();
    }

    public volatile FieldDeclaration clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile MemberDecl clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile BodyDecl clone()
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

    protected FieldDeclaration tokenFieldDeclaration_Original;
    protected boolean sourceVariableDecl_computed;
    protected Variable sourceVariableDecl_value;
}

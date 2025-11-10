// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VariableDecl.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            ASTNode, VariableDeclaration, FieldDeclaration, List, 
//            Opt, Dims, Expr, Access, 
//            Modifiers, TypeDecl

public class VariableDecl extends ASTNode
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public VariableDecl clone()
        throws CloneNotSupportedException
    {
        VariableDecl node = (VariableDecl)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public VariableDecl copy()
    {
        try
        {
            VariableDecl node = clone();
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

    public VariableDecl fullCopy()
    {
        VariableDecl tree = copy();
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

    public VariableDeclaration createVariableDeclarationFrom(Modifiers modifiers, Access type)
    {
        VariableDeclaration decl = new VariableDeclaration(modifiers, type.addArrayDims(getDimsList()), getID(), getInitOpt());
        decl.setStart(start);
        decl.setEnd(end);
        decl.IDstart = IDstart;
        decl.IDend = IDend;
        return decl;
    }

    public FieldDeclaration createFieldDeclarationFrom(Modifiers modifiers, Access type)
    {
        FieldDeclaration decl = new FieldDeclaration(modifiers, type.addArrayDims(getDimsList()), getID(), getInitOpt());
        decl.setStart(start);
        decl.setEnd(end);
        decl.IDstart = IDstart;
        decl.IDend = IDend;
        return decl;
    }

    public VariableDecl()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[2];
        setChild(new List(), 0);
        setChild(new Opt(), 1);
    }

    public VariableDecl(String p0, List p1, Opt p2)
    {
        setID(p0);
        setChild(p1, 0);
        setChild(p2, 1);
    }

    public VariableDecl(Symbol p0, List p1, Opt p2)
    {
        setID(p0);
        setChild(p1, 0);
        setChild(p2, 1);
    }

    protected int numChildren()
    {
        return 2;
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

    public void setDimsList(List list)
    {
        setChild(list, 0);
    }

    public int getNumDims()
    {
        return getDimsList().getNumChild();
    }

    public int getNumDimsNoTransform()
    {
        return getDimsListNoTransform().getNumChildNoTransform();
    }

    public Dims getDims(int i)
    {
        return (Dims)getDimsList().getChild(i);
    }

    public void addDims(Dims node)
    {
        List list = parent != null && state != null ? getDimsList() : getDimsListNoTransform();
        list.addChild(node);
    }

    public void addDimsNoTransform(Dims node)
    {
        List list = getDimsListNoTransform();
        list.addChild(node);
    }

    public void setDims(Dims node, int i)
    {
        List list = getDimsList();
        list.setChild(node, i);
    }

    public List getDimss()
    {
        return getDimsList();
    }

    public List getDimssNoTransform()
    {
        return getDimsListNoTransform();
    }

    public List getDimsList()
    {
        List list = (List)getChild(0);
        list.getNumChild();
        return list;
    }

    public List getDimsListNoTransform()
    {
        return (List)getChildNoTransform(0);
    }

    public void setInitOpt(Opt opt)
    {
        setChild(opt, 1);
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
        return (Opt)getChild(1);
    }

    public Opt getInitOptNoTransform()
    {
        return (Opt)getChildNoTransform(1);
    }

    public String name()
    {
        ASTNode.State state = state();
        return getID();
    }

    public boolean Define_boolean_isSource(ASTNode caller, ASTNode child)
    {
        if(caller == getInitOptNoTransform())
            return true;
        else
            return getParent().Define_boolean_isSource(this, caller);
    }

    public TypeDecl Define_TypeDecl_expectedType(ASTNode caller, ASTNode child)
    {
        if(caller == getInitOptNoTransform())
            return null;
        else
            return getParent().Define_TypeDecl_expectedType(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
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
}

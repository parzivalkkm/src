// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingleStaticImportDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.Collection;

// Referenced classes of package soot.JastAddJ:
//            StaticImportDecl, ASTNode, Access, TypeDecl, 
//            SimpleSet, NameType, ImportDecl

public class SingleStaticImportDecl extends StaticImportDecl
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

    public SingleStaticImportDecl clone()
        throws CloneNotSupportedException
    {
        SingleStaticImportDecl node = (SingleStaticImportDecl)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public SingleStaticImportDecl copy()
    {
        try
        {
            SingleStaticImportDecl node = clone();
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

    public SingleStaticImportDecl fullCopy()
    {
        SingleStaticImportDecl tree = copy();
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
        if(!getAccess().type().typeName().equals(typeName()) && !getAccess().type().isUnknown())
            error((new StringBuilder()).append("Single-type import ").append(typeName()).append(" is not the canonical name of type ").append(getAccess().type().typeName()).toString());
    }

    public void nameCheck()
    {
        if(importedFields(name()).isEmpty() && importedMethods(name()).isEmpty() && importedTypes(name()).isEmpty() && !getAccess().type().isUnknown())
            error((new StringBuilder()).append("Semantic Error: At least one static member named ").append(name()).append(" must be available in static imported type ").append(type().fullName()).toString());
    }

    public void toString(StringBuffer s)
    {
        s.append("import static ");
        getAccess().toString(s);
        s.append((new StringBuilder()).append(".").append(getID()).toString());
        s.append(";\n");
    }

    public SingleStaticImportDecl()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public SingleStaticImportDecl(Access p0, String p1)
    {
        setChild(p0, 0);
        setID(p1);
    }

    public SingleStaticImportDecl(Access p0, Symbol p1)
    {
        setChild(p0, 0);
        setID(p1);
    }

    protected int numChildren()
    {
        return 1;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setAccess(Access node)
    {
        setChild(node, 0);
    }

    public Access getAccess()
    {
        return (Access)getChild(0);
    }

    public Access getAccessNoTransform()
    {
        return (Access)getChildNoTransform(0);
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

    public TypeDecl type()
    {
        ASTNode.State state = state();
        return getAccess().type();
    }

    public String name()
    {
        ASTNode.State state = state();
        return getID();
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getAccessNoTransform())
            return NameType.TYPE_NAME;
        else
            return getParent().Define_NameType_nameType(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile StaticImportDecl clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile ImportDecl clone()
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
}

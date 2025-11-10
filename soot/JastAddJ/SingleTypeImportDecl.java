// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingleTypeImportDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.HashMap;
import java.util.Map;

// Referenced classes of package soot.JastAddJ:
//            ImportDecl, ASTNode, Access, SimpleSet, 
//            TypeDecl, NameType

public class SingleTypeImportDecl extends ImportDecl
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        importedTypes_String_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public SingleTypeImportDecl clone()
        throws CloneNotSupportedException
    {
        SingleTypeImportDecl node = (SingleTypeImportDecl)super.clone();
        node.importedTypes_String_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public SingleTypeImportDecl copy()
    {
        try
        {
            SingleTypeImportDecl node = clone();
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

    public SingleTypeImportDecl fullCopy()
    {
        SingleTypeImportDecl tree = copy();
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

    public void nameCheck()
    {
        if(!getAccess().type().typeName().equals(typeName()) && !getAccess().type().isUnknown())
            error((new StringBuilder()).append("Single-type import ").append(typeName()).append(" is not the canonical name of type ").append(getAccess().type().typeName()).toString());
        else
        if(allImportedTypes(getAccess().type().name()).size() > 1)
            error((new StringBuilder()).append(getAccess().type().name()).append(" is imported multiple times").toString());
    }

    public void toString(StringBuffer s)
    {
        s.append("import ");
        getAccess().toString(s);
        s.append(";\n");
    }

    public SingleTypeImportDecl()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public SingleTypeImportDecl(Access p0)
    {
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

    public SimpleSet importedTypes(String name)
    {
        Object _parameters = name;
        if(importedTypes_String_values == null)
            importedTypes_String_values = new HashMap(4);
        if(importedTypes_String_values.containsKey(_parameters))
            return (SimpleSet)importedTypes_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet importedTypes_String_value = importedTypes_compute(name);
        if(isFinal && num == state().boundariesCrossed)
            importedTypes_String_values.put(_parameters, importedTypes_String_value);
        return importedTypes_String_value;
    }

    private SimpleSet importedTypes_compute(String name)
    {
        SimpleSet set = SimpleSet.emptySet;
        if(getAccess().type().name().equals(name))
            set = set.add(getAccess().type());
        return set;
    }

    public SimpleSet allImportedTypes(String name)
    {
        ASTNode.State state = state();
        SimpleSet allImportedTypes_String_value = getParent().Define_SimpleSet_allImportedTypes(this, null, name);
        return allImportedTypes_String_value;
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

    protected Map importedTypes_String_values;
}

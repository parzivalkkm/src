// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeImportOnDemandDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            ImportDecl, ASTNode, Access, SimpleSet, 
//            PackageAccess, TypeDecl, NameType

public class TypeImportOnDemandDecl extends ImportDecl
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

    public TypeImportOnDemandDecl clone()
        throws CloneNotSupportedException
    {
        TypeImportOnDemandDecl node = (TypeImportOnDemandDecl)super.clone();
        node.importedTypes_String_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public TypeImportOnDemandDecl copy()
    {
        try
        {
            TypeImportOnDemandDecl node = clone();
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

    public TypeImportOnDemandDecl fullCopy()
    {
        TypeImportOnDemandDecl tree = copy();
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
        if(getAccess().lastAccess().isTypeAccess() && !getAccess().type().typeName().equals(typeName()))
            error((new StringBuilder()).append("On demand type import ").append(typeName()).append(".* is not the canonical name of type ").append(getAccess().type().typeName()).toString());
    }

    public void toString(StringBuffer s)
    {
        s.append("import ");
        getAccess().toString(s);
        s.append(".*;\n");
    }

    public TypeImportOnDemandDecl()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public TypeImportOnDemandDecl(Access p0)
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
        if(getAccess() instanceof PackageAccess)
        {
            String packageName = ((PackageAccess)getAccess()).getPackage();
            TypeDecl typeDecl = lookupType(packageName, name);
            if(typeDecl != null && typeDecl.accessibleFromPackage(packageName()) && typeDecl.typeName().equals((new StringBuilder()).append(packageName).append(".").append(name).toString()))
                set = set.add(typeDecl);
        } else
        {
            Iterator iter = getAccess().type().memberTypes(name).iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                TypeDecl decl = (TypeDecl)iter.next();
                if(decl.accessibleFromPackage(packageName()) && decl.typeName().equals((new StringBuilder()).append(getAccess().typeName()).append(".").append(name).toString()))
                    set = set.add(decl);
            } while(true);
        }
        return set;
    }

    public boolean isOnDemand()
    {
        ASTNode.State state = state();
        return true;
    }

    public TypeDecl lookupType(String packageName, String typeName)
    {
        ASTNode.State state = state();
        TypeDecl lookupType_String_String_value = getParent().Define_TypeDecl_lookupType(this, null, packageName, typeName);
        return lookupType_String_String_value;
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getAccessNoTransform())
            return NameType.PACKAGE_OR_TYPE_NAME;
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

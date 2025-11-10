// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StaticImportDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            ImportDecl, ASTNode, Access, SimpleSet, 
//            TypeDecl, FieldDeclaration, MethodDecl

public abstract class StaticImportDecl extends ImportDecl
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        importedTypes_String_values = null;
        importedFields_String_values = null;
        importedMethods_String_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public StaticImportDecl clone()
        throws CloneNotSupportedException
    {
        StaticImportDecl node = (StaticImportDecl)super.clone();
        node.importedTypes_String_values = null;
        node.importedFields_String_values = null;
        node.importedMethods_String_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public StaticImportDecl()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public StaticImportDecl(Access p0)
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

    public abstract TypeDecl type();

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
        Iterator iter = type().memberTypes(name).iterator();
        do
        {
            if(!iter.hasNext())
                break;
            TypeDecl decl = (TypeDecl)iter.next();
            if(decl.isStatic() && decl.accessibleFromPackage(packageName()))
                set = set.add(decl);
        } while(true);
        return set;
    }

    public SimpleSet importedFields(String name)
    {
        Object _parameters = name;
        if(importedFields_String_values == null)
            importedFields_String_values = new HashMap(4);
        if(importedFields_String_values.containsKey(_parameters))
            return (SimpleSet)importedFields_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet importedFields_String_value = importedFields_compute(name);
        if(isFinal && num == state().boundariesCrossed)
            importedFields_String_values.put(_parameters, importedFields_String_value);
        return importedFields_String_value;
    }

    private SimpleSet importedFields_compute(String name)
    {
        SimpleSet set = SimpleSet.emptySet;
        Iterator iter = type().memberFields(name).iterator();
        do
        {
            if(!iter.hasNext())
                break;
            FieldDeclaration decl = (FieldDeclaration)iter.next();
            if(decl.isStatic() && (decl.isPublic() || !decl.isPrivate() && decl.hostType().topLevelType().packageName().equals(packageName())))
                set = set.add(decl);
        } while(true);
        return set;
    }

    public Collection importedMethods(String name)
    {
        Object _parameters = name;
        if(importedMethods_String_values == null)
            importedMethods_String_values = new HashMap(4);
        if(importedMethods_String_values.containsKey(_parameters))
            return (Collection)importedMethods_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        Collection importedMethods_String_value = importedMethods_compute(name);
        if(isFinal && num == state().boundariesCrossed)
            importedMethods_String_values.put(_parameters, importedMethods_String_value);
        return importedMethods_String_value;
    }

    private Collection importedMethods_compute(String name)
    {
        Collection set = new HashSet();
        Iterator iter = type().memberMethods(name).iterator();
        do
        {
            if(!iter.hasNext())
                break;
            MethodDecl decl = (MethodDecl)iter.next();
            if(decl.isStatic() && (decl.isPublic() || !decl.isPrivate() && decl.hostType().topLevelType().packageName().equals(packageName())))
                set.add(decl);
        } while(true);
        return set;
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
    protected Map importedFields_String_values;
    protected Map importedMethods_String_values;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImportDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            ASTNode, Access, SimpleSet, TypeAccess

public abstract class ImportDecl extends ASTNode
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

    public ImportDecl clone()
        throws CloneNotSupportedException
    {
        ImportDecl node = (ImportDecl)super.clone();
        node.importedTypes_String_values = null;
        node.importedFields_String_values = null;
        node.importedMethods_String_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ImportDecl()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public ImportDecl(Access p0)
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
        return SimpleSet.emptySet;
    }

    public boolean isOnDemand()
    {
        ASTNode.State state = state();
        return false;
    }

    public String typeName()
    {
        ASTNode.State state = state();
        Access a = getAccess().lastAccess();
        String name = a.isTypeAccess() ? ((TypeAccess)a).nameWithPackage() : "";
        Access pred;
        for(; a.hasPrevExpr() && (a.prevExpr() instanceof Access); a = pred)
        {
            pred = (Access)a.prevExpr();
            if(pred.isTypeAccess())
                name = (new StringBuilder()).append(((TypeAccess)pred).nameWithPackage()).append(".").append(name).toString();
        }

        return name;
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
        return SimpleSet.emptySet;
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
        return Collections.EMPTY_LIST;
    }

    public String packageName()
    {
        ASTNode.State state = state();
        String packageName_value = getParent().Define_String_packageName(this, null);
        return packageName_value;
    }

    public boolean Define_boolean_isDest(ASTNode caller, ASTNode child)
    {
        if(caller == getAccessNoTransform())
            return false;
        else
            return getParent().Define_boolean_isDest(this, caller);
    }

    public boolean Define_boolean_isSource(ASTNode caller, ASTNode child)
    {
        if(caller == getAccessNoTransform())
            return true;
        else
            return getParent().Define_boolean_isSource(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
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

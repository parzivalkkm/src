// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BodyDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            ASTNode, SimpleSet, Variable, TypeDecl, 
//            Stmt, Parameterization, NameType

public abstract class BodyDecl extends ASTNode
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        isDAafter_Variable_values = null;
        isDUafter_Variable_values = null;
        isDAbefore_Variable_values = null;
        isDUbefore_Variable_values = null;
        typeThrowable_computed = false;
        typeThrowable_value = null;
        lookupVariable_String_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public BodyDecl clone()
        throws CloneNotSupportedException
    {
        BodyDecl node = (BodyDecl)super.clone();
        node.isDAafter_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.isDAbefore_Variable_values = null;
        node.isDUbefore_Variable_values = null;
        node.typeThrowable_computed = false;
        node.typeThrowable_value = null;
        node.lookupVariable_String_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public void collectFinally(Stmt stmt, ArrayList arraylist)
    {
    }

    public BodyDecl substitutedBodyDecl(Parameterization parTypeDecl)
    {
        throw new Error((new StringBuilder()).append("Operation substitutedBodyDecl not supported for ").append(getClass().getName()).toString());
    }

    public void jimplify1phase2()
    {
    }

    public void jimplify2()
    {
    }

    public void checkWarnings()
    {
        if(hasIllegalAnnotationSafeVarargs())
            error("@SafeVarargs is only allowed for variable arity method and constructor declarations");
    }

    public BodyDecl()
    {
        typeThrowable_computed = false;
    }

    public void init$Children()
    {
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public boolean isDAafter(Variable v)
    {
        Object _parameters = v;
        if(isDAafter_Variable_values == null)
            isDAafter_Variable_values = new HashMap(4);
        if(isDAafter_Variable_values.containsKey(_parameters))
            return ((Boolean)isDAafter_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDAafter_Variable_value = isDAafter_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDAafter_Variable_values.put(_parameters, Boolean.valueOf(isDAafter_Variable_value));
        return isDAafter_Variable_value;
    }

    private boolean isDAafter_compute(Variable v)
    {
        return true;
    }

    public boolean isDUafter(Variable v)
    {
        Object _parameters = v;
        if(isDUafter_Variable_values == null)
            isDUafter_Variable_values = new HashMap(4);
        if(isDUafter_Variable_values.containsKey(_parameters))
            return ((Boolean)isDUafter_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDUafter_Variable_value = isDUafter_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDUafter_Variable_values.put(_parameters, Boolean.valueOf(isDUafter_Variable_value));
        return isDUafter_Variable_value;
    }

    private boolean isDUafter_compute(Variable v)
    {
        return true;
    }

    public boolean declaresType(String name)
    {
        ASTNode.State state = state();
        return false;
    }

    public TypeDecl type(String name)
    {
        ASTNode.State state = state();
        return null;
    }

    public boolean addsIndentationLevel()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isVoid()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean hasAnnotationSuppressWarnings(String s)
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isDeprecated()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isEnumConstant()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean visibleTypeParameters()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean generate()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean hasAnnotationSafeVarargs()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean hasIllegalAnnotationSafeVarargs()
    {
        ASTNode.State state = state();
        return hasAnnotationSafeVarargs();
    }

    public boolean isDAbefore(Variable v)
    {
        Object _parameters = v;
        if(isDAbefore_Variable_values == null)
            isDAbefore_Variable_values = new HashMap(4);
        if(isDAbefore_Variable_values.containsKey(_parameters))
            return ((Boolean)isDAbefore_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDAbefore_Variable_value = getParent().Define_boolean_isDAbefore(this, null, v);
        if(isFinal && num == state().boundariesCrossed)
            isDAbefore_Variable_values.put(_parameters, Boolean.valueOf(isDAbefore_Variable_value));
        return isDAbefore_Variable_value;
    }

    public boolean isDUbefore(Variable v)
    {
        Object _parameters = v;
        if(isDUbefore_Variable_values == null)
            isDUbefore_Variable_values = new HashMap(4);
        if(isDUbefore_Variable_values.containsKey(_parameters))
            return ((Boolean)isDUbefore_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDUbefore_Variable_value = getParent().Define_boolean_isDUbefore(this, null, v);
        if(isFinal && num == state().boundariesCrossed)
            isDUbefore_Variable_values.put(_parameters, Boolean.valueOf(isDUbefore_Variable_value));
        return isDUbefore_Variable_value;
    }

    public TypeDecl typeThrowable()
    {
        if(typeThrowable_computed)
            return typeThrowable_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeThrowable_value = getParent().Define_TypeDecl_typeThrowable(this, null);
        if(isFinal && num == state().boundariesCrossed)
            typeThrowable_computed = true;
        return typeThrowable_value;
    }

    public Collection lookupMethod(String name)
    {
        ASTNode.State state = state();
        Collection lookupMethod_String_value = getParent().Define_Collection_lookupMethod(this, null, name);
        return lookupMethod_String_value;
    }

    public TypeDecl lookupType(String packageName, String typeName)
    {
        ASTNode.State state = state();
        TypeDecl lookupType_String_String_value = getParent().Define_TypeDecl_lookupType(this, null, packageName, typeName);
        return lookupType_String_String_value;
    }

    public SimpleSet lookupType(String name)
    {
        ASTNode.State state = state();
        SimpleSet lookupType_String_value = getParent().Define_SimpleSet_lookupType(this, null, name);
        return lookupType_String_value;
    }

    public SimpleSet lookupVariable(String name)
    {
        Object _parameters = name;
        if(lookupVariable_String_values == null)
            lookupVariable_String_values = new HashMap(4);
        if(lookupVariable_String_values.containsKey(_parameters))
            return (SimpleSet)lookupVariable_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet lookupVariable_String_value = getParent().Define_SimpleSet_lookupVariable(this, null, name);
        if(isFinal && num == state().boundariesCrossed)
            lookupVariable_String_values.put(_parameters, lookupVariable_String_value);
        return lookupVariable_String_value;
    }

    public NameType nameType()
    {
        ASTNode.State state = state();
        NameType nameType_value = getParent().Define_NameType_nameType(this, null);
        return nameType_value;
    }

    public String hostPackage()
    {
        ASTNode.State state = state();
        String hostPackage_value = getParent().Define_String_hostPackage(this, null);
        return hostPackage_value;
    }

    public TypeDecl hostType()
    {
        ASTNode.State state = state();
        TypeDecl hostType_value = getParent().Define_TypeDecl_hostType(this, null);
        return hostType_value;
    }

    public String Define_String_typeDeclIndent(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return indent();
    }

    public BodyDecl Define_BodyDecl_enclosingBodyDecl(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return this;
    }

    public ArrayList Define_ArrayList_exceptionRanges(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return null;
    }

    public boolean Define_boolean_resourcePreviouslyDeclared(ASTNode caller, ASTNode child, String name)
    {
        int i = getIndexOfChild(caller);
        return false;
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

    protected Map isDAafter_Variable_values;
    protected Map isDUafter_Variable_values;
    protected Map isDAbefore_Variable_values;
    protected Map isDUbefore_Variable_values;
    protected boolean typeThrowable_computed;
    protected TypeDecl typeThrowable_value;
    protected Map lookupVariable_String_values;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CatchClause.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            ASTNode, Block, SimpleSet, VariableScope, 
//            TypeDecl, Variable

public abstract class CatchClause extends ASTNode
    implements Cloneable, VariableScope
{

    public void flushCache()
    {
        super.flushCache();
        parameterDeclaration_String_values = null;
        typeThrowable_computed = false;
        typeThrowable_value = null;
        lookupVariable_String_values = null;
        reachableCatchClause_TypeDecl_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public CatchClause clone()
        throws CloneNotSupportedException
    {
        CatchClause node = (CatchClause)super.clone();
        node.parameterDeclaration_String_values = null;
        node.typeThrowable_computed = false;
        node.typeThrowable_value = null;
        node.lookupVariable_String_values = null;
        node.reachableCatchClause_TypeDecl_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public CatchClause()
    {
        typeThrowable_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public CatchClause(Block p0)
    {
        typeThrowable_computed = false;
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

    public void setBlock(Block node)
    {
        setChild(node, 0);
    }

    public Block getBlock()
    {
        return (Block)getChild(0);
    }

    public Block getBlockNoTransform()
    {
        return (Block)getChildNoTransform(0);
    }

    public boolean handles(TypeDecl exceptionType)
    {
        ASTNode.State state = state();
        return false;
    }

    public SimpleSet parameterDeclaration(String name)
    {
        Object _parameters = name;
        if(parameterDeclaration_String_values == null)
            parameterDeclaration_String_values = new HashMap(4);
        if(parameterDeclaration_String_values.containsKey(_parameters))
            return (SimpleSet)parameterDeclaration_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet parameterDeclaration_String_value = parameterDeclaration_compute(name);
        if(isFinal && num == state().boundariesCrossed)
            parameterDeclaration_String_values.put(_parameters, parameterDeclaration_String_value);
        return parameterDeclaration_String_value;
    }

    private SimpleSet parameterDeclaration_compute(String name)
    {
        return SimpleSet.emptySet;
    }

    public boolean modifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        return getBlock().modifiedInScope(var);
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

    public boolean reachableCatchClause(TypeDecl exceptionType)
    {
        Object _parameters = exceptionType;
        if(reachableCatchClause_TypeDecl_values == null)
            reachableCatchClause_TypeDecl_values = new HashMap(4);
        if(reachableCatchClause_TypeDecl_values.containsKey(_parameters))
            return ((Boolean)reachableCatchClause_TypeDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean reachableCatchClause_TypeDecl_value = getParent().Define_boolean_reachableCatchClause(this, null, exceptionType);
        if(isFinal && num == state().boundariesCrossed)
            reachableCatchClause_TypeDecl_values.put(_parameters, Boolean.valueOf(reachableCatchClause_TypeDecl_value));
        return reachableCatchClause_TypeDecl_value;
    }

    public TypeDecl hostType()
    {
        ASTNode.State state = state();
        TypeDecl hostType_value = getParent().Define_TypeDecl_hostType(this, null);
        return hostType_value;
    }

    public Collection caughtExceptions()
    {
        ASTNode.State state = state();
        Collection caughtExceptions_value = getParent().Define_Collection_TypeDecl__caughtExceptions(this, null);
        return caughtExceptions_value;
    }

    public boolean reportUnreachable()
    {
        ASTNode.State state = state();
        boolean reportUnreachable_value = getParent().Define_boolean_reportUnreachable(this, null);
        return reportUnreachable_value;
    }

    public SimpleSet Define_SimpleSet_lookupVariable(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getBlockNoTransform())
        {
            SimpleSet set = parameterDeclaration(name);
            if(!set.isEmpty())
                return set;
            else
                return lookupVariable(name);
        } else
        {
            return getParent().Define_SimpleSet_lookupVariable(this, caller, name);
        }
    }

    public CatchClause Define_CatchClause_catchClause(ASTNode caller, ASTNode child)
    {
        int i = getIndexOfChild(caller);
        return this;
    }

    public boolean Define_boolean_reportUnreachable(ASTNode caller, ASTNode child)
    {
        if(caller == getBlockNoTransform())
            return false;
        else
            return getParent().Define_boolean_reportUnreachable(this, caller);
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

    protected Map parameterDeclaration_String_values;
    protected boolean typeThrowable_computed;
    protected TypeDecl typeThrowable_value;
    protected Map lookupVariable_String_values;
    protected Map reachableCatchClause_TypeDecl_values;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Case.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.HashMap;
import java.util.Map;
import soot.jimple.Stmt;

// Referenced classes of package soot.JastAddJ:
//            Stmt, Block, Variable, Body, 
//            ASTNode, TypeDecl

public abstract class Case extends soot.JastAddJ.Stmt
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        isDAbefore_Variable_values = null;
        isDAafter_Variable_values = null;
        isDUafter_Variable_values = null;
        label_computed = false;
        label_value = null;
        bind_Case_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public Case clone()
        throws CloneNotSupportedException
    {
        Case node = (Case)super.clone();
        node.isDAbefore_Variable_values = null;
        node.isDAafter_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.label_computed = false;
        node.label_value = null;
        node.bind_Case_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public void jimplify2(Body b)
    {
        b.addLabel(label());
    }

    public Case()
    {
        label_computed = false;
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

    public abstract boolean constValue(Case case1);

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
        boolean isDAbefore_Variable_value = isDAbefore_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDAbefore_Variable_values.put(_parameters, Boolean.valueOf(isDAbefore_Variable_value));
        return isDAbefore_Variable_value;
    }

    private boolean isDAbefore_compute(Variable v)
    {
        return (getParent().getParent() instanceof Block) && ((Block)getParent().getParent()).isDAbefore(v) && super.isDAbefore(v);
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
        return isDAbefore(v);
    }

    public boolean isDUbefore(Variable v)
    {
        ASTNode.State state = state();
        return (getParent().getParent() instanceof Block) && ((Block)getParent().getParent()).isDUbefore(v) && super.isDUbefore(v);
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
        return isDUbefore(v);
    }

    public boolean reachable()
    {
        ASTNode.State state = state();
        return (getParent().getParent() instanceof Block) && ((Block)getParent().getParent()).reachable();
    }

    public Stmt label()
    {
        if(label_computed)
            return label_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        label_value = label_compute();
        if(isFinal && num == state().boundariesCrossed)
            label_computed = true;
        return label_value;
    }

    private Stmt label_compute()
    {
        return newLabel();
    }

    public boolean modifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isDefaultCase()
    {
        ASTNode.State state = state();
        return false;
    }

    public Case bind(Case c)
    {
        Object _parameters = c;
        if(bind_Case_values == null)
            bind_Case_values = new HashMap(4);
        if(bind_Case_values.containsKey(_parameters))
            return (Case)bind_Case_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        Case bind_Case_value = getParent().Define_Case_bind(this, null, c);
        if(isFinal && num == state().boundariesCrossed)
            bind_Case_values.put(_parameters, bind_Case_value);
        return bind_Case_value;
    }

    public TypeDecl switchType()
    {
        ASTNode.State state = state();
        TypeDecl switchType_value = getParent().Define_TypeDecl_switchType(this, null);
        return switchType_value;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile soot.JastAddJ.Stmt clone()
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

    protected Map isDAbefore_Variable_values;
    protected Map isDAafter_Variable_values;
    protected Map isDUafter_Variable_values;
    protected boolean label_computed;
    protected Stmt label_value;
    protected Map bind_Case_values;
}

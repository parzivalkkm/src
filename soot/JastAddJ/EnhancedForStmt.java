// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnhancedForStmt.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.jimple.IntConstant;
import soot.jimple.Stmt;

// Referenced classes of package soot.JastAddJ:
//            BranchTargetStmt, MethodDecl, ASTNode, VariableDeclaration, 
//            Expr, Stmt, BreakStmt, VariableScope, 
//            TypeDecl, ContinueStmt, Variable, Modifiers, 
//            Access, Body, BooleanType, SimpleSet, 
//            NameType

public class EnhancedForStmt extends BranchTargetStmt
    implements Cloneable, VariableScope
{

    public void flushCache()
    {
        super.flushCache();
        targetOf_ContinueStmt_values = null;
        targetOf_BreakStmt_values = null;
        canCompleteNormally_computed = false;
        isDAafter_Variable_values = null;
        isDUafter_Variable_values = null;
        cond_label_computed = false;
        cond_label_value = null;
        update_label_computed = false;
        update_label_value = null;
        end_label_computed = false;
        end_label_value = null;
        extraLocalIndex_computed = false;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public EnhancedForStmt clone()
        throws CloneNotSupportedException
    {
        EnhancedForStmt node = (EnhancedForStmt)super.clone();
        node.targetOf_ContinueStmt_values = null;
        node.targetOf_BreakStmt_values = null;
        node.canCompleteNormally_computed = false;
        node.isDAafter_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.cond_label_computed = false;
        node.cond_label_value = null;
        node.update_label_computed = false;
        node.update_label_value = null;
        node.end_label_computed = false;
        node.end_label_value = null;
        node.extraLocalIndex_computed = false;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public EnhancedForStmt copy()
    {
        try
        {
            EnhancedForStmt node = clone();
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

    public EnhancedForStmt fullCopy()
    {
        EnhancedForStmt tree = copy();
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
        if(!getExpr().type().isArrayDecl() && !getExpr().type().isIterable())
            error((new StringBuilder()).append("type ").append(getExpr().type().name()).append(" of expression in foreach is neither array type nor java.lang.Iterable").toString());
        else
        if(getExpr().type().isArrayDecl() && !getExpr().type().componentType().assignConversionTo(getVariableDeclaration().type(), null))
            error((new StringBuilder()).append("parameter of type ").append(getVariableDeclaration().type().typeName()).append(" can not be assigned an element of type ").append(getExpr().type().componentType().typeName()).toString());
        else
        if(getExpr().type().isIterable() && !getExpr().type().isUnknown())
        {
            MethodDecl iterator = (MethodDecl)getExpr().type().memberMethods("iterator").iterator().next();
            MethodDecl next = (MethodDecl)iterator.type().memberMethods("next").iterator().next();
            TypeDecl componentType = next.type();
            if(!componentType.assignConversionTo(getVariableDeclaration().type(), null))
                error((new StringBuilder()).append("parameter of type ").append(getVariableDeclaration().type().typeName()).append(" can not be assigned an element of type ").append(componentType.typeName()).toString());
        }
    }

    public void toString(StringBuffer s)
    {
        s.append(indent());
        s.append("for (");
        getVariableDeclaration().getModifiers().toString(s);
        getVariableDeclaration().getTypeAccess().toString(s);
        s.append((new StringBuilder()).append(" ").append(getVariableDeclaration().name()).toString());
        s.append(" : ");
        getExpr().toString(s);
        s.append(") ");
        getStmt().toString(s);
    }

    public void jimplify2(Body b)
    {
        if(getExpr().type().isArrayDecl())
        {
            soot.Local array = asLocal(b, getExpr().eval(b));
            soot.Local index = asLocal(b, IntConstant.v(0));
            soot.Local parameter = b.newLocal(getVariableDeclaration().name(), getVariableDeclaration().type().getSootType());
            getVariableDeclaration().local = parameter;
            b.setLine(this);
            b.addLabel(cond_label());
            b.add(b.newIfStmt(b.newGeExpr(asImmediate(b, index), asImmediate(b, b.newLengthExpr(asImmediate(b, array), this)), this), end_label(), this));
            b.add(b.newAssignStmt(parameter, asRValue(b, getExpr().type().elementType().emitCastTo(b, asLocal(b, b.newArrayRef(array, index, this)), getVariableDeclaration().type(), this)), this));
            getStmt().jimplify2(b);
            b.addLabel(update_label());
            b.add(b.newAssignStmt(index, b.newAddExpr(index, IntConstant.v(1), this), this));
            b.add(b.newGotoStmt(cond_label(), this));
            b.addLabel(end_label());
        } else
        {
            soot.Local iterator = asLocal(b, b.newInterfaceInvokeExpr(asLocal(b, getExpr().eval(b)), iteratorMethod().sootRef(), new ArrayList(), this));
            soot.Local parameter = b.newLocal(getVariableDeclaration().name(), getVariableDeclaration().type().getSootType());
            getVariableDeclaration().local = parameter;
            b.addLabel(cond_label());
            b.add(b.newIfStmt(b.newEqExpr(asImmediate(b, b.newInterfaceInvokeExpr(iterator, hasNextMethod().sootRef(), new ArrayList(), this)), BooleanType.emitConstant(false), this), end_label(), this));
            b.add(b.newAssignStmt(parameter, nextMethod().type().emitCastTo(b, b.newInterfaceInvokeExpr(iterator, nextMethod().sootRef(), new ArrayList(), this), getVariableDeclaration().type(), this), this));
            getStmt().jimplify2(b);
            b.addLabel(update_label());
            b.add(b.newGotoStmt(cond_label(), this));
            b.addLabel(end_label());
        }
    }

    private MethodDecl iteratorMethod()
    {
        TypeDecl typeDecl = lookupType("java.lang", "Iterable");
        for(Iterator iter = typeDecl.memberMethods("iterator").iterator(); iter.hasNext();)
        {
            MethodDecl m = (MethodDecl)iter.next();
            if(m.getNumParameter() == 0)
                return m;
        }

        throw new Error("Could not find java.lang.Iterable.iterator()");
    }

    private MethodDecl hasNextMethod()
    {
        TypeDecl typeDecl = lookupType("java.util", "Iterator");
        for(Iterator iter = typeDecl.memberMethods("hasNext").iterator(); iter.hasNext();)
        {
            MethodDecl m = (MethodDecl)iter.next();
            if(m.getNumParameter() == 0)
                return m;
        }

        throw new Error("Could not find java.util.Collection.hasNext()");
    }

    private MethodDecl nextMethod()
    {
        TypeDecl typeDecl = lookupType("java.util", "Iterator");
        for(Iterator iter = typeDecl.memberMethods("next").iterator(); iter.hasNext();)
        {
            MethodDecl m = (MethodDecl)iter.next();
            if(m.getNumParameter() == 0)
                return m;
        }

        throw new Error("Could not find java.util.Collection.next()");
    }

    public EnhancedForStmt()
    {
        canCompleteNormally_computed = false;
        cond_label_computed = false;
        update_label_computed = false;
        end_label_computed = false;
        extraLocalIndex_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[3];
    }

    public EnhancedForStmt(VariableDeclaration p0, Expr p1, soot.JastAddJ.Stmt p2)
    {
        canCompleteNormally_computed = false;
        cond_label_computed = false;
        update_label_computed = false;
        end_label_computed = false;
        extraLocalIndex_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setChild(p2, 2);
    }

    protected int numChildren()
    {
        return 3;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setVariableDeclaration(VariableDeclaration node)
    {
        setChild(node, 0);
    }

    public VariableDeclaration getVariableDeclaration()
    {
        return (VariableDeclaration)getChild(0);
    }

    public VariableDeclaration getVariableDeclarationNoTransform()
    {
        return (VariableDeclaration)getChildNoTransform(0);
    }

    public void setExpr(Expr node)
    {
        setChild(node, 1);
    }

    public Expr getExpr()
    {
        return (Expr)getChild(1);
    }

    public Expr getExprNoTransform()
    {
        return (Expr)getChildNoTransform(1);
    }

    public void setStmt(soot.JastAddJ.Stmt node)
    {
        setChild(node, 2);
    }

    public soot.JastAddJ.Stmt getStmt()
    {
        return (soot.JastAddJ.Stmt)getChild(2);
    }

    public soot.JastAddJ.Stmt getStmtNoTransform()
    {
        return (soot.JastAddJ.Stmt)getChildNoTransform(2);
    }

    public SimpleSet localLookupVariable(String name)
    {
        ASTNode.State state = state();
        if(getVariableDeclaration().name().equals(name))
            return SimpleSet.emptySet.add(getVariableDeclaration());
        else
            return lookupVariable(name);
    }

    public boolean targetOf(ContinueStmt stmt)
    {
        Object _parameters = stmt;
        if(targetOf_ContinueStmt_values == null)
            targetOf_ContinueStmt_values = new HashMap(4);
        if(targetOf_ContinueStmt_values.containsKey(_parameters))
            return ((Boolean)targetOf_ContinueStmt_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean targetOf_ContinueStmt_value = targetOf_compute(stmt);
        if(isFinal && num == state().boundariesCrossed)
            targetOf_ContinueStmt_values.put(_parameters, Boolean.valueOf(targetOf_ContinueStmt_value));
        return targetOf_ContinueStmt_value;
    }

    private boolean targetOf_compute(ContinueStmt stmt)
    {
        return !stmt.hasLabel();
    }

    public boolean targetOf(BreakStmt stmt)
    {
        Object _parameters = stmt;
        if(targetOf_BreakStmt_values == null)
            targetOf_BreakStmt_values = new HashMap(4);
        if(targetOf_BreakStmt_values.containsKey(_parameters))
            return ((Boolean)targetOf_BreakStmt_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean targetOf_BreakStmt_value = targetOf_compute(stmt);
        if(isFinal && num == state().boundariesCrossed)
            targetOf_BreakStmt_values.put(_parameters, Boolean.valueOf(targetOf_BreakStmt_value));
        return targetOf_BreakStmt_value;
    }

    private boolean targetOf_compute(BreakStmt stmt)
    {
        return !stmt.hasLabel();
    }

    public boolean canCompleteNormally()
    {
        if(canCompleteNormally_computed)
            return canCompleteNormally_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        canCompleteNormally_value = canCompleteNormally_compute();
        if(isFinal && num == state().boundariesCrossed)
            canCompleteNormally_computed = true;
        return canCompleteNormally_value;
    }

    private boolean canCompleteNormally_compute()
    {
        return reachable();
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
        return getExpr().isDAafter(v);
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
        if(!getExpr().isDUafter(v))
            return false;
        for(Iterator iter = targetBreaks().iterator(); iter.hasNext();)
        {
            BreakStmt stmt = (BreakStmt)iter.next();
            if(!stmt.isDUafterReachedFinallyBlocks(v))
                return false;
        }

        return true;
    }

    public boolean continueLabel()
    {
        ASTNode.State state = state();
        return true;
    }

    public Stmt cond_label()
    {
        if(cond_label_computed)
            return cond_label_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        cond_label_value = cond_label_compute();
        if(isFinal && num == state().boundariesCrossed)
            cond_label_computed = true;
        return cond_label_value;
    }

    private Stmt cond_label_compute()
    {
        return newLabel();
    }

    public Stmt update_label()
    {
        if(update_label_computed)
            return update_label_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        update_label_value = update_label_compute();
        if(isFinal && num == state().boundariesCrossed)
            update_label_computed = true;
        return update_label_value;
    }

    private Stmt update_label_compute()
    {
        return newLabel();
    }

    public Stmt end_label()
    {
        if(end_label_computed)
            return end_label_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        end_label_value = end_label_compute();
        if(isFinal && num == state().boundariesCrossed)
            end_label_computed = true;
        return end_label_value;
    }

    private Stmt end_label_compute()
    {
        return newLabel();
    }

    public int extraLocalIndex()
    {
        if(extraLocalIndex_computed)
            return extraLocalIndex_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        extraLocalIndex_value = extraLocalIndex_compute();
        if(isFinal && num == state().boundariesCrossed)
            extraLocalIndex_computed = true;
        return extraLocalIndex_value;
    }

    private int extraLocalIndex_compute()
    {
        return localNum();
    }

    public Stmt break_label()
    {
        ASTNode.State state = state();
        return end_label();
    }

    public Stmt continue_label()
    {
        ASTNode.State state = state();
        return update_label();
    }

    public boolean modifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        return getStmt().modifiedInScope(var);
    }

    public SimpleSet lookupVariable(String name)
    {
        ASTNode.State state = state();
        SimpleSet lookupVariable_String_value = getParent().Define_SimpleSet_lookupVariable(this, null, name);
        return lookupVariable_String_value;
    }

    public SimpleSet Define_SimpleSet_lookupVariable(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getStmtNoTransform())
            return localLookupVariable(name);
        if(caller == getExprNoTransform())
            return localLookupVariable(name);
        if(caller == getVariableDeclarationNoTransform())
            return localLookupVariable(name);
        else
            return getParent().Define_SimpleSet_lookupVariable(this, caller, name);
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getVariableDeclarationNoTransform())
            return NameType.TYPE_NAME;
        else
            return getParent().Define_NameType_nameType(this, caller);
    }

    public VariableScope Define_VariableScope_outerScope(ASTNode caller, ASTNode child)
    {
        if(caller == getStmtNoTransform())
            return this;
        if(caller == getExprNoTransform())
            return this;
        if(caller == getVariableDeclarationNoTransform())
            return this;
        else
            return getParent().Define_VariableScope_outerScope(this, caller);
    }

    public boolean Define_boolean_isMethodParameter(ASTNode caller, ASTNode child)
    {
        if(caller == getVariableDeclarationNoTransform())
            return false;
        else
            return getParent().Define_boolean_isMethodParameter(this, caller);
    }

    public boolean Define_boolean_isConstructorParameter(ASTNode caller, ASTNode child)
    {
        if(caller == getVariableDeclarationNoTransform())
            return false;
        else
            return getParent().Define_boolean_isConstructorParameter(this, caller);
    }

    public boolean Define_boolean_isExceptionHandlerParameter(ASTNode caller, ASTNode child)
    {
        if(caller == getVariableDeclarationNoTransform())
            return false;
        else
            return getParent().Define_boolean_isExceptionHandlerParameter(this, caller);
    }

    public boolean Define_boolean_reachable(ASTNode caller, ASTNode child)
    {
        if(caller == getStmtNoTransform())
            return reachable();
        else
            return getParent().Define_boolean_reachable(this, caller);
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getStmtNoTransform())
            return getExpr().isDAafter(v);
        if(caller == getExprNoTransform())
            return v == getVariableDeclaration() || isDAbefore(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getStmtNoTransform())
            return getExpr().isDUafter(v);
        if(caller == getExprNoTransform())
            return v != getVariableDeclaration() && isDUbefore(v);
        else
            return getParent().Define_boolean_isDUbefore(this, caller, v);
    }

    public boolean Define_boolean_insideLoop(ASTNode caller, ASTNode child)
    {
        if(caller == getStmtNoTransform())
            return true;
        else
            return getParent().Define_boolean_insideLoop(this, caller);
    }

    public int Define_int_localNum(ASTNode caller, ASTNode child)
    {
        if(caller == getStmtNoTransform())
            return getVariableDeclaration().localNum() + getVariableDeclaration().type().size();
        if(caller == getVariableDeclarationNoTransform())
            return localNum() + (getExpr().type().isArrayDecl() ? 2 : 1);
        else
            return getParent().Define_int_localNum(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile BranchTargetStmt clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile soot.JastAddJ.Stmt clone()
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

    protected Map targetOf_ContinueStmt_values;
    protected Map targetOf_BreakStmt_values;
    protected boolean canCompleteNormally_computed;
    protected boolean canCompleteNormally_value;
    protected Map isDAafter_Variable_values;
    protected Map isDUafter_Variable_values;
    protected boolean cond_label_computed;
    protected Stmt cond_label_value;
    protected boolean update_label_computed;
    protected Stmt update_label_value;
    protected boolean end_label_computed;
    protected Stmt end_label_value;
    protected boolean extraLocalIndex_computed;
    protected int extraLocalIndex_value;
}

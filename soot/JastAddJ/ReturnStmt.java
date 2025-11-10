// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReturnStmt.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.Local;

// Referenced classes of package soot.JastAddJ:
//            Stmt, Opt, InstanceInitializer, StaticInitializer, 
//            FinallyHost, ASTNode, Expr, SynchronizedStmt, 
//            TypeDecl, Variable, Body

public class ReturnStmt extends Stmt
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        finallyList_computed = false;
        finallyList_value = null;
        isDAafter_Variable_values = null;
        isDUafterReachedFinallyBlocks_Variable_values = null;
        isDAafterReachedFinallyBlocks_Variable_values = null;
        isDUafter_Variable_values = null;
        canCompleteNormally_computed = false;
        inSynchronizedBlock_computed = false;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ReturnStmt clone()
        throws CloneNotSupportedException
    {
        ReturnStmt node = (ReturnStmt)super.clone();
        node.finallyList_computed = false;
        node.finallyList_value = null;
        node.isDAafter_Variable_values = null;
        node.isDUafterReachedFinallyBlocks_Variable_values = null;
        node.isDAafterReachedFinallyBlocks_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.canCompleteNormally_computed = false;
        node.inSynchronizedBlock_computed = false;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ReturnStmt copy()
    {
        try
        {
            ReturnStmt node = clone();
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

    public ReturnStmt fullCopy()
    {
        ReturnStmt tree = copy();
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

    public void collectBranches(Collection c)
    {
        c.add(this);
    }

    public ReturnStmt(Expr expr)
    {
        this(new Opt(expr));
    }

    public void toString(StringBuffer s)
    {
        s.append(indent());
        s.append("return ");
        if(hasResult())
            getResult().toString(s);
        s.append(";");
    }

    public void typeCheck()
    {
        if(hasResult() && !returnType().isVoid() && !getResult().type().assignConversionTo(returnType(), getResult()))
            error((new StringBuilder()).append("return value must be an instance of ").append(returnType().typeName()).append(" which ").append(getResult().type().typeName()).append(" is not").toString());
        if(returnType().isVoid() && hasResult())
            error("return stmt may not have an expression in void methods");
        if(!returnType().isVoid() && !hasResult())
            error("return stmt must have an expression in non void methods");
        if((enclosingBodyDecl() instanceof InstanceInitializer) || (enclosingBodyDecl() instanceof StaticInitializer))
            error("Initializers may not return");
    }

    public void jimplify2(Body b)
    {
        if(hasResult())
        {
            TypeDecl type = returnType();
            if(type.isVoid())
                throw new Error("Can not return a value from a void body");
            Local local = asLocal(b, getResult().type().emitCastTo(b, getResult().eval(b), type, getResult()), type.getSootType());
            ArrayList list = exceptionRanges();
            if(!inSynchronizedBlock())
                endExceptionRange(b, list);
            FinallyHost stmt;
            for(Iterator iter = finallyList().iterator(); iter.hasNext(); stmt.emitFinallyCode(b))
                stmt = (FinallyHost)iter.next();

            b.setLine(this);
            if(inSynchronizedBlock())
                endExceptionRange(b, list);
            b.add(b.newReturnStmt(local, this));
            beginExceptionRange(b, list);
        } else
        {
            ArrayList list = exceptionRanges();
            if(!inSynchronizedBlock())
                endExceptionRange(b, list);
            FinallyHost stmt;
            for(Iterator iter = finallyList().iterator(); iter.hasNext(); stmt.emitFinallyCode(b))
                stmt = (FinallyHost)iter.next();

            b.setLine(this);
            if(inSynchronizedBlock())
                endExceptionRange(b, list);
            b.add(b.newReturnVoidStmt(this));
            beginExceptionRange(b, list);
        }
    }

    public ReturnStmt()
    {
        finallyList_computed = false;
        canCompleteNormally_computed = false;
        inSynchronizedBlock_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
        setChild(new Opt(), 0);
    }

    public ReturnStmt(Opt p0)
    {
        finallyList_computed = false;
        canCompleteNormally_computed = false;
        inSynchronizedBlock_computed = false;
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

    public void setResultOpt(Opt opt)
    {
        setChild(opt, 0);
    }

    public boolean hasResult()
    {
        return getResultOpt().getNumChild() != 0;
    }

    public Expr getResult()
    {
        return (Expr)getResultOpt().getChild(0);
    }

    public void setResult(Expr node)
    {
        getResultOpt().setChild(node, 0);
    }

    public Opt getResultOpt()
    {
        return (Opt)getChild(0);
    }

    public Opt getResultOptNoTransform()
    {
        return (Opt)getChildNoTransform(0);
    }

    public ArrayList finallyList()
    {
        if(finallyList_computed)
            return finallyList_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        finallyList_value = finallyList_compute();
        if(isFinal && num == state().boundariesCrossed)
            finallyList_computed = true;
        return finallyList_value;
    }

    private ArrayList finallyList_compute()
    {
        ArrayList list = new ArrayList();
        collectFinally(this, list);
        return list;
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

    public boolean isDUafterReachedFinallyBlocks(Variable v)
    {
        Object _parameters = v;
        if(isDUafterReachedFinallyBlocks_Variable_values == null)
            isDUafterReachedFinallyBlocks_Variable_values = new HashMap(4);
        if(isDUafterReachedFinallyBlocks_Variable_values.containsKey(_parameters))
            return ((Boolean)isDUafterReachedFinallyBlocks_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDUafterReachedFinallyBlocks_Variable_value = isDUafterReachedFinallyBlocks_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDUafterReachedFinallyBlocks_Variable_values.put(_parameters, Boolean.valueOf(isDUafterReachedFinallyBlocks_Variable_value));
        return isDUafterReachedFinallyBlocks_Variable_value;
    }

    private boolean isDUafterReachedFinallyBlocks_compute(Variable v)
    {
        if(!isDUbefore(v) && finallyList().isEmpty())
            return false;
        for(Iterator iter = finallyList().iterator(); iter.hasNext();)
        {
            FinallyHost f = (FinallyHost)iter.next();
            if(!f.isDUafterFinally(v))
                return false;
        }

        return true;
    }

    public boolean isDAafterReachedFinallyBlocks(Variable v)
    {
        Object _parameters = v;
        if(isDAafterReachedFinallyBlocks_Variable_values == null)
            isDAafterReachedFinallyBlocks_Variable_values = new HashMap(4);
        if(isDAafterReachedFinallyBlocks_Variable_values.containsKey(_parameters))
            return ((Boolean)isDAafterReachedFinallyBlocks_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDAafterReachedFinallyBlocks_Variable_value = isDAafterReachedFinallyBlocks_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDAafterReachedFinallyBlocks_Variable_values.put(_parameters, Boolean.valueOf(isDAafterReachedFinallyBlocks_Variable_value));
        return isDAafterReachedFinallyBlocks_Variable_value;
    }

    private boolean isDAafterReachedFinallyBlocks_compute(Variable v)
    {
        if(hasResult() ? getResult().isDAafter(v) : isDAbefore(v))
            return true;
        if(finallyList().isEmpty())
            return false;
        for(Iterator iter = finallyList().iterator(); iter.hasNext();)
        {
            FinallyHost f = (FinallyHost)iter.next();
            if(!f.isDAafterFinally(v))
                return false;
        }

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
        return false;
    }

    public boolean inSynchronizedBlock()
    {
        if(inSynchronizedBlock_computed)
            return inSynchronizedBlock_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        inSynchronizedBlock_value = inSynchronizedBlock_compute();
        if(isFinal && num == state().boundariesCrossed)
            inSynchronizedBlock_computed = true;
        return inSynchronizedBlock_value;
    }

    private boolean inSynchronizedBlock_compute()
    {
        return !finallyList().isEmpty() && (finallyList().iterator().next() instanceof SynchronizedStmt);
    }

    public boolean modifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        return false;
    }

    public TypeDecl returnType()
    {
        ASTNode.State state = state();
        TypeDecl returnType_value = getParent().Define_TypeDecl_returnType(this, null);
        return returnType_value;
    }

    public ArrayList exceptionRanges()
    {
        ASTNode.State state = state();
        ArrayList exceptionRanges_value = getParent().Define_ArrayList_exceptionRanges(this, null);
        return exceptionRanges_value;
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getResultOptNoTransform())
            return isDAbefore(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getResultOptNoTransform())
            return isDUbefore(v);
        else
            return getParent().Define_boolean_isDUbefore(this, caller, v);
    }

    public TypeDecl Define_TypeDecl_assignConvertedType(ASTNode caller, ASTNode child)
    {
        if(caller == getResultOptNoTransform())
            return returnType();
        else
            return getParent().Define_TypeDecl_assignConvertedType(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile Stmt clone()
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

    protected boolean finallyList_computed;
    protected ArrayList finallyList_value;
    protected Map isDAafter_Variable_values;
    protected Map isDUafterReachedFinallyBlocks_Variable_values;
    protected Map isDAafterReachedFinallyBlocks_Variable_values;
    protected Map isDUafter_Variable_values;
    protected boolean canCompleteNormally_computed;
    protected boolean canCompleteNormally_value;
    protected boolean inSynchronizedBlock_computed;
    protected boolean inSynchronizedBlock_value;
}

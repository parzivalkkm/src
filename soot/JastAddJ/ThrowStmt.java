// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThrowStmt.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            Stmt, ASTNode, Expr, TypeDecl, 
//            Variable, Body

public class ThrowStmt extends Stmt
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        isDAafter_Variable_values = null;
        isDUafter_Variable_values = null;
        canCompleteNormally_computed = false;
        typeNullPointerException_computed = false;
        typeNullPointerException_value = null;
        handlesException_TypeDecl_values = null;
        typeThrowable_computed = false;
        typeThrowable_value = null;
        typeNull_computed = false;
        typeNull_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ThrowStmt clone()
        throws CloneNotSupportedException
    {
        ThrowStmt node = (ThrowStmt)super.clone();
        node.isDAafter_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.canCompleteNormally_computed = false;
        node.typeNullPointerException_computed = false;
        node.typeNullPointerException_value = null;
        node.handlesException_TypeDecl_values = null;
        node.typeThrowable_computed = false;
        node.typeThrowable_value = null;
        node.typeNull_computed = false;
        node.typeNull_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ThrowStmt copy()
    {
        try
        {
            ThrowStmt node = clone();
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

    public ThrowStmt fullCopy()
    {
        ThrowStmt tree = copy();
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

    protected void collectExceptions(Collection c, ASTNode target)
    {
        super.collectExceptions(c, target);
        TypeDecl exceptionType = getExpr().type();
        if(exceptionType == typeNull())
            exceptionType = typeNullPointerException();
        c.add(exceptionType);
    }

    public void toString(StringBuffer s)
    {
        s.append(indent());
        s.append("throw ");
        getExpr().toString(s);
        s.append(";");
    }

    public void typeCheck()
    {
        if(!getExpr().type().instanceOf(typeThrowable()))
            error("*** The thrown expression must extend Throwable");
    }

    public void jimplify2(Body b)
    {
        b.setLine(this);
        b.add(b.newThrowStmt(asImmediate(b, getExpr().eval(b)), this));
    }

    public ThrowStmt()
    {
        canCompleteNormally_computed = false;
        typeNullPointerException_computed = false;
        typeThrowable_computed = false;
        typeNull_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public ThrowStmt(Expr p0)
    {
        canCompleteNormally_computed = false;
        typeNullPointerException_computed = false;
        typeThrowable_computed = false;
        typeNull_computed = false;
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

    public void setExpr(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getExpr()
    {
        return (Expr)getChild(0);
    }

    public Expr getExprNoTransform()
    {
        return (Expr)getChildNoTransform(0);
    }

    public void exceptionHandling()
    {
        Collection exceptionTypes = getExpr().throwTypes();
        Iterator iterator = exceptionTypes.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TypeDecl exceptionType = (TypeDecl)iterator.next();
            if(exceptionType == typeNull())
                exceptionType = typeNullPointerException();
            if(!handlesException(exceptionType))
                error((new StringBuilder()).append("").append(this).append(" throws uncaught exception ").append(exceptionType.fullName()).toString());
        } while(true);
    }

    protected boolean reachedException(TypeDecl catchType)
    {
        Collection exceptionTypes = getExpr().throwTypes();
        boolean reached = false;
        Iterator iterator = exceptionTypes.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TypeDecl exceptionType = (TypeDecl)iterator.next();
            if(exceptionType == typeNull())
                exceptionType = typeNullPointerException();
            if(catchType.mayCatch(exceptionType))
            {
                reached = true;
                break;
            }
            if(!super.reachedException(catchType))
                continue;
            reached = true;
            break;
        } while(true);
        return reached;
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

    public boolean modifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        return false;
    }

    public TypeDecl typeNullPointerException()
    {
        if(typeNullPointerException_computed)
            return typeNullPointerException_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeNullPointerException_value = getParent().Define_TypeDecl_typeNullPointerException(this, null);
        if(isFinal && num == state().boundariesCrossed)
            typeNullPointerException_computed = true;
        return typeNullPointerException_value;
    }

    public boolean handlesException(TypeDecl exceptionType)
    {
        Object _parameters = exceptionType;
        if(handlesException_TypeDecl_values == null)
            handlesException_TypeDecl_values = new HashMap(4);
        if(handlesException_TypeDecl_values.containsKey(_parameters))
            return ((Boolean)handlesException_TypeDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean handlesException_TypeDecl_value = getParent().Define_boolean_handlesException(this, null, exceptionType);
        if(isFinal && num == state().boundariesCrossed)
            handlesException_TypeDecl_values.put(_parameters, Boolean.valueOf(handlesException_TypeDecl_value));
        return handlesException_TypeDecl_value;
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

    public TypeDecl typeNull()
    {
        if(typeNull_computed)
            return typeNull_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeNull_value = getParent().Define_TypeDecl_typeNull(this, null);
        if(isFinal && num == state().boundariesCrossed)
            typeNull_computed = true;
        return typeNull_value;
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getExprNoTransform())
            return isDAbefore(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getExprNoTransform())
            return isDUbefore(v);
        else
            return getParent().Define_boolean_isDUbefore(this, caller, v);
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

    protected Map isDAafter_Variable_values;
    protected Map isDUafter_Variable_values;
    protected boolean canCompleteNormally_computed;
    protected boolean canCompleteNormally_value;
    protected boolean typeNullPointerException_computed;
    protected TypeDecl typeNullPointerException_value;
    protected Map handlesException_TypeDecl_values;
    protected boolean typeThrowable_computed;
    protected TypeDecl typeThrowable_value;
    protected boolean typeNull_computed;
    protected TypeDecl typeNull_value;
}

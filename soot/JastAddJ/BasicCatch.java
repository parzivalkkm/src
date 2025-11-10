// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasicCatch.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.HashMap;
import java.util.Map;
import soot.jimple.Stmt;

// Referenced classes of package soot.JastAddJ:
//            CatchClause, ASTNode, ParameterDeclaration, Block, 
//            SimpleSet, TypeDecl, Body, NameType, 
//            VariableScope, Variable

public class BasicCatch extends CatchClause
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        parameterDeclaration_String_values = null;
        label_computed = false;
        label_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public BasicCatch clone()
        throws CloneNotSupportedException
    {
        BasicCatch node = (BasicCatch)super.clone();
        node.parameterDeclaration_String_values = null;
        node.label_computed = false;
        node.label_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public BasicCatch copy()
    {
        try
        {
            BasicCatch node = clone();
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

    public BasicCatch fullCopy()
    {
        BasicCatch tree = copy();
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

    public void toString(StringBuffer s)
    {
        s.append("catch (");
        getParameter().toString(s);
        s.append(") ");
        getBlock().toString(s);
    }

    public void typeCheck()
    {
        if(!getParameter().type().instanceOf(typeThrowable()))
            error("*** The catch variable must extend Throwable");
    }

    public void jimplify2(Body b)
    {
        b.addLabel(label());
        soot.Local local = b.newLocal(getParameter().name(), getParameter().type().getSootType());
        b.setLine(this);
        b.add(b.newIdentityStmt(local, b.newCaughtExceptionRef(getParameter()), this));
        getParameter().local = local;
        getBlock().jimplify2(b);
    }

    void checkUnreachableStmt()
    {
        if(!getBlock().reachable() && reportUnreachable())
            error((new StringBuilder()).append("the exception ").append(getParameter().type().fullName()).append(" is not thrown in the body of the try statement").toString());
    }

    public BasicCatch()
    {
        label_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public BasicCatch(ParameterDeclaration p0, Block p1)
    {
        label_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
    }

    protected int numChildren()
    {
        return 2;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setParameter(ParameterDeclaration node)
    {
        setChild(node, 0);
    }

    public ParameterDeclaration getParameter()
    {
        return (ParameterDeclaration)getChild(0);
    }

    public ParameterDeclaration getParameterNoTransform()
    {
        return (ParameterDeclaration)getChildNoTransform(0);
    }

    public void setBlock(Block node)
    {
        setChild(node, 1);
    }

    public Block getBlock()
    {
        return (Block)getChild(1);
    }

    public Block getBlockNoTransform()
    {
        return (Block)getChildNoTransform(1);
    }

    public boolean handles(TypeDecl exceptionType)
    {
        ASTNode.State state = state();
        return !getParameter().type().isUnknown() && exceptionType.instanceOf(getParameter().type());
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
        return ((SimpleSet) (getParameter().name().equals(name) ? getParameter() : SimpleSet.emptySet));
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

    public SimpleSet Define_SimpleSet_lookupVariable(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getParameterNoTransform())
            return parameterDeclaration(name);
        else
            return super.Define_SimpleSet_lookupVariable(caller, child, name);
    }

    public VariableScope Define_VariableScope_outerScope(ASTNode caller, ASTNode child)
    {
        if(caller == getParameterNoTransform())
            return this;
        else
            return getParent().Define_VariableScope_outerScope(this, caller);
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getParameterNoTransform())
            return NameType.TYPE_NAME;
        else
            return getParent().Define_NameType_nameType(this, caller);
    }

    public boolean Define_boolean_reachable(ASTNode caller, ASTNode child)
    {
        if(caller == getBlockNoTransform())
            return reachableCatchClause(getParameter().type());
        else
            return getParent().Define_boolean_reachable(this, caller);
    }

    public boolean Define_boolean_isMethodParameter(ASTNode caller, ASTNode child)
    {
        if(caller == getParameterNoTransform())
            return false;
        else
            return getParent().Define_boolean_isMethodParameter(this, caller);
    }

    public boolean Define_boolean_isConstructorParameter(ASTNode caller, ASTNode child)
    {
        if(caller == getParameterNoTransform())
            return false;
        else
            return getParent().Define_boolean_isConstructorParameter(this, caller);
    }

    public boolean Define_boolean_isExceptionHandlerParameter(ASTNode caller, ASTNode child)
    {
        if(caller == getParameterNoTransform())
            return true;
        else
            return getParent().Define_boolean_isExceptionHandlerParameter(this, caller);
    }

    public boolean Define_boolean_variableArityValid(ASTNode caller, ASTNode child)
    {
        if(caller == getParameterNoTransform())
            return false;
        else
            return getParent().Define_boolean_variableArityValid(this, caller);
    }

    public boolean Define_boolean_inhModifiedInScope(ASTNode caller, ASTNode child, Variable var)
    {
        if(caller == getParameterNoTransform())
            return getBlock().modifiedInScope(var);
        else
            return getParent().Define_boolean_inhModifiedInScope(this, caller, var);
    }

    public boolean Define_boolean_isCatchParam(ASTNode caller, ASTNode child)
    {
        if(caller == getParameterNoTransform())
            return true;
        else
            return getParent().Define_boolean_isCatchParam(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile CatchClause clone()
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

    protected Map parameterDeclaration_String_values;
    protected boolean label_computed;
    protected Stmt label_value;
}

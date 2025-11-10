// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiCatch.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.HashMap;
import java.util.Map;

// Referenced classes of package soot.JastAddJ:
//            CatchClause, ASTNode, CatchParameterDeclaration, Block, 
//            SimpleSet, TypeDecl, Access

public class MultiCatch extends CatchClause
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        parameterDeclaration_String_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public MultiCatch clone()
        throws CloneNotSupportedException
    {
        MultiCatch node = (MultiCatch)super.clone();
        node.parameterDeclaration_String_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public MultiCatch copy()
    {
        try
        {
            MultiCatch node = clone();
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

    public MultiCatch fullCopy()
    {
        MultiCatch tree = copy();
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

    public void toString(StringBuffer sb)
    {
        sb.append("catch (");
        getParameter().toString(sb);
        sb.append(") ");
        getBlock().toString(sb);
    }

    void checkUnreachableStmt()
    {
        if(!getBlock().reachable() && reportUnreachable())
            error((new StringBuilder()).append("the exception ").append(getParameter().type().fullName()).append(" is not thrown in the body of the try statement").toString());
    }

    public MultiCatch()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public MultiCatch(CatchParameterDeclaration p0, Block p1)
    {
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

    public void setParameter(CatchParameterDeclaration node)
    {
        setChild(node, 0);
    }

    public CatchParameterDeclaration getParameter()
    {
        return (CatchParameterDeclaration)getChild(0);
    }

    public CatchParameterDeclaration getParameterNoTransform()
    {
        return (CatchParameterDeclaration)getChildNoTransform(0);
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

    public boolean handles(TypeDecl exceptionType)
    {
        ASTNode.State state = state();
        CatchParameterDeclaration param = getParameter();
        for(int i = 0; i < param.getNumTypeAccess(); i++)
        {
            TypeDecl type = param.getTypeAccess(i).type();
            if(!type.isUnknown() && exceptionType.instanceOf(type))
                return true;
        }

        return false;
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

    public SimpleSet Define_SimpleSet_lookupVariable(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getParameterNoTransform())
            return parameterDeclaration(name);
        else
            return super.Define_SimpleSet_lookupVariable(caller, child, name);
    }

    public boolean Define_boolean_reachable(ASTNode caller, ASTNode child)
    {
        if(caller == getBlockNoTransform())
        {
            boolean anyReachable = false;
            CatchParameterDeclaration param = getParameter();
            for(int i = 0; i < param.getNumTypeAccess(); i++)
            {
                TypeDecl type = param.getTypeAccess(i).type();
                if(!reachableCatchClause(type))
                    error((new StringBuilder()).append("The exception type ").append(type.fullName()).append(" can not be caught by this multi-catch clause").toString());
                else
                    anyReachable = true;
            }

            return anyReachable;
        } else
        {
            return getParent().Define_boolean_reachable(this, caller);
        }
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
}

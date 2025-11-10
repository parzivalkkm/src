// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstanceInitializer.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            BodyDecl, ASTNode, Block, TypeDecl, 
//            ConstructorDecl, Variable

public class InstanceInitializer extends BodyDecl
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        exceptions_computed = false;
        exceptions_value = null;
        isDAafter_Variable_values = null;
        isDUafter_Variable_values = null;
        handlesException_TypeDecl_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public InstanceInitializer clone()
        throws CloneNotSupportedException
    {
        InstanceInitializer node = (InstanceInitializer)super.clone();
        node.exceptions_computed = false;
        node.exceptions_value = null;
        node.isDAafter_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.handlesException_TypeDecl_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public InstanceInitializer copy()
    {
        try
        {
            InstanceInitializer node = clone();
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

    public InstanceInitializer fullCopy()
    {
        InstanceInitializer tree = copy();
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
        if(getBlock().getNumStmt() == 0)
        {
            return;
        } else
        {
            s.append(indent());
            getBlock().toString(s);
            return;
        }
    }

    void checkUnreachableStmt()
    {
        if(!getBlock().canCompleteNormally())
            error((new StringBuilder()).append("instance initializer in ").append(hostType().fullName()).append(" can not complete normally").toString());
    }

    public InstanceInitializer()
    {
        exceptions_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public InstanceInitializer(Block p0)
    {
        exceptions_computed = false;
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

    public Collection exceptions()
    {
        if(exceptions_computed)
            return exceptions_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        exceptions_value = exceptions_compute();
        if(isFinal && num == state().boundariesCrossed)
            exceptions_computed = true;
        return exceptions_value;
    }

    private Collection exceptions_compute()
    {
        HashSet set = new HashSet();
        collectExceptions(set, this);
        Iterator iter = set.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            TypeDecl typeDecl = (TypeDecl)iter.next();
            if(!getBlock().reachedException(typeDecl))
                iter.remove();
        } while(true);
        return set;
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
        return getBlock().isDAafter(v);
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
        return getBlock().isDUafter(v);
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

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getBlockNoTransform())
            return isDAbefore(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_handlesException(ASTNode caller, ASTNode child, TypeDecl exceptionType)
    {
        if(caller == getBlockNoTransform())
        {
            if(hostType().isAnonymous())
                return true;
            if(!exceptionType.isUncheckedException())
                return true;
            for(Iterator iter = hostType().constructors().iterator(); iter.hasNext();)
            {
                ConstructorDecl decl = (ConstructorDecl)iter.next();
                if(!decl.throwsException(exceptionType))
                    return false;
            }

            return true;
        } else
        {
            return getParent().Define_boolean_handlesException(this, caller, exceptionType);
        }
    }

    public ASTNode Define_ASTNode_enclosingBlock(ASTNode caller, ASTNode child)
    {
        if(caller == getBlockNoTransform())
            return this;
        else
            return getParent().Define_ASTNode_enclosingBlock(this, caller);
    }

    public boolean Define_boolean_inStaticContext(ASTNode caller, ASTNode child)
    {
        if(caller == getBlockNoTransform())
            return false;
        else
            return getParent().Define_boolean_inStaticContext(this, caller);
    }

    public boolean Define_boolean_reachable(ASTNode caller, ASTNode child)
    {
        if(caller == getBlockNoTransform())
            return true;
        else
            return getParent().Define_boolean_reachable(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile BodyDecl clone()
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

    protected boolean exceptions_computed;
    protected Collection exceptions_value;
    protected Map isDAafter_Variable_values;
    protected Map isDUafter_Variable_values;
    protected Map handlesException_TypeDecl_values;
}

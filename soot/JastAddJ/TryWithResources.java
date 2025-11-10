// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TryWithResources.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            TryStmt, ResourceDeclaration, Access, CatchClause, 
//            ASTNode, List, Opt, Block, 
//            MethodDecl, SimpleSet, VariableDeclaration, VariableScope, 
//            TypeDecl, Variable, Stmt

public class TryWithResources extends TryStmt
    implements Cloneable, VariableScope
{

    public void flushCache()
    {
        super.flushCache();
        localLookup_String_values = null;
        localVariableDeclaration_String_values = null;
        isDAafter_Variable_values = null;
        catchableException_TypeDecl_values = null;
        handlesException_TypeDecl_values = null;
        typeError_computed = false;
        typeError_value = null;
        typeRuntimeException_computed = false;
        typeRuntimeException_value = null;
        lookupVariable_String_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public TryWithResources clone()
        throws CloneNotSupportedException
    {
        TryWithResources node = (TryWithResources)super.clone();
        node.localLookup_String_values = null;
        node.localVariableDeclaration_String_values = null;
        node.isDAafter_Variable_values = null;
        node.catchableException_TypeDecl_values = null;
        node.handlesException_TypeDecl_values = null;
        node.typeError_computed = false;
        node.typeError_value = null;
        node.typeRuntimeException_computed = false;
        node.typeRuntimeException_value = null;
        node.lookupVariable_String_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public TryWithResources copy()
    {
        try
        {
            TryWithResources node = clone();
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

    public TryWithResources fullCopy()
    {
        TryWithResources tree = copy();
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

    public void exceptionHandling()
    {
        for(Iterator iterator = getResourceList().iterator(); iterator.hasNext();)
        {
            ResourceDeclaration resource = (ResourceDeclaration)iterator.next();
            MethodDecl close = lookupClose(resource);
            if(close != null)
            {
                Iterator iterator1 = close.getExceptionList().iterator();
                while(iterator1.hasNext()) 
                {
                    Access exception = (Access)iterator1.next();
                    TypeDecl exceptionType = exception.type();
                    if(!twrHandlesException(exceptionType))
                        error((new StringBuilder()).append("automatic closing of resource ").append(resource.name()).append(" may raise the uncaught exception ").append(exceptionType.fullName()).append("; it must be caught or declared as being thrown").toString());
                }
            }
        }

    }

    protected boolean reachedException(TypeDecl catchType)
    {
        boolean found = false;
        for(int i = 0; i < getNumCatchClause() && !found; i++)
            if(getCatchClause(i).handles(catchType))
                found = true;

        if(!found && (!hasFinally() || getFinally().canCompleteNormally()) && catchableException(catchType))
            return true;
        for(int i = 0; i < getNumCatchClause(); i++)
            if(getCatchClause(i).reachedException(catchType))
                return true;

        return hasFinally() && getFinally().reachedException(catchType);
    }

    public void toString(StringBuffer sb)
    {
        sb.append((new StringBuilder()).append(indent()).append("try (").toString());
        ResourceDeclaration resource;
        for(Iterator iterator = getResourceList().iterator(); iterator.hasNext(); sb.append(resource.toString()))
            resource = (ResourceDeclaration)iterator.next();

        sb.append(") ");
        getBlock().toString(sb);
        CatchClause cc;
        for(Iterator iterator1 = getCatchClauseList().iterator(); iterator1.hasNext(); cc.toString(sb))
        {
            cc = (CatchClause)iterator1.next();
            sb.append(" ");
        }

        if(hasFinally())
        {
            sb.append(" finally ");
            getFinally().toString(sb);
        }
    }

    public TryWithResources()
    {
        typeError_computed = false;
        typeRuntimeException_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[4];
        setChild(new List(), 0);
        setChild(new List(), 2);
        setChild(new Opt(), 3);
    }

    public TryWithResources(List p0, Block p1, List p2, Opt p3)
    {
        typeError_computed = false;
        typeRuntimeException_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setChild(p2, 2);
        setChild(p3, 3);
    }

    protected int numChildren()
    {
        return 4;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setResourceList(List list)
    {
        setChild(list, 0);
    }

    public int getNumResource()
    {
        return getResourceList().getNumChild();
    }

    public int getNumResourceNoTransform()
    {
        return getResourceListNoTransform().getNumChildNoTransform();
    }

    public ResourceDeclaration getResource(int i)
    {
        return (ResourceDeclaration)getResourceList().getChild(i);
    }

    public void addResource(ResourceDeclaration node)
    {
        List list = parent != null && state != null ? getResourceList() : getResourceListNoTransform();
        list.addChild(node);
    }

    public void addResourceNoTransform(ResourceDeclaration node)
    {
        List list = getResourceListNoTransform();
        list.addChild(node);
    }

    public void setResource(ResourceDeclaration node, int i)
    {
        List list = getResourceList();
        list.setChild(node, i);
    }

    public List getResources()
    {
        return getResourceList();
    }

    public List getResourcesNoTransform()
    {
        return getResourceListNoTransform();
    }

    public List getResourceList()
    {
        List list = (List)getChild(0);
        list.getNumChild();
        return list;
    }

    public List getResourceListNoTransform()
    {
        return (List)getChildNoTransform(0);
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

    public void setCatchClauseList(List list)
    {
        setChild(list, 2);
    }

    public int getNumCatchClause()
    {
        return getCatchClauseList().getNumChild();
    }

    public int getNumCatchClauseNoTransform()
    {
        return getCatchClauseListNoTransform().getNumChildNoTransform();
    }

    public CatchClause getCatchClause(int i)
    {
        return (CatchClause)getCatchClauseList().getChild(i);
    }

    public void addCatchClause(CatchClause node)
    {
        List list = parent != null && state != null ? getCatchClauseList() : getCatchClauseListNoTransform();
        list.addChild(node);
    }

    public void addCatchClauseNoTransform(CatchClause node)
    {
        List list = getCatchClauseListNoTransform();
        list.addChild(node);
    }

    public void setCatchClause(CatchClause node, int i)
    {
        List list = getCatchClauseList();
        list.setChild(node, i);
    }

    public List getCatchClauses()
    {
        return getCatchClauseList();
    }

    public List getCatchClausesNoTransform()
    {
        return getCatchClauseListNoTransform();
    }

    public List getCatchClauseList()
    {
        List list = (List)getChild(2);
        list.getNumChild();
        return list;
    }

    public List getCatchClauseListNoTransform()
    {
        return (List)getChildNoTransform(2);
    }

    public void setFinallyOpt(Opt opt)
    {
        setChild(opt, 3);
    }

    public boolean hasFinally()
    {
        return getFinallyOpt().getNumChild() != 0;
    }

    public Block getFinally()
    {
        return (Block)getFinallyOpt().getChild(0);
    }

    public void setFinally(Block node)
    {
        getFinallyOpt().setChild(node, 0);
    }

    public Opt getFinallyOpt()
    {
        return (Opt)getChild(3);
    }

    public Opt getFinallyOptNoTransform()
    {
        return (Opt)getChildNoTransform(3);
    }

    public boolean catchHandlesException(TypeDecl exceptionType)
    {
        ASTNode.State state = state();
        for(int i = 0; i < getNumCatchClause(); i++)
            if(getCatchClause(i).handles(exceptionType))
                return true;

        return false;
    }

    public boolean twrHandlesException(TypeDecl exceptionType)
    {
        ASTNode.State state = state();
        if(catchHandlesException(exceptionType))
            return true;
        if(hasFinally() && !getFinally().canCompleteNormally())
            return true;
        else
            return handlesException(exceptionType);
    }

    public MethodDecl lookupClose(ResourceDeclaration resource)
    {
        ASTNode.State state = state();
        TypeDecl resourceType = resource.getTypeAccess().type();
        for(Iterator iterator = resourceType.memberMethods("close").iterator(); iterator.hasNext();)
        {
            MethodDecl method = (MethodDecl)iterator.next();
            if(method.getNumParameter() == 0)
                return method;
        }

        return null;
    }

    public SimpleSet localLookup(String name)
    {
        Object _parameters = name;
        if(localLookup_String_values == null)
            localLookup_String_values = new HashMap(4);
        if(localLookup_String_values.containsKey(_parameters))
            return (SimpleSet)localLookup_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet localLookup_String_value = localLookup_compute(name);
        if(isFinal && num == state().boundariesCrossed)
            localLookup_String_values.put(_parameters, localLookup_String_value);
        return localLookup_String_value;
    }

    private SimpleSet localLookup_compute(String name)
    {
        VariableDeclaration v = localVariableDeclaration(name);
        if(v != null)
            return v;
        else
            return lookupVariable(name);
    }

    public VariableDeclaration localVariableDeclaration(String name)
    {
        Object _parameters = name;
        if(localVariableDeclaration_String_values == null)
            localVariableDeclaration_String_values = new HashMap(4);
        if(localVariableDeclaration_String_values.containsKey(_parameters))
            return (VariableDeclaration)localVariableDeclaration_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        VariableDeclaration localVariableDeclaration_String_value = localVariableDeclaration_compute(name);
        if(isFinal && num == state().boundariesCrossed)
            localVariableDeclaration_String_values.put(_parameters, localVariableDeclaration_String_value);
        return localVariableDeclaration_String_value;
    }

    private VariableDeclaration localVariableDeclaration_compute(String name)
    {
        for(Iterator iterator = getResourceList().iterator(); iterator.hasNext();)
        {
            ResourceDeclaration resource = (ResourceDeclaration)iterator.next();
            if(resource.declaresVariable(name))
                return resource;
        }

        return null;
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

    public boolean resourceClosingException(TypeDecl catchType)
    {
        ASTNode.State state = state();
        Iterator iterator = getResourceList().iterator();
label0:
        do
            if(iterator.hasNext())
            {
                ResourceDeclaration resource = (ResourceDeclaration)iterator.next();
                MethodDecl close = lookupClose(resource);
                if(close == null)
                    continue;
                Iterator iterator1 = close.getExceptionList().iterator();
                Access exception;
                do
                {
                    if(!iterator1.hasNext())
                        continue label0;
                    exception = (Access)iterator1.next();
                    TypeDecl exceptionType = exception.type();
                } while(!catchType.mayCatch(exception.type()));
                break;
            } else
            {
                return false;
            }
        while(true);
        return true;
    }

    public boolean resourceInitializationException(TypeDecl catchType)
    {
        ASTNode.State state = state();
        for(Iterator iterator = getResourceList().iterator(); iterator.hasNext();)
        {
            ResourceDeclaration resource = (ResourceDeclaration)iterator.next();
            if(resource.reachedException(catchType))
                return true;
        }

        return false;
    }

    public boolean catchableException(TypeDecl type)
    {
        Object _parameters = type;
        if(catchableException_TypeDecl_values == null)
            catchableException_TypeDecl_values = new HashMap(4);
        if(catchableException_TypeDecl_values.containsKey(_parameters))
            return ((Boolean)catchableException_TypeDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean catchableException_TypeDecl_value = catchableException_compute(type);
        if(isFinal && num == state().boundariesCrossed)
            catchableException_TypeDecl_values.put(_parameters, Boolean.valueOf(catchableException_TypeDecl_value));
        return catchableException_TypeDecl_value;
    }

    private boolean catchableException_compute(TypeDecl type)
    {
        return getBlock().reachedException(type) || resourceClosingException(type) || resourceInitializationException(type);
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

    public TypeDecl typeError()
    {
        if(typeError_computed)
            return typeError_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeError_value = getParent().Define_TypeDecl_typeError(this, null);
        if(isFinal && num == state().boundariesCrossed)
            typeError_computed = true;
        return typeError_value;
    }

    public TypeDecl typeRuntimeException()
    {
        if(typeRuntimeException_computed)
            return typeRuntimeException_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeRuntimeException_value = getParent().Define_TypeDecl_typeRuntimeException(this, null);
        if(isFinal && num == state().boundariesCrossed)
            typeRuntimeException_computed = true;
        return typeRuntimeException_value;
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

    public boolean resourcePreviouslyDeclared(String name)
    {
        ASTNode.State state = state();
        boolean resourcePreviouslyDeclared_String_value = getParent().Define_boolean_resourcePreviouslyDeclared(this, null, name);
        return resourcePreviouslyDeclared_String_value;
    }

    public boolean Define_boolean_handlesException(ASTNode caller, ASTNode child, TypeDecl exceptionType)
    {
        if(caller == getBlockNoTransform())
            return twrHandlesException(exceptionType);
        if(caller == getResourceListNoTransform())
        {
            int i = caller.getIndexOfChild(child);
            return twrHandlesException(exceptionType);
        } else
        {
            return super.Define_boolean_handlesException(caller, child, exceptionType);
        }
    }

    public boolean Define_boolean_reachableCatchClause(ASTNode caller, ASTNode child, TypeDecl exceptionType)
    {
        if(caller == getCatchClauseListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            for(int i = 0; i < childIndex; i++)
                if(getCatchClause(i).handles(exceptionType))
                    return false;

            if(catchableException(exceptionType))
                return true;
            return exceptionType.mayCatch(typeError()) || exceptionType.mayCatch(typeRuntimeException());
        } else
        {
            return super.Define_boolean_reachableCatchClause(caller, child, exceptionType);
        }
    }

    public SimpleSet Define_SimpleSet_lookupVariable(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getBlockNoTransform())
            return localLookup(name);
        else
            return getParent().Define_SimpleSet_lookupVariable(this, caller, name);
    }

    public VariableScope Define_VariableScope_outerScope(ASTNode caller, ASTNode child)
    {
        if(caller == getResourceListNoTransform())
        {
            int i = caller.getIndexOfChild(child);
            return this;
        } else
        {
            return getParent().Define_VariableScope_outerScope(this, caller);
        }
    }

    public boolean Define_boolean_resourcePreviouslyDeclared(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getResourceListNoTransform())
        {
            int index = caller.getIndexOfChild(child);
            for(int i = 0; i < index; i++)
                if(getResource(i).name().equals(name))
                    return true;

            return false;
        } else
        {
            return getParent().Define_boolean_resourcePreviouslyDeclared(this, caller, name);
        }
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getBlockNoTransform())
            return getNumResource() != 0 ? getResource(getNumResource() - 1).isDAafter(v) : isDAbefore(v);
        if(caller == getResourceListNoTransform())
        {
            int index = caller.getIndexOfChild(child);
            return index != 0 ? getResource(index - 1).isDAafter(v) : isDAbefore(v);
        } else
        {
            return super.Define_boolean_isDAbefore(caller, child, v);
        }
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile TryStmt fullCopy()
    {
        return fullCopy();
    }

    public volatile TryStmt copy()
    {
        return copy();
    }

    public volatile TryStmt clone()
        throws CloneNotSupportedException
    {
        return clone();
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

    protected Map localLookup_String_values;
    protected Map localVariableDeclaration_String_values;
    protected Map isDAafter_Variable_values;
    protected Map catchableException_TypeDecl_values;
    protected Map handlesException_TypeDecl_values;
    protected boolean typeError_computed;
    protected TypeDecl typeError_value;
    protected boolean typeRuntimeException_computed;
    protected TypeDecl typeRuntimeException_value;
    protected Map lookupVariable_String_values;
}

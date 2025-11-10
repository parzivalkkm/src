// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Block.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            Stmt, ASTNode, List, ReturnStmt, 
//            VariableDeclaration, SimpleSet, Case, LocalClassDeclStmt, 
//            VariableScope, Variable, TypeDecl, NameType, 
//            Body

public class Block extends Stmt
    implements Cloneable, VariableScope
{

    public void flushCache()
    {
        super.flushCache();
        checkReturnDA_Variable_values = null;
        isDAafter_Variable_values = null;
        checkReturnDU_Variable_values = null;
        isDUafter_Variable_values = null;
        localVariableDeclaration_String_values = null;
        canCompleteNormally_computed = false;
        lookupType_String_values = null;
        lookupVariable_String_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public Block clone()
        throws CloneNotSupportedException
    {
        Block node = (Block)super.clone();
        node.checkReturnDA_Variable_values = null;
        node.isDAafter_Variable_values = null;
        node.checkReturnDU_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.localVariableDeclaration_String_values = null;
        node.canCompleteNormally_computed = false;
        node.lookupType_String_values = null;
        node.lookupVariable_String_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public Block copy()
    {
        try
        {
            Block node = clone();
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

    public Block fullCopy()
    {
        Block tree = copy();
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

    public boolean declaredBeforeUse(Variable decl, ASTNode use)
    {
        int indexDecl = ((ASTNode)decl).varChildIndex(this);
        int indexUse = use.varChildIndex(this);
        return indexDecl <= indexUse;
    }

    public boolean declaredBeforeUse(Variable decl, int indexUse)
    {
        int indexDecl = ((ASTNode)decl).varChildIndex(this);
        return indexDecl <= indexUse;
    }

    public void toString(StringBuffer s)
    {
        String indent = indent();
        s.append(shouldHaveIndent() ? indent : "");
        s.append("{");
        for(int i = 0; i < getNumStmt(); i++)
            getStmt(i).toString(s);

        s.append(shouldHaveIndent() ? indent : indent.substring(0, indent.length() - 2));
        s.append("}");
    }

    public void jimplify2(Body b)
    {
        for(int i = 0; i < getNumStmt(); i++)
            getStmt(i).jimplify2(b);

    }

    public Block()
    {
        canCompleteNormally_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
        setChild(new List(), 0);
    }

    public Block(List p0)
    {
        canCompleteNormally_computed = false;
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

    public void setStmtList(List list)
    {
        setChild(list, 0);
    }

    public int getNumStmt()
    {
        return getStmtList().getNumChild();
    }

    public int getNumStmtNoTransform()
    {
        return getStmtListNoTransform().getNumChildNoTransform();
    }

    public Stmt getStmt(int i)
    {
        return (Stmt)getStmtList().getChild(i);
    }

    public void addStmt(Stmt node)
    {
        List list = parent != null && state != null ? getStmtList() : getStmtListNoTransform();
        list.addChild(node);
    }

    public void addStmtNoTransform(Stmt node)
    {
        List list = getStmtListNoTransform();
        list.addChild(node);
    }

    public void setStmt(Stmt node, int i)
    {
        List list = getStmtList();
        list.setChild(node, i);
    }

    public List getStmts()
    {
        return getStmtList();
    }

    public List getStmtsNoTransform()
    {
        return getStmtListNoTransform();
    }

    public List getStmtList()
    {
        List list = (List)getChild(0);
        list.getNumChild();
        return list;
    }

    public List getStmtListNoTransform()
    {
        return (List)getChildNoTransform(0);
    }

    public boolean checkReturnDA(Variable v)
    {
        Object _parameters = v;
        if(checkReturnDA_Variable_values == null)
            checkReturnDA_Variable_values = new HashMap(4);
        if(checkReturnDA_Variable_values.containsKey(_parameters))
            return ((Boolean)checkReturnDA_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean checkReturnDA_Variable_value = checkReturnDA_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            checkReturnDA_Variable_values.put(_parameters, Boolean.valueOf(checkReturnDA_Variable_value));
        return checkReturnDA_Variable_value;
    }

    private boolean checkReturnDA_compute(Variable v)
    {
        HashSet set = new HashSet();
        collectBranches(set);
        for(Iterator iter = set.iterator(); iter.hasNext();)
        {
            Object o = iter.next();
            if(o instanceof ReturnStmt)
            {
                ReturnStmt stmt = (ReturnStmt)o;
                if(!stmt.isDAafterReachedFinallyBlocks(v))
                    return false;
            }
        }

        return true;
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
        return getNumStmt() != 0 ? getStmt(getNumStmt() - 1).isDAafter(v) : isDAbefore(v);
    }

    public boolean isDUeverywhere(Variable v)
    {
        ASTNode.State state = state();
        return isDUbefore(v) && checkDUeverywhere(v);
    }

    public boolean checkReturnDU(Variable v)
    {
        Object _parameters = v;
        if(checkReturnDU_Variable_values == null)
            checkReturnDU_Variable_values = new HashMap(4);
        if(checkReturnDU_Variable_values.containsKey(_parameters))
            return ((Boolean)checkReturnDU_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean checkReturnDU_Variable_value = checkReturnDU_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            checkReturnDU_Variable_values.put(_parameters, Boolean.valueOf(checkReturnDU_Variable_value));
        return checkReturnDU_Variable_value;
    }

    private boolean checkReturnDU_compute(Variable v)
    {
        HashSet set = new HashSet();
        collectBranches(set);
        for(Iterator iter = set.iterator(); iter.hasNext();)
        {
            Object o = iter.next();
            if(o instanceof ReturnStmt)
            {
                ReturnStmt stmt = (ReturnStmt)o;
                if(!stmt.isDUafterReachedFinallyBlocks(v))
                    return false;
            }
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
        return getNumStmt() != 0 ? getStmt(getNumStmt() - 1).isDUafter(v) : isDUbefore(v);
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
        for(int i = 0; i < getNumStmt(); i++)
            if(getStmt(i).declaresVariable(name))
                return (VariableDeclaration)getStmt(i);

        return null;
    }

    public boolean addsIndentationLevel()
    {
        ASTNode.State state = state();
        return shouldHaveIndent();
    }

    public boolean shouldHaveIndent()
    {
        ASTNode.State state = state();
        return (getParent() instanceof List) && (getParent().getParent() instanceof Block);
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
        return getNumStmt() != 0 ? getStmt(getNumStmt() - 1).canCompleteNormally() : reachable();
    }

    public boolean modifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        for(Iterator iterator = getStmtList().iterator(); iterator.hasNext();)
        {
            Stmt stmt = (Stmt)iterator.next();
            if(stmt.modifiedInScope(var))
                return true;
        }

        return false;
    }

    public SimpleSet lookupType(String name)
    {
        Object _parameters = name;
        if(lookupType_String_values == null)
            lookupType_String_values = new HashMap(4);
        if(lookupType_String_values.containsKey(_parameters))
            return (SimpleSet)lookupType_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet lookupType_String_value = getParent().Define_SimpleSet_lookupType(this, null, name);
        if(isFinal && num == state().boundariesCrossed)
            lookupType_String_values.put(_parameters, lookupType_String_value);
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

    public boolean reachable()
    {
        ASTNode.State state = state();
        boolean reachable_value = getParent().Define_boolean_reachable(this, null);
        return reachable_value;
    }

    public boolean Define_boolean_isIncOrDec(ASTNode caller, ASTNode child)
    {
        if(caller == getStmtListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        } else
        {
            return getParent().Define_boolean_isIncOrDec(this, caller);
        }
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getStmtListNoTransform())
        {
            int index = caller.getIndexOfChild(child);
            return index != 0 ? getStmt(index - 1).isDAafter(v) : isDAbefore(v);
        } else
        {
            return getParent().Define_boolean_isDAbefore(this, caller, v);
        }
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getStmtListNoTransform())
        {
            int index = caller.getIndexOfChild(child);
            return index != 0 ? getStmt(index - 1).isDUafter(v) : isDUbefore(v);
        } else
        {
            return getParent().Define_boolean_isDUbefore(this, caller, v);
        }
    }

    public SimpleSet Define_SimpleSet_lookupType(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getStmtListNoTransform())
        {
            int index = caller.getIndexOfChild(child);
            SimpleSet c = SimpleSet.emptySet;
            for(int i = index; i >= 0 && !(getStmt(i) instanceof Case); i--)
            {
                if(!(getStmt(i) instanceof LocalClassDeclStmt))
                    continue;
                TypeDecl t = ((LocalClassDeclStmt)getStmt(i)).getClassDecl();
                if(t.name().equals(name))
                    c = c.add(t);
            }

            if(!c.isEmpty())
                return c;
            else
                return lookupType(name);
        } else
        {
            return getParent().Define_SimpleSet_lookupType(this, caller, name);
        }
    }

    public SimpleSet Define_SimpleSet_lookupVariable(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getStmtListNoTransform())
        {
            int index = caller.getIndexOfChild(child);
            VariableDeclaration v = localVariableDeclaration(name);
            if(v != null && declaredBeforeUse(v, index))
                return v;
            else
                return lookupVariable(name);
        } else
        {
            return getParent().Define_SimpleSet_lookupVariable(this, caller, name);
        }
    }

    public VariableScope Define_VariableScope_outerScope(ASTNode caller, ASTNode child)
    {
        if(caller == getStmtListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return this;
        } else
        {
            return getParent().Define_VariableScope_outerScope(this, caller);
        }
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getStmtListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return NameType.EXPRESSION_NAME;
        } else
        {
            return getParent().Define_NameType_nameType(this, caller);
        }
    }

    public boolean Define_boolean_reachable(ASTNode caller, ASTNode child)
    {
        if(caller == getStmtListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return childIndex != 0 ? getStmt(childIndex - 1).canCompleteNormally() : reachable();
        } else
        {
            return getParent().Define_boolean_reachable(this, caller);
        }
    }

    public boolean Define_boolean_reportUnreachable(ASTNode caller, ASTNode child)
    {
        if(caller == getStmtListNoTransform())
        {
            int i = caller.getIndexOfChild(child);
            return i != 0 ? getStmt(i - 1).reachable() : reachable();
        } else
        {
            return getParent().Define_boolean_reportUnreachable(this, caller);
        }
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

    protected Map checkReturnDA_Variable_values;
    protected Map isDAafter_Variable_values;
    protected Map checkReturnDU_Variable_values;
    protected Map isDUafter_Variable_values;
    protected Map localVariableDeclaration_String_values;
    protected boolean canCompleteNormally_computed;
    protected boolean canCompleteNormally_value;
    protected Map lookupType_String_values;
    protected Map lookupVariable_String_values;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CatchParameterDeclaration.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            ASTNode, Variable, VariableDeclaration, ParameterDeclaration, 
//            List, Modifiers, Access, SimpleSet, 
//            TypeDecl, VariableScope, LUBType, CatchClause, 
//            NameType, Expr, Constant, BodyDecl

public class CatchParameterDeclaration extends ASTNode
    implements Cloneable, Variable, SimpleSet, Iterator
{

    public void flushCache()
    {
        super.flushCache();
        sourceVariableDecl_computed = false;
        sourceVariableDecl_value = null;
        throwTypes_computed = false;
        throwTypes_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public CatchParameterDeclaration clone()
        throws CloneNotSupportedException
    {
        CatchParameterDeclaration node = (CatchParameterDeclaration)super.clone();
        node.sourceVariableDecl_computed = false;
        node.sourceVariableDecl_value = null;
        node.throwTypes_computed = false;
        node.throwTypes_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public CatchParameterDeclaration copy()
    {
        try
        {
            CatchParameterDeclaration node = clone();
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

    public CatchParameterDeclaration fullCopy()
    {
        CatchParameterDeclaration tree = copy();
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

    public SimpleSet add(Object o)
    {
        return (new SimpleSet.SimpleSetImpl()).add(this).add(o);
    }

    public boolean isSingleton()
    {
        return true;
    }

    public boolean isSingleton(Object o)
    {
        return contains(o);
    }

    public Iterator iterator()
    {
        iterElem = this;
        return this;
    }

    public boolean hasNext()
    {
        return iterElem != null;
    }

    public Object next()
    {
        Object o = iterElem;
        iterElem = null;
        return o;
    }

    public void remove()
    {
        throw new UnsupportedOperationException();
    }

    public void typeCheck()
    {
        boolean pass = true;
        for(int i = 0; i < getNumTypeAccess(); i++)
        {
            for(int j = 0; j < getNumTypeAccess(); j++)
            {
                if(i == j)
                    continue;
                TypeDecl t1 = getTypeAccess(i).type();
                TypeDecl t2 = getTypeAccess(j).type();
                if(t2.instanceOf(t1))
                {
                    error((new StringBuilder()).append(t2.fullName()).append(" is a subclass of ").append(t1.fullName()).toString());
                    pass = false;
                }
            }

        }

    }

    public void toString(StringBuffer sb)
    {
        getModifiers().toString(sb);
        for(int i = 0; i < getNumTypeAccess(); i++)
        {
            if(i > 0)
                sb.append(" | ");
            getTypeAccess(i).toString(sb);
        }

        sb.append((new StringBuilder()).append(" ").append(getID()).toString());
    }

    public void nameCheck()
    {
        SimpleSet decls = outerScope().lookupVariable(name());
        Iterator iter = decls.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            Variable var = (Variable)iter.next();
            if(var instanceof VariableDeclaration)
            {
                VariableDeclaration decl = (VariableDeclaration)var;
                if(decl.enclosingBodyDecl() == enclosingBodyDecl())
                    error((new StringBuilder()).append("duplicate declaration of catch parameter ").append(name()).toString());
            } else
            if(var instanceof ParameterDeclaration)
            {
                ParameterDeclaration decl = (ParameterDeclaration)var;
                if(decl.enclosingBodyDecl() == enclosingBodyDecl())
                    error((new StringBuilder()).append("duplicate declaration of catch parameter ").append(name()).toString());
            } else
            if(var instanceof CatchParameterDeclaration)
            {
                CatchParameterDeclaration decl = (CatchParameterDeclaration)var;
                if(decl.enclosingBodyDecl() == enclosingBodyDecl())
                    error((new StringBuilder()).append("duplicate declaration of catch parameter ").append(name()).toString());
            }
        } while(true);
        if(!lookupVariable(name()).contains(this))
            error((new StringBuilder()).append("duplicate declaration of catch parameter ").append(name()).toString());
    }

    public CatchParameterDeclaration()
    {
        sourceVariableDecl_computed = false;
        throwTypes_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
        setChild(new List(), 1);
    }

    public CatchParameterDeclaration(Modifiers p0, List p1, String p2)
    {
        sourceVariableDecl_computed = false;
        throwTypes_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
    }

    public CatchParameterDeclaration(Modifiers p0, List p1, Symbol p2)
    {
        sourceVariableDecl_computed = false;
        throwTypes_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
    }

    protected int numChildren()
    {
        return 2;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setModifiers(Modifiers node)
    {
        setChild(node, 0);
    }

    public Modifiers getModifiers()
    {
        return (Modifiers)getChild(0);
    }

    public Modifiers getModifiersNoTransform()
    {
        return (Modifiers)getChildNoTransform(0);
    }

    public void setTypeAccessList(List list)
    {
        setChild(list, 1);
    }

    public int getNumTypeAccess()
    {
        return getTypeAccessList().getNumChild();
    }

    public int getNumTypeAccessNoTransform()
    {
        return getTypeAccessListNoTransform().getNumChildNoTransform();
    }

    public Access getTypeAccess(int i)
    {
        return (Access)getTypeAccessList().getChild(i);
    }

    public void addTypeAccess(Access node)
    {
        List list = parent != null && state != null ? getTypeAccessList() : getTypeAccessListNoTransform();
        list.addChild(node);
    }

    public void addTypeAccessNoTransform(Access node)
    {
        List list = getTypeAccessListNoTransform();
        list.addChild(node);
    }

    public void setTypeAccess(Access node, int i)
    {
        List list = getTypeAccessList();
        list.setChild(node, i);
    }

    public List getTypeAccesss()
    {
        return getTypeAccessList();
    }

    public List getTypeAccesssNoTransform()
    {
        return getTypeAccessListNoTransform();
    }

    public List getTypeAccessList()
    {
        List list = (List)getChild(1);
        list.getNumChild();
        return list;
    }

    public List getTypeAccessListNoTransform()
    {
        return (List)getChildNoTransform(1);
    }

    public void setID(String value)
    {
        tokenString_ID = value;
    }

    public void setID(Symbol symbol)
    {
        if(symbol.value != null && !(symbol.value instanceof String))
        {
            throw new UnsupportedOperationException("setID is only valid for String lexemes");
        } else
        {
            tokenString_ID = (String)symbol.value;
            IDstart = symbol.getStart();
            IDend = symbol.getEnd();
            return;
        }
    }

    public String getID()
    {
        return tokenString_ID == null ? "" : tokenString_ID;
    }

    public boolean isParameter()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isClassVariable()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isInstanceVariable()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isLocalVariable()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isFinal()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isVolatile()
    {
        ASTNode.State state = state();
        return getModifiers().isVolatile();
    }

    public boolean isBlank()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isStatic()
    {
        ASTNode.State state = state();
        return false;
    }

    public String name()
    {
        ASTNode.State state = state();
        return getID();
    }

    public boolean hasInit()
    {
        ASTNode.State state = state();
        return false;
    }

    public Expr getInit()
    {
        ASTNode.State state = state();
        throw new UnsupportedOperationException();
    }

    public Constant constant()
    {
        ASTNode.State state = state();
        throw new UnsupportedOperationException();
    }

    public boolean isSynthetic()
    {
        ASTNode.State state = state();
        return getModifiers().isSynthetic();
    }

    public Variable sourceVariableDecl()
    {
        if(sourceVariableDecl_computed)
            return sourceVariableDecl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        sourceVariableDecl_value = sourceVariableDecl_compute();
        if(isFinal && num == state().boundariesCrossed)
            sourceVariableDecl_computed = true;
        return sourceVariableDecl_value;
    }

    private Variable sourceVariableDecl_compute()
    {
        return this;
    }

    public int size()
    {
        ASTNode.State state = state();
        return 1;
    }

    public boolean isEmpty()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean contains(Object o)
    {
        ASTNode.State state = state();
        return this == o;
    }

    public TypeDecl type()
    {
        ASTNode.State state = state();
        ArrayList list = new ArrayList();
        for(int i = 0; i < getNumTypeAccess(); i++)
            list.add(getTypeAccess(i).type());

        return lookupLUBType(list).lub();
    }

    public Collection throwTypes()
    {
        if(throwTypes_computed)
            return throwTypes_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        throwTypes_value = throwTypes_compute();
        if(isFinal && num == state().boundariesCrossed)
            throwTypes_computed = true;
        return throwTypes_value;
    }

    private Collection throwTypes_compute()
    {
        return catchClause().caughtExceptions();
    }

    public SimpleSet lookupVariable(String name)
    {
        ASTNode.State state = state();
        SimpleSet lookupVariable_String_value = getParent().Define_SimpleSet_lookupVariable(this, null, name);
        return lookupVariable_String_value;
    }

    public boolean isMethodParameter()
    {
        ASTNode.State state = state();
        boolean isMethodParameter_value = getParent().Define_boolean_isMethodParameter(this, null);
        return isMethodParameter_value;
    }

    public boolean isConstructorParameter()
    {
        ASTNode.State state = state();
        boolean isConstructorParameter_value = getParent().Define_boolean_isConstructorParameter(this, null);
        return isConstructorParameter_value;
    }

    public boolean isExceptionHandlerParameter()
    {
        ASTNode.State state = state();
        boolean isExceptionHandlerParameter_value = getParent().Define_boolean_isExceptionHandlerParameter(this, null);
        return isExceptionHandlerParameter_value;
    }

    public TypeDecl hostType()
    {
        ASTNode.State state = state();
        TypeDecl hostType_value = getParent().Define_TypeDecl_hostType(this, null);
        return hostType_value;
    }

    public LUBType lookupLUBType(Collection bounds)
    {
        ASTNode.State state = state();
        LUBType lookupLUBType_Collection_value = getParent().Define_LUBType_lookupLUBType(this, null, bounds);
        return lookupLUBType_Collection_value;
    }

    public VariableScope outerScope()
    {
        ASTNode.State state = state();
        VariableScope outerScope_value = getParent().Define_VariableScope_outerScope(this, null);
        return outerScope_value;
    }

    public BodyDecl enclosingBodyDecl()
    {
        ASTNode.State state = state();
        BodyDecl enclosingBodyDecl_value = getParent().Define_BodyDecl_enclosingBodyDecl(this, null);
        return enclosingBodyDecl_value;
    }

    public CatchClause catchClause()
    {
        ASTNode.State state = state();
        CatchClause catchClause_value = getParent().Define_CatchClause_catchClause(this, null);
        return catchClause_value;
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeAccessListNoTransform())
        {
            int i = caller.getIndexOfChild(child);
            return NameType.TYPE_NAME;
        } else
        {
            return getParent().Define_NameType_nameType(this, caller);
        }
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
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

    private CatchParameterDeclaration iterElem;
    protected String tokenString_ID;
    public int IDstart;
    public int IDend;
    protected boolean sourceVariableDecl_computed;
    protected Variable sourceVariableDecl_value;
    protected boolean throwTypes_computed;
    protected Collection throwTypes_value;
}

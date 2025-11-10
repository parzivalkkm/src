// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParameterDeclaration.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.Local;

// Referenced classes of package soot.JastAddJ:
//            ASTNode, Modifiers, List, Access, 
//            Variable, VariableDeclaration, CatchParameterDeclaration, SimpleSet, 
//            TypeDecl, Body, VariableScope, CatchClause, 
//            NameType, Expr, Constant, BodyDecl

public class ParameterDeclaration extends ASTNode
    implements Cloneable, SimpleSet, Iterator, Variable
{

    public void flushCache()
    {
        super.flushCache();
        type_computed = false;
        type_value = null;
        sourceVariableDecl_computed = false;
        sourceVariableDecl_value = null;
        throwTypes_computed = false;
        throwTypes_value = null;
        localNum_computed = false;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ParameterDeclaration clone()
        throws CloneNotSupportedException
    {
        ParameterDeclaration node = (ParameterDeclaration)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.sourceVariableDecl_computed = false;
        node.sourceVariableDecl_value = null;
        node.throwTypes_computed = false;
        node.throwTypes_value = null;
        node.localNum_computed = false;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ParameterDeclaration copy()
    {
        try
        {
            ParameterDeclaration node = clone();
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

    public ParameterDeclaration fullCopy()
    {
        ParameterDeclaration tree = copy();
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

    public ParameterDeclaration(Access type, String name)
    {
        this(new Modifiers(new List()), type, name);
    }

    public ParameterDeclaration(TypeDecl type, String name)
    {
        this(new Modifiers(new List()), type.createQualifiedAccess(), name);
    }

    public void toString(StringBuffer s)
    {
        getModifiers().toString(s);
        getTypeAccess().toString(s);
        s.append((new StringBuilder()).append(" ").append(name()).toString());
    }

    public void jimplify2(Body b)
    {
        b.setLine(this);
        local = b.newLocal(name(), type().getSootType());
        b.add(b.newIdentityStmt(local, b.newParameterRef(type().getSootType(), localNum(), this), this));
    }

    public ParameterDeclaration()
    {
        type_computed = false;
        sourceVariableDecl_computed = false;
        throwTypes_computed = false;
        localNum_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public ParameterDeclaration(Modifiers p0, Access p1, String p2)
    {
        type_computed = false;
        sourceVariableDecl_computed = false;
        throwTypes_computed = false;
        localNum_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
    }

    public ParameterDeclaration(Modifiers p0, Access p1, Symbol p2)
    {
        type_computed = false;
        sourceVariableDecl_computed = false;
        throwTypes_computed = false;
        localNum_computed = false;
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

    public void setTypeAccess(Access node)
    {
        setChild(node, 1);
    }

    public Access getTypeAccess()
    {
        return (Access)getChild(1);
    }

    public Access getTypeAccessNoTransform()
    {
        return (Access)getChildNoTransform(1);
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
                    error((new StringBuilder()).append("duplicate declaration of parameter ").append(name()).toString());
            } else
            if(var instanceof ParameterDeclaration)
            {
                ParameterDeclaration decl = (ParameterDeclaration)var;
                if(decl.enclosingBodyDecl() == enclosingBodyDecl())
                    error((new StringBuilder()).append("duplicate declaration of parameter ").append(name()).toString());
            } else
            if(var instanceof CatchParameterDeclaration)
            {
                CatchParameterDeclaration decl = (CatchParameterDeclaration)var;
                if(decl.enclosingBodyDecl() == enclosingBodyDecl())
                    error((new StringBuilder()).append("duplicate declaration of parameter ").append(name()).toString());
            }
        } while(true);
        if(!lookupVariable(name()).contains(this))
            error((new StringBuilder()).append("duplicate declaration of parameter ").append(name()).toString());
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

    public boolean isSynthetic()
    {
        ASTNode.State state = state();
        return getModifiers().isSynthetic();
    }

    public String dumpString()
    {
        ASTNode.State state = state();
        return (new StringBuilder()).append(getClass().getName()).append(" [").append(getID()).append("]").toString();
    }

    public TypeDecl type()
    {
        if(type_computed)
            return type_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        type_value = type_compute();
        if(isFinal && num == state().boundariesCrossed)
            type_computed = true;
        return type_value;
    }

    private TypeDecl type_compute()
    {
        return getTypeAccess().type();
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
        return getModifiers().isFinal();
    }

    public boolean isVolatile()
    {
        ASTNode.State state = state();
        return getModifiers().isVolatile();
    }

    public boolean isBlank()
    {
        ASTNode.State state = state();
        return true;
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

    public boolean isVariableArity()
    {
        ASTNode.State state = state();
        return false;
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
        if(isCatchParam() && effectivelyFinal())
        {
            return catchClause().caughtExceptions();
        } else
        {
            Collection tts = new LinkedList();
            tts.add(type());
            return tts;
        }
    }

    public boolean effectivelyFinal()
    {
        ASTNode.State state = state();
        return isFinal() || !inhModifiedInScope(this);
    }

    public ParameterDeclaration substituted(Collection original, List substitution)
    {
        ASTNode.State state = state();
        return new ParameterDeclaration((Modifiers)getModifiers().cloneSubtree(), getTypeAccess().substituted(original, substitution), getID());
    }

    public SimpleSet lookupVariable(String name)
    {
        ASTNode.State state = state();
        SimpleSet lookupVariable_String_value = getParent().Define_SimpleSet_lookupVariable(this, null, name);
        return lookupVariable_String_value;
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

    public TypeDecl hostType()
    {
        ASTNode.State state = state();
        TypeDecl hostType_value = getParent().Define_TypeDecl_hostType(this, null);
        return hostType_value;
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

    public int localNum()
    {
        if(localNum_computed)
            return localNum_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        localNum_value = getParent().Define_int_localNum(this, null);
        if(isFinal && num == state().boundariesCrossed)
            localNum_computed = true;
        return localNum_value;
    }

    public boolean inhModifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        boolean inhModifiedInScope_Variable_value = getParent().Define_boolean_inhModifiedInScope(this, null, var);
        return inhModifiedInScope_Variable_value;
    }

    public boolean isCatchParam()
    {
        ASTNode.State state = state();
        boolean isCatchParam_value = getParent().Define_boolean_isCatchParam(this, null);
        return isCatchParam_value;
    }

    public CatchClause catchClause()
    {
        ASTNode.State state = state();
        CatchClause catchClause_value = getParent().Define_CatchClause_catchClause(this, null);
        return catchClause_value;
    }

    public boolean Define_boolean_mayBeFinal(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBeFinal(this, caller);
    }

    public boolean Define_boolean_mayUseAnnotationTarget(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getModifiersNoTransform())
            return name.equals("PARAMETER");
        else
            return getParent().Define_boolean_mayUseAnnotationTarget(this, caller, name);
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeAccessNoTransform())
            return NameType.TYPE_NAME;
        else
            return getParent().Define_NameType_nameType(this, caller);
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

    private ParameterDeclaration iterElem;
    public Local local;
    protected String tokenString_ID;
    public int IDstart;
    public int IDend;
    protected boolean type_computed;
    protected TypeDecl type_value;
    protected boolean sourceVariableDecl_computed;
    protected Variable sourceVariableDecl_value;
    protected boolean throwTypes_computed;
    protected Collection throwTypes_value;
    protected boolean localNum_computed;
    protected int localNum_value;
}

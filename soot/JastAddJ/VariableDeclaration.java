// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VariableDeclaration.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.Local;

// Referenced classes of package soot.JastAddJ:
//            Stmt, Modifiers, List, Opt, 
//            ASTNode, Access, Expr, Variable, 
//            ParameterDeclaration, CatchParameterDeclaration, Block, SimpleSet, 
//            TypeDecl, Body, VariableScope, NameType, 
//            Constant

public class VariableDeclaration extends Stmt
    implements Cloneable, SimpleSet, Iterator, Variable
{

    public void flushCache()
    {
        super.flushCache();
        isDAafter_Variable_values = null;
        isDUafter_Variable_values = null;
        constant_computed = false;
        constant_value = null;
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

    public VariableDeclaration clone()
        throws CloneNotSupportedException
    {
        VariableDeclaration node = (VariableDeclaration)super.clone();
        node.isDAafter_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.constant_computed = false;
        node.constant_value = null;
        node.sourceVariableDecl_computed = false;
        node.sourceVariableDecl_value = null;
        node.throwTypes_computed = false;
        node.throwTypes_value = null;
        node.localNum_computed = false;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public VariableDeclaration copy()
    {
        try
        {
            VariableDeclaration node = clone();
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

    public VariableDeclaration fullCopy()
    {
        VariableDeclaration tree = copy();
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

    public VariableDeclaration(Access type, String name, Expr init)
    {
        this(new Modifiers(new List()), type, name, new Opt(init));
    }

    public VariableDeclaration(Access type, String name)
    {
        this(new Modifiers(new List()), type, name, new Opt());
    }

    public void toString(StringBuffer s)
    {
        s.append(indent());
        getModifiers().toString(s);
        getTypeAccess().toString(s);
        s.append((new StringBuilder()).append(" ").append(name()).toString());
        if(hasInit())
        {
            s.append(" = ");
            getInit().toString(s);
        }
        s.append(";");
    }

    public void typeCheck()
    {
        if(hasInit())
        {
            TypeDecl source = getInit().type();
            TypeDecl dest = type();
            if(!source.assignConversionTo(dest, getInit()))
                error((new StringBuilder()).append("can not assign variable ").append(name()).append(" of type ").append(dest.typeName()).append(" a value of type ").append(source.typeName()).toString());
        }
    }

    public void jimplify2(Body b)
    {
        b.setLine(this);
        local = b.newLocal(name(), type().getSootType());
        if(hasInit())
            b.add(b.newAssignStmt(local, asRValue(b, getInit().type().emitCastTo(b, getInit(), type())), this));
    }

    public void checkWarnings()
    {
        if(hasInit() && !suppressWarnings("unchecked"))
            checkUncheckedConversion(getInit().type(), type());
    }

    public VariableDeclaration()
    {
        constant_computed = false;
        sourceVariableDecl_computed = false;
        throwTypes_computed = false;
        localNum_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new Opt(), 2);
    }

    public VariableDeclaration(Modifiers p0, Access p1, String p2, Opt p3)
    {
        constant_computed = false;
        sourceVariableDecl_computed = false;
        throwTypes_computed = false;
        localNum_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
        setChild(p3, 2);
    }

    public VariableDeclaration(Modifiers p0, Access p1, Symbol p2, Opt p3)
    {
        constant_computed = false;
        sourceVariableDecl_computed = false;
        throwTypes_computed = false;
        localNum_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
        setChild(p3, 2);
    }

    protected int numChildren()
    {
        return 3;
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

    public void setInitOpt(Opt opt)
    {
        setChild(opt, 2);
    }

    public boolean hasInit()
    {
        return getInitOpt().getNumChild() != 0;
    }

    public Expr getInit()
    {
        return (Expr)getInitOpt().getChild(0);
    }

    public void setInit(Expr node)
    {
        getInitOpt().setChild(node, 0);
    }

    public Opt getInitOpt()
    {
        return (Opt)getChild(2);
    }

    public Opt getInitOptNoTransform()
    {
        return (Opt)getChildNoTransform(2);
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
                if(decl != this && decl.enclosingBodyDecl() == enclosingBodyDecl())
                    error((new StringBuilder()).append("duplicate declaration of local variable ").append(name()).toString());
            } else
            if(var instanceof ParameterDeclaration)
            {
                ParameterDeclaration decl = (ParameterDeclaration)var;
                if(decl.enclosingBodyDecl() == enclosingBodyDecl())
                    error((new StringBuilder()).append("duplicate declaration of local variable ").append(name()).toString());
            } else
            if(var instanceof CatchParameterDeclaration)
            {
                CatchParameterDeclaration decl = (CatchParameterDeclaration)var;
                if(decl.enclosingBodyDecl() == enclosingBodyDecl())
                    error((new StringBuilder()).append("duplicate declaration of local variable ").append(name()).toString());
            }
        } while(true);
        if(getParent().getParent() instanceof Block)
        {
            Block block = (Block)getParent().getParent();
            for(int i = 0; i < block.getNumStmt(); i++)
            {
                if(!(block.getStmt(i) instanceof Variable))
                    continue;
                Variable v = (Variable)block.getStmt(i);
                if(v.name().equals(name()) && v != this)
                    error((new StringBuilder()).append("duplicate declaration of local variable ").append(name()).toString());
            }

        }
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

    public boolean isBlankFinal()
    {
        ASTNode.State state = state();
        return isFinal() && (!hasInit() || !getInit().isConstant());
    }

    public boolean isValue()
    {
        ASTNode.State state = state();
        return isFinal() && hasInit() && getInit().isConstant();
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
        if(v == this)
            return hasInit();
        else
            return hasInit() ? getInit().isDAafter(v) : isDAbefore(v);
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
        if(v == this)
            return !hasInit();
        else
            return hasInit() ? getInit().isDUafter(v) : isDUbefore(v);
    }

    public boolean declaresVariable(String name)
    {
        ASTNode.State state = state();
        return name().equals(name);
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
        ASTNode.State state = state();
        return getTypeAccess().type();
    }

    public boolean isParameter()
    {
        ASTNode.State state = state();
        return false;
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

    public boolean isMethodParameter()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isConstructorParameter()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isExceptionHandlerParameter()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isLocalVariable()
    {
        ASTNode.State state = state();
        return true;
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
        return !hasInit();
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

    public Constant constant()
    {
        if(constant_computed)
            return constant_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        constant_value = constant_compute();
        if(isFinal && num == state().boundariesCrossed)
            constant_computed = true;
        return constant_value;
    }

    private Constant constant_compute()
    {
        return type().cast(getInit().constant());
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
        Collection tts = new LinkedList();
        tts.add(type());
        return tts;
    }

    public boolean modifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean hasAnnotationSuppressWarnings(String s)
    {
        ASTNode.State state = state();
        return getModifiers().hasAnnotationSuppressWarnings(s);
    }

    public boolean suppressWarnings(String type)
    {
        ASTNode.State state = state();
        return hasAnnotationSuppressWarnings(type) || withinSuppressWarnings(type);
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

    public TypeDecl hostType()
    {
        ASTNode.State state = state();
        TypeDecl hostType_value = getParent().Define_TypeDecl_hostType(this, null);
        return hostType_value;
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

    public boolean withinSuppressWarnings(String s)
    {
        ASTNode.State state = state();
        boolean withinSuppressWarnings_String_value = getParent().Define_boolean_withinSuppressWarnings(this, null, s);
        return withinSuppressWarnings_String_value;
    }

    public boolean resourcePreviouslyDeclared(String name)
    {
        ASTNode.State state = state();
        boolean resourcePreviouslyDeclared_String_value = getParent().Define_boolean_resourcePreviouslyDeclared(this, null, name);
        return resourcePreviouslyDeclared_String_value;
    }

    public boolean Define_boolean_isSource(ASTNode caller, ASTNode child)
    {
        if(caller == getInitOptNoTransform())
            return true;
        else
            return getParent().Define_boolean_isSource(this, caller);
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getInitOptNoTransform())
            return isDAbefore(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getInitOptNoTransform())
            return isDUbefore(v);
        else
            return getParent().Define_boolean_isDUbefore(this, caller, v);
    }

    public boolean Define_boolean_mayBeFinal(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBeFinal(this, caller);
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeAccessNoTransform())
            return NameType.TYPE_NAME;
        else
            return getParent().Define_NameType_nameType(this, caller);
    }

    public TypeDecl Define_TypeDecl_declType(ASTNode caller, ASTNode child)
    {
        if(caller == getInitOptNoTransform())
            return type();
        else
            return getParent().Define_TypeDecl_declType(this, caller);
    }

    public boolean Define_boolean_mayUseAnnotationTarget(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getModifiersNoTransform())
            return name.equals("LOCAL_VARIABLE");
        else
            return getParent().Define_boolean_mayUseAnnotationTarget(this, caller, name);
    }

    public TypeDecl Define_TypeDecl_assignConvertedType(ASTNode caller, ASTNode child)
    {
        if(caller == getInitOptNoTransform())
            return type();
        else
            return getParent().Define_TypeDecl_assignConvertedType(this, caller);
    }

    public TypeDecl Define_TypeDecl_expectedType(ASTNode caller, ASTNode child)
    {
        if(caller == getInitOptNoTransform())
            return type().componentType();
        else
            return getParent().Define_TypeDecl_expectedType(this, caller);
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

    private VariableDeclaration iterElem;
    public Local local;
    protected String tokenString_ID;
    public int IDstart;
    public int IDend;
    protected Map isDAafter_Variable_values;
    protected Map isDUafter_Variable_values;
    protected boolean constant_computed;
    protected Constant constant_value;
    protected boolean sourceVariableDecl_computed;
    protected Variable sourceVariableDecl_value;
    protected boolean throwTypes_computed;
    protected Collection throwTypes_value;
    protected boolean localNum_computed;
    protected int localNum_value;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructorAccess.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.Local;
import soot.Value;
import soot.jimple.NullConstant;

// Referenced classes of package soot.JastAddJ:
//            Access, ConstructorDecl, VarAccess, Variable, 
//            ASTNode, List, Expr, ArrayTypeAccess, 
//            ArrayCreationExpr, Opt, ArrayInit, ClassDecl, 
//            Body, SimpleSet, TypeDecl, ParameterDeclaration, 
//            NameType

public class ConstructorAccess extends Access
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        decls_computed = false;
        decls_value = null;
        decl_computed = false;
        decl_value = null;
        type_computed = false;
        type_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ConstructorAccess clone()
        throws CloneNotSupportedException
    {
        ConstructorAccess node = (ConstructorAccess)super.clone();
        node.decls_computed = false;
        node.decls_value = null;
        node.decl_computed = false;
        node.decl_value = null;
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ConstructorAccess copy()
    {
        try
        {
            ConstructorAccess node = clone();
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

    public ConstructorAccess fullCopy()
    {
        ConstructorAccess tree = copy();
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
        for(int i = 0; i < decl().getNumException(); i++)
        {
            TypeDecl exceptionType = decl().getException(i).type();
            if(!handlesException(exceptionType))
                error((new StringBuilder()).append("").append(this).append(" may throw uncaught exception ").append(exceptionType.fullName()).toString());
        }

    }

    protected boolean reachedException(TypeDecl catchType)
    {
        for(int i = 0; i < decl().getNumException(); i++)
        {
            TypeDecl exceptionType = decl().getException(i).type();
            if(catchType.mayCatch(exceptionType))
                return true;
        }

        return super.reachedException(catchType);
    }

    public void nameCheck()
    {
        super.nameCheck();
        if(decls().isEmpty())
            error((new StringBuilder()).append("no constructor named ").append(this).toString());
        if(decls().size() > 1 && validArgs())
        {
            error((new StringBuilder()).append("several most specific constructors for ").append(this).toString());
            for(Iterator iter = decls().iterator(); iter.hasNext(); error((new StringBuilder()).append("         ").append(((ConstructorDecl)iter.next()).signature()).toString()));
        }
    }

    public void toString(StringBuffer s)
    {
        s.append(name());
        s.append("(");
        if(getNumArg() > 0)
        {
            getArg(0).toString(s);
            for(int i = 1; i < getNumArg(); i++)
            {
                s.append(", ");
                getArg(i).toString(s);
            }

        }
        s.append(")");
    }

    public void checkModifiers()
    {
        if(decl().isDeprecated() && !withinDeprecatedAnnotation() && hostType().topLevelType() != decl().hostType().topLevelType() && !withinSuppressWarnings("deprecation"))
            warning((new StringBuilder()).append(decl().signature()).append(" in ").append(decl().hostType().typeName()).append(" has been deprecated").toString());
    }

    protected void transformEnumConstructors()
    {
        super.transformEnumConstructors();
        getArgList().insertChild(new VarAccess("@p0"), 0);
        getArgList().insertChild(new VarAccess("@p1"), 1);
    }

    public void addEnclosingVariables()
    {
        if(!addEnclosingVariables)
            return;
        addEnclosingVariables = false;
        decl().addEnclosingVariables();
        Variable v;
        for(Iterator iter = decl().hostType().enclosingVariables().iterator(); iter.hasNext(); getArgList().add(new VarAccess((new StringBuilder()).append("val$").append(v.name()).toString())))
            v = (Variable)iter.next();

    }

    public void refined_Transformations_ConstructorAccess_transformation()
    {
        addEnclosingVariables();
        if(decl().isPrivate() && decl().hostType() != hostType())
            decl().createAccessor();
        super.transformation();
    }

    public void collectTypesToSignatures(Collection set)
    {
        super.collectTypesToSignatures(set);
        addDependencyIfNeeded(set, decl().erasedConstructor().hostType());
    }

    public ConstructorAccess()
    {
        addEnclosingVariables = true;
        decls_computed = false;
        decl_computed = false;
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
        setChild(new List(), 0);
    }

    public ConstructorAccess(String p0, List p1)
    {
        addEnclosingVariables = true;
        decls_computed = false;
        decl_computed = false;
        type_computed = false;
        setID(p0);
        setChild(p1, 0);
    }

    public ConstructorAccess(Symbol p0, List p1)
    {
        addEnclosingVariables = true;
        decls_computed = false;
        decl_computed = false;
        type_computed = false;
        setID(p0);
        setChild(p1, 0);
    }

    protected int numChildren()
    {
        return 1;
    }

    public boolean mayHaveRewrite()
    {
        return false;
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

    public void setArgList(List list)
    {
        setChild(list, 0);
    }

    public int getNumArg()
    {
        return getArgList().getNumChild();
    }

    public int getNumArgNoTransform()
    {
        return getArgListNoTransform().getNumChildNoTransform();
    }

    public Expr getArg(int i)
    {
        return (Expr)getArgList().getChild(i);
    }

    public void addArg(Expr node)
    {
        List list = parent != null && state != null ? getArgList() : getArgListNoTransform();
        list.addChild(node);
    }

    public void addArgNoTransform(Expr node)
    {
        List list = getArgListNoTransform();
        list.addChild(node);
    }

    public void setArg(Expr node, int i)
    {
        List list = getArgList();
        list.setChild(node, i);
    }

    public List getArgs()
    {
        return getArgList();
    }

    public List getArgsNoTransform()
    {
        return getArgListNoTransform();
    }

    public List getArgList()
    {
        List list = (List)getChild(0);
        list.getNumChild();
        return list;
    }

    public List getArgListNoTransform()
    {
        return (List)getChildNoTransform(0);
    }

    public void transformation()
    {
        if(decl().isVariableArity() && !invokesVariableArityAsArray())
        {
            List list = new List();
            for(int i = 0; i < decl().getNumParameter() - 1; i++)
                list.add(getArg(i).fullCopy());

            List last = new List();
            for(int i = decl().getNumParameter() - 1; i < getNumArg(); i++)
                last.add(getArg(i).fullCopy());

            Access typeAccess = decl().lastParameter().type().elementType().createQualifiedAccess();
            for(int i = 0; i < decl().lastParameter().type().dimension(); i++)
                typeAccess = new ArrayTypeAccess(typeAccess);

            list.add(new ArrayCreationExpr(typeAccess, new Opt(new ArrayInit(last))));
            setArgList(list);
        }
        refined_Transformations_ConstructorAccess_transformation();
    }

    public Value eval(Body b)
    {
        b.setLine(this);
        ConstructorDecl c = decl().erasedConstructor();
        Local base = b.emitThis(hostType());
        int index = 0;
        ArrayList list = new ArrayList();
        if(c.needsEnclosing())
            list.add(asImmediate(b, b.newParameterRef(hostType().enclosingType().getSootType(), index++, this)));
        if(c.needsSuperEnclosing())
        {
            TypeDecl superClass = ((ClassDecl)hostType()).superclass();
            list.add(asImmediate(b, b.newParameterRef(superClass.enclosingType().getSootType(), index++, this)));
        }
        for(int i = 0; i < getNumArg(); i++)
            list.add(asImmediate(b, getArg(i).type().emitCastTo(b, getArg(i), c.getParameter(i).type())));

        if(decl().isPrivate() && decl().hostType() != hostType())
        {
            list.add(asImmediate(b, NullConstant.v()));
            b.add(b.newInvokeStmt(b.newSpecialInvokeExpr(base, decl().erasedConstructor().createAccessor().sootRef(), list, this), this));
            return base;
        } else
        {
            return b.newSpecialInvokeExpr(base, c.sootRef(), list, this);
        }
    }

    public boolean isDAafter(Variable v)
    {
        ASTNode.State state = state();
        return decl().isDAafter(v);
    }

    public boolean isDUafter(Variable v)
    {
        ASTNode.State state = state();
        return decl().isDUafter(v);
    }

    public boolean applicableAndAccessible(ConstructorDecl decl)
    {
        ASTNode.State state = state();
        return decl.applicable(getArgList()) && decl.accessibleFrom(hostType());
    }

    public SimpleSet decls()
    {
        if(decls_computed)
            return decls_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        decls_value = decls_compute();
        if(isFinal && num == state().boundariesCrossed)
            decls_computed = true;
        return decls_value;
    }

    private SimpleSet decls_compute()
    {
        return chooseConstructor(lookupConstructor(), getArgList());
    }

    public ConstructorDecl decl()
    {
        if(decl_computed)
            return decl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        decl_value = decl_compute();
        if(isFinal && num == state().boundariesCrossed)
            decl_computed = true;
        return decl_value;
    }

    private ConstructorDecl decl_compute()
    {
        SimpleSet decls = decls();
        if(decls.size() == 1)
            return (ConstructorDecl)decls.iterator().next();
        else
            return unknownConstructor();
    }

    public boolean validArgs()
    {
        ASTNode.State state = state();
        for(int i = 0; i < getNumArg(); i++)
            if(getArg(i).type().isUnknown())
                return false;

        return true;
    }

    public String name()
    {
        ASTNode.State state = state();
        return "this";
    }

    public NameType predNameType()
    {
        ASTNode.State state = state();
        return NameType.AMBIGUOUS_NAME;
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
        return decl().type();
    }

    public int arity()
    {
        ASTNode.State state = state();
        return getNumArg();
    }

    public boolean invokesVariableArityAsArray()
    {
        ASTNode.State state = state();
        if(!decl().isVariableArity())
            return false;
        if(arity() != decl().arity())
            return false;
        else
            return getArg(getNumArg() - 1).type().methodInvocationConversionTo(decl().lastParameter().type());
    }

    public boolean handlesException(TypeDecl exceptionType)
    {
        ASTNode.State state = state();
        boolean handlesException_TypeDecl_value = getParent().Define_boolean_handlesException(this, null, exceptionType);
        return handlesException_TypeDecl_value;
    }

    public Collection lookupConstructor()
    {
        ASTNode.State state = state();
        Collection lookupConstructor_value = getParent().Define_Collection_lookupConstructor(this, null);
        return lookupConstructor_value;
    }

    public ConstructorDecl unknownConstructor()
    {
        ASTNode.State state = state();
        ConstructorDecl unknownConstructor_value = getParent().Define_ConstructorDecl_unknownConstructor(this, null);
        return unknownConstructor_value;
    }

    public Collection Define_Collection_lookupMethod(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getArgListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return unqualifiedScope().lookupMethod(name);
        } else
        {
            return getParent().Define_Collection_lookupMethod(this, caller, name);
        }
    }

    public boolean Define_boolean_hasPackage(ASTNode caller, ASTNode child, String packageName)
    {
        if(caller == getArgListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return unqualifiedScope().hasPackage(packageName);
        } else
        {
            return getParent().Define_boolean_hasPackage(this, caller, packageName);
        }
    }

    public SimpleSet Define_SimpleSet_lookupType(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getArgListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return unqualifiedScope().lookupType(name);
        } else
        {
            return getParent().Define_SimpleSet_lookupType(this, caller, name);
        }
    }

    public SimpleSet Define_SimpleSet_lookupVariable(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getArgListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return unqualifiedScope().lookupVariable(name);
        } else
        {
            return getParent().Define_SimpleSet_lookupVariable(this, caller, name);
        }
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getArgListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return NameType.EXPRESSION_NAME;
        } else
        {
            return getParent().Define_NameType_nameType(this, caller);
        }
    }

    public String Define_String_methodHost(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return unqualifiedScope().methodHost();
    }

    public boolean Define_boolean_inExplicitConstructorInvocation(ASTNode caller, ASTNode child)
    {
        if(caller == getArgListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return true;
        } else
        {
            return getParent().Define_boolean_inExplicitConstructorInvocation(this, caller);
        }
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile Access clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Expr clone()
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

    protected boolean addEnclosingVariables;
    protected String tokenString_ID;
    public int IDstart;
    public int IDend;
    protected boolean decls_computed;
    protected SimpleSet decls_value;
    protected boolean decl_computed;
    protected ConstructorDecl decl_value;
    protected boolean type_computed;
    protected TypeDecl type_value;
}

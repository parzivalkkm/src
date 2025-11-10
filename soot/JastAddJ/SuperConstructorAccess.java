// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SuperConstructorAccess.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.ArrayList;
import java.util.Collection;
import soot.*;
import soot.jimple.NullConstant;

// Referenced classes of package soot.JastAddJ:
//            ConstructorAccess, ClassDecl, ASTNode, List, 
//            Expr, TypeDecl, Body, ConstructorDecl, 
//            ParameterDeclaration, NameType, SimpleSet, Variable, 
//            Access

public class SuperConstructorAccess extends ConstructorAccess
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        decls_computed = false;
        decls_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public SuperConstructorAccess clone()
        throws CloneNotSupportedException
    {
        SuperConstructorAccess node = (SuperConstructorAccess)super.clone();
        node.decls_computed = false;
        node.decls_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public SuperConstructorAccess copy()
    {
        try
        {
            SuperConstructorAccess node = clone();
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

    public SuperConstructorAccess fullCopy()
    {
        SuperConstructorAccess tree = copy();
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

    public void nameCheck()
    {
        super.nameCheck();
        TypeDecl c = hostType();
        TypeDecl s = ((TypeDecl) (!c.isClassDecl() || !((ClassDecl)c).hasSuperclass() ? unknownType() : ((TypeDecl) (((ClassDecl)c).superclass()))));
        if(isQualified())
            if(!s.isInnerType() || s.inStaticContext())
                error((new StringBuilder()).append("the super type ").append(s.typeName()).append(" of ").append(c.typeName()).append(" is not an inner class").toString());
            else
            if(!qualifier().type().instanceOf(s.enclosingType()))
                error((new StringBuilder()).append("The type of this primary expression, ").append(qualifier().type().typeName()).append(" is not enclosing the super type, ").append(s.typeName()).append(", of ").append(c.typeName()).toString());
        if(!isQualified() && s.isInnerType() && !c.isInnerType())
            error((new StringBuilder()).append("no enclosing instance for ").append(s.typeName()).append(" when accessed in ").append(this).toString());
        if(s.isInnerType() && hostType().instanceOf(s.enclosingType()))
            error("cannot reference this before supertype constructor has been called");
    }

    public void transformation()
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

    public SuperConstructorAccess()
    {
        decls_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
        setChild(new List(), 0);
    }

    public SuperConstructorAccess(String p0, List p1)
    {
        decls_computed = false;
        setID(p0);
        setChild(p1, 0);
    }

    public SuperConstructorAccess(Symbol p0, List p1)
    {
        decls_computed = false;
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

    public Value eval(Body b)
    {
        ConstructorDecl c = decl().erasedConstructor();
        Local base = b.emitThis(hostType());
        int index = 0;
        ArrayList list = new ArrayList();
        if(c.needsEnclosing())
            if(hasPrevExpr() && !prevExpr().isTypeAccess())
                list.add(asImmediate(b, prevExpr().eval(b)));
            else
            if(hostType().needsSuperEnclosing())
            {
                Type type = ((ClassDecl)hostType()).superclass().enclosingType().getSootType();
                if(hostType().needsEnclosing())
                    list.add(asImmediate(b, b.newParameterRef(type, 1, this)));
                else
                    list.add(asImmediate(b, b.newParameterRef(type, 0, this)));
            } else
            {
                list.add(emitThis(b, superConstructorQualifier(c.hostType().enclosingType())));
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
        return isDAbefore(v);
    }

    public boolean isDUafter(Variable v)
    {
        ASTNode.State state = state();
        return isDUbefore(v);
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
        Collection c = !hasPrevExpr() || prevExpr().isTypeAccess() ? lookupSuperConstructor() : hostType().lookupSuperConstructor();
        return chooseConstructor(c, getArgList());
    }

    public String name()
    {
        ASTNode.State state = state();
        return "super";
    }

    public boolean isSuperConstructorAccess()
    {
        ASTNode.State state = state();
        return true;
    }

    public NameType predNameType()
    {
        ASTNode.State state = state();
        return NameType.EXPRESSION_NAME;
    }

    public Collection lookupSuperConstructor()
    {
        ASTNode.State state = state();
        Collection lookupSuperConstructor_value = getParent().Define_Collection_lookupSuperConstructor(this, null);
        return lookupSuperConstructor_value;
    }

    public TypeDecl enclosingInstance()
    {
        ASTNode.State state = state();
        TypeDecl enclosingInstance_value = getParent().Define_TypeDecl_enclosingInstance(this, null);
        return enclosingInstance_value;
    }

    public boolean Define_boolean_hasPackage(ASTNode caller, ASTNode child, String packageName)
    {
        if(caller == getArgListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return unqualifiedScope().hasPackage(packageName);
        } else
        {
            return super.Define_boolean_hasPackage(caller, child, packageName);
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
            return super.Define_SimpleSet_lookupVariable(caller, child, name);
        }
    }

    public boolean Define_boolean_inExplicitConstructorInvocation(ASTNode caller, ASTNode child)
    {
        if(caller == getArgListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return true;
        } else
        {
            return super.Define_boolean_inExplicitConstructorInvocation(caller, child);
        }
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile ConstructorAccess fullCopy()
    {
        return fullCopy();
    }

    public volatile ConstructorAccess copy()
    {
        return copy();
    }

    public volatile ConstructorAccess clone()
        throws CloneNotSupportedException
    {
        return clone();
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

    protected boolean decls_computed;
    protected SimpleSet decls_value;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Access.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.*;

// Referenced classes of package soot.JastAddJ:
//            Expr, Dims, ArrayTypeWithSizeAccess, ArrayTypeAccess, 
//            ConstructorDecl, ParameterDeclaration, Opt, TypeDecl, 
//            List, Variable, SimpleSet, Body, 
//            AbstractDot, NameType, ASTNode

public abstract class Access extends Expr
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        prevExpr_computed = false;
        prevExpr_value = null;
        hasPrevExpr_computed = false;
        type_computed = false;
        type_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public Access clone()
        throws CloneNotSupportedException
    {
        Access node = (Access)super.clone();
        node.prevExpr_computed = false;
        node.prevExpr_value = null;
        node.hasPrevExpr_computed = false;
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public Access addArrayDims(List list)
    {
        Access a = this;
        for(int i = 0; i < list.getNumChildNoTransform(); i++)
        {
            Dims dims = (Dims)list.getChildNoTransform(i);
            Opt opt = dims.getExprOpt();
            if(opt.getNumChildNoTransform() == 1)
                a = new ArrayTypeWithSizeAccess(a, (Expr)opt.getChildNoTransform(0));
            else
                a = new ArrayTypeAccess(a);
            a.setStart(dims.start());
            a.setEnd(dims.end());
        }

        return a;
    }

    protected TypeDecl superConstructorQualifier(TypeDecl targetEnclosingType)
    {
        TypeDecl enclosing;
        for(enclosing = hostType(); !enclosing.instanceOf(targetEnclosingType); enclosing = enclosing.enclosingType());
        return enclosing;
    }

    public Value emitLoadLocalInNestedClass(Body b, Variable v)
    {
        if(inExplicitConstructorInvocation() && (enclosingBodyDecl() instanceof ConstructorDecl))
        {
            ConstructorDecl c = (ConstructorDecl)enclosingBodyDecl();
            return ((ParameterDeclaration)c.parameterDeclaration(v.name()).iterator().next()).local;
        } else
        {
            return b.newInstanceFieldRef(b.emitThis(hostType()), Scene.v().makeFieldRef(hostType().getSootClassDecl(), (new StringBuilder()).append("val$").append(v.name()).toString(), v.type().getSootType(), false), this);
        }
    }

    public Local emitThis(Body b, TypeDecl targetDecl)
    {
        b.setLine(this);
        if(targetDecl == hostType())
            return b.emitThis(hostType());
        TypeDecl enclosing = hostType();
        Local base;
        if(inExplicitConstructorInvocation())
        {
            base = asLocal(b, b.newParameterRef(enclosing.enclosingType().getSootType(), 0, this));
            enclosing = enclosing.enclosing();
        } else
        {
            base = b.emitThis(hostType());
        }
        for(; enclosing != targetDecl; enclosing = enclosing.enclosingType())
        {
            Local next = b.newTemp(enclosing.enclosingType().getSootType());
            b.add(b.newAssignStmt(next, b.newInstanceFieldRef(base, enclosing.getSootField("this$0", enclosing.enclosingType()).makeRef(), this), this));
            base = next;
        }

        return base;
    }

    public void addArraySize(Body body, ArrayList arraylist)
    {
    }

    public Access()
    {
        prevExpr_computed = false;
        hasPrevExpr_computed = false;
        type_computed = false;
    }

    public void init$Children()
    {
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public Expr unqualifiedScope()
    {
        ASTNode.State state = state();
        return ((Expr) (isQualified() ? nestedScope() : this));
    }

    public boolean isQualified()
    {
        ASTNode.State state = state();
        return hasPrevExpr();
    }

    public Expr qualifier()
    {
        ASTNode.State state = state();
        return prevExpr();
    }

    public Access lastAccess()
    {
        ASTNode.State state = state();
        return this;
    }

    public Expr prevExpr()
    {
        if(prevExpr_computed)
            return prevExpr_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        prevExpr_value = prevExpr_compute();
        if(isFinal && num == state().boundariesCrossed)
            prevExpr_computed = true;
        return prevExpr_value;
    }

    private Expr prevExpr_compute()
    {
        if(isLeftChildOfDot())
        {
            if(parentDot().isRightChildOfDot())
                return parentDot().parentDot().leftSide();
        } else
        if(isRightChildOfDot())
            return parentDot().leftSide();
        throw new Error((new StringBuilder()).append(this).append(" does not have a previous expression").toString());
    }

    public boolean hasPrevExpr()
    {
        if(hasPrevExpr_computed)
            return hasPrevExpr_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        hasPrevExpr_value = hasPrevExpr_compute();
        if(isFinal && num == state().boundariesCrossed)
            hasPrevExpr_computed = true;
        return hasPrevExpr_value;
    }

    private boolean hasPrevExpr_compute()
    {
        if(isLeftChildOfDot())
        {
            if(parentDot().isRightChildOfDot())
                return true;
        } else
        if(isRightChildOfDot())
            return true;
        return false;
    }

    public NameType predNameType()
    {
        ASTNode.State state = state();
        return NameType.NO_NAME;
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
        return unknownType();
    }

    public boolean isDiamond()
    {
        ASTNode.State state = state();
        return false;
    }

    public Access substituted(Collection original, List substitution)
    {
        ASTNode.State state = state();
        return (Access)cloneSubtree();
    }

    public Expr nestedScope()
    {
        ASTNode.State state = state();
        Expr nestedScope_value = getParent().Define_Expr_nestedScope(this, null);
        return nestedScope_value;
    }

    public TypeDecl unknownType()
    {
        ASTNode.State state = state();
        TypeDecl unknownType_value = getParent().Define_TypeDecl_unknownType(this, null);
        return unknownType_value;
    }

    public Variable unknownField()
    {
        ASTNode.State state = state();
        Variable unknownField_value = getParent().Define_Variable_unknownField(this, null);
        return unknownField_value;
    }

    public boolean withinSuppressWarnings(String s)
    {
        ASTNode.State state = state();
        boolean withinSuppressWarnings_String_value = getParent().Define_boolean_withinSuppressWarnings(this, null, s);
        return withinSuppressWarnings_String_value;
    }

    public boolean withinDeprecatedAnnotation()
    {
        ASTNode.State state = state();
        boolean withinDeprecatedAnnotation_value = getParent().Define_boolean_withinDeprecatedAnnotation(this, null);
        return withinDeprecatedAnnotation_value;
    }

    public boolean inExplicitConstructorInvocation()
    {
        ASTNode.State state = state();
        boolean inExplicitConstructorInvocation_value = getParent().Define_boolean_inExplicitConstructorInvocation(this, null);
        return inExplicitConstructorInvocation_value;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile Expr clone()
        throws CloneNotSupportedException
    {
        return clone();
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

    protected boolean prevExpr_computed;
    protected Expr prevExpr_value;
    protected boolean hasPrevExpr_computed;
    protected boolean hasPrevExpr_value;
    protected boolean type_computed;
    protected TypeDecl type_value;
}

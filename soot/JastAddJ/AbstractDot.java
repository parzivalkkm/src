// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractDot.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            Access, ASTNode, Expr, Variable, 
//            NameType, TypeDecl, Body, Constant, 
//            SimpleSet

public class AbstractDot extends Access
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        isDAafter_Variable_values = null;
        isDUafter_Variable_values = null;
        type_computed = false;
        type_value = null;
        isDUbefore_Variable_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public AbstractDot clone()
        throws CloneNotSupportedException
    {
        AbstractDot node = (AbstractDot)super.clone();
        node.isDAafter_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.type_computed = false;
        node.type_value = null;
        node.isDUbefore_Variable_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public AbstractDot copy()
    {
        try
        {
            AbstractDot node = clone();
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

    public AbstractDot fullCopy()
    {
        AbstractDot tree = copy();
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
        getLeft().toString(s);
        if(!nextAccess().isArrayAccess())
            s.append(".");
        getRight().toString(s);
    }

    public Access extractLast()
    {
        return getRightNoTransform();
    }

    public void replaceLast(Access access)
    {
        setRight(access);
    }

    public void emitEvalBranch(Body b)
    {
        lastAccess().emitEvalBranch(b);
    }

    public Value eval(Body b)
    {
        return lastAccess().eval(b);
    }

    public Value emitStore(Body b, Value lvalue, Value rvalue, ASTNode location)
    {
        return lastAccess().emitStore(b, lvalue, rvalue, location);
    }

    public AbstractDot()
    {
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public AbstractDot(Expr p0, Access p1)
    {
        type_computed = false;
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

    public void setLeft(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getLeft()
    {
        return (Expr)getChild(0);
    }

    public Expr getLeftNoTransform()
    {
        return (Expr)getChildNoTransform(0);
    }

    public void setRight(Access node)
    {
        setChild(node, 1);
    }

    public Access getRight()
    {
        return (Access)getChild(1);
    }

    public Access getRightNoTransform()
    {
        return (Access)getChildNoTransform(1);
    }

    public Constant constant()
    {
        ASTNode.State state = state();
        return lastAccess().constant();
    }

    public boolean isConstant()
    {
        ASTNode.State state = state();
        return lastAccess().isConstant();
    }

    public Variable varDecl()
    {
        ASTNode.State state = state();
        return lastAccess().varDecl();
    }

    public boolean isDAafterTrue(Variable v)
    {
        ASTNode.State state = state();
        return isDAafter(v);
    }

    public boolean isDAafterFalse(Variable v)
    {
        ASTNode.State state = state();
        return isDAafter(v);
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
        return lastAccess().isDAafter(v);
    }

    public boolean isDUafterTrue(Variable v)
    {
        ASTNode.State state = state();
        return isDUafter(v);
    }

    public boolean isDUafterFalse(Variable v)
    {
        ASTNode.State state = state();
        return isDUafter(v);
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
        return lastAccess().isDUafter(v);
    }

    public String typeName()
    {
        ASTNode.State state = state();
        return lastAccess().typeName();
    }

    public boolean isTypeAccess()
    {
        ASTNode.State state = state();
        return getRight().isTypeAccess();
    }

    public boolean isMethodAccess()
    {
        ASTNode.State state = state();
        return getRight().isMethodAccess();
    }

    public boolean isFieldAccess()
    {
        ASTNode.State state = state();
        return getRight().isFieldAccess();
    }

    public boolean isSuperAccess()
    {
        ASTNode.State state = state();
        return getRight().isSuperAccess();
    }

    public boolean isThisAccess()
    {
        ASTNode.State state = state();
        return getRight().isThisAccess();
    }

    public boolean isPackageAccess()
    {
        ASTNode.State state = state();
        return getRight().isPackageAccess();
    }

    public boolean isArrayAccess()
    {
        ASTNode.State state = state();
        return getRight().isArrayAccess();
    }

    public boolean isClassAccess()
    {
        ASTNode.State state = state();
        return getRight().isClassAccess();
    }

    public boolean isSuperConstructorAccess()
    {
        ASTNode.State state = state();
        return getRight().isSuperConstructorAccess();
    }

    public boolean isQualified()
    {
        ASTNode.State state = state();
        return hasParentDot();
    }

    public Expr leftSide()
    {
        ASTNode.State state = state();
        return getLeft();
    }

    public Access rightSide()
    {
        ASTNode.State state = state();
        return (getRight() instanceof AbstractDot) ? (Access)((AbstractDot)getRight()).getLeft() : getRight();
    }

    public Access lastAccess()
    {
        ASTNode.State state = state();
        return getRight().lastAccess();
    }

    public Access nextAccess()
    {
        ASTNode.State state = state();
        return rightSide();
    }

    public Expr prevExpr()
    {
        ASTNode.State state = state();
        return leftSide();
    }

    public boolean hasPrevExpr()
    {
        ASTNode.State state = state();
        return true;
    }

    public NameType predNameType()
    {
        ASTNode.State state = state();
        return (getLeft() instanceof Access) ? ((Access)getLeft()).predNameType() : NameType.NO_NAME;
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
        return lastAccess().type();
    }

    public boolean isVariable()
    {
        ASTNode.State state = state();
        return lastAccess().isVariable();
    }

    public boolean staticContextQualifier()
    {
        ASTNode.State state = state();
        return lastAccess().staticContextQualifier();
    }

    public boolean definesLabel()
    {
        ASTNode.State state = state();
        return getParent().definesLabel();
    }

    public boolean canBeTrue()
    {
        ASTNode.State state = state();
        return lastAccess().canBeTrue();
    }

    public boolean canBeFalse()
    {
        ASTNode.State state = state();
        return lastAccess().canBeFalse();
    }

    public boolean isDUbefore(Variable v)
    {
        Object _parameters = v;
        if(isDUbefore_Variable_values == null)
            isDUbefore_Variable_values = new HashMap(4);
        if(isDUbefore_Variable_values.containsKey(_parameters))
            return ((Boolean)isDUbefore_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDUbefore_Variable_value = getParent().Define_boolean_isDUbefore(this, null, v);
        if(isFinal && num == state().boundariesCrossed)
            isDUbefore_Variable_values.put(_parameters, Boolean.valueOf(isDUbefore_Variable_value));
        return isDUbefore_Variable_value;
    }

    public boolean Define_boolean_isDest(ASTNode caller, ASTNode child)
    {
        if(caller == getLeftNoTransform())
            return false;
        else
            return getParent().Define_boolean_isDest(this, caller);
    }

    public boolean Define_boolean_isSource(ASTNode caller, ASTNode child)
    {
        if(caller == getLeftNoTransform())
            return true;
        else
            return getParent().Define_boolean_isSource(this, caller);
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getRightNoTransform())
            return getLeft().isDAafter(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getRightNoTransform())
            return getLeft().isDUafter(v);
        else
            return getParent().Define_boolean_isDUbefore(this, caller, v);
    }

    public Collection Define_Collection_lookupConstructor(ASTNode caller, ASTNode child)
    {
        if(caller == getRightNoTransform())
            return getLeft().type().constructors();
        else
            return getParent().Define_Collection_lookupConstructor(this, caller);
    }

    public Collection Define_Collection_lookupSuperConstructor(ASTNode caller, ASTNode child)
    {
        if(caller == getRightNoTransform())
            return getLeft().type().lookupSuperConstructor();
        else
            return getParent().Define_Collection_lookupSuperConstructor(this, caller);
    }

    public Expr Define_Expr_nestedScope(ASTNode caller, ASTNode child)
    {
        if(caller == getLeftNoTransform())
            return ((Expr) (isQualified() ? nestedScope() : this));
        if(caller == getRightNoTransform())
            return ((Expr) (isQualified() ? nestedScope() : this));
        else
            return getParent().Define_Expr_nestedScope(this, caller);
    }

    public Collection Define_Collection_lookupMethod(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getRightNoTransform())
            return getLeft().type().memberMethods(name);
        else
            return getParent().Define_Collection_lookupMethod(this, caller, name);
    }

    public boolean Define_boolean_hasPackage(ASTNode caller, ASTNode child, String packageName)
    {
        if(caller == getRightNoTransform())
            return getLeft().hasQualifiedPackage(packageName);
        else
            return getParent().Define_boolean_hasPackage(this, caller, packageName);
    }

    public SimpleSet Define_SimpleSet_lookupType(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getRightNoTransform())
            return getLeft().qualifiedLookupType(name);
        else
            return getParent().Define_SimpleSet_lookupType(this, caller, name);
    }

    public SimpleSet Define_SimpleSet_lookupVariable(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getRightNoTransform())
            return getLeft().qualifiedLookupVariable(name);
        else
            return getParent().Define_SimpleSet_lookupVariable(this, caller, name);
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getLeftNoTransform())
            return getRight().predNameType();
        else
            return getParent().Define_NameType_nameType(this, caller);
    }

    public TypeDecl Define_TypeDecl_enclosingInstance(ASTNode caller, ASTNode child)
    {
        if(caller == getRightNoTransform())
            return getLeft().type();
        else
            return getParent().Define_TypeDecl_enclosingInstance(this, caller);
    }

    public String Define_String_methodHost(ASTNode caller, ASTNode child)
    {
        if(caller == getRightNoTransform())
            return getLeft().type().typeName();
        else
            return getParent().Define_String_methodHost(this, caller);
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

    protected Map isDAafter_Variable_values;
    protected Map isDUafter_Variable_values;
    protected boolean type_computed;
    protected TypeDecl type_value;
    protected Map isDUbefore_Variable_values;
}

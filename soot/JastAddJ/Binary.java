// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Binary.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.HashMap;
import java.util.Map;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            Expr, ASTNode, TypeDecl, Variable, 
//            Body

public abstract class Binary extends Expr
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        isConstant_visited = -1;
        isConstant_computed = false;
        isConstant_initialized = false;
        isDAafterTrue_Variable_values = null;
        isDAafterFalse_Variable_values = null;
        isDAafter_Variable_values = null;
        isDUafter_Variable_values = null;
        isDUbefore_Variable_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public Binary clone()
        throws CloneNotSupportedException
    {
        Binary node = (Binary)super.clone();
        node.isConstant_visited = -1;
        node.isConstant_computed = false;
        node.isConstant_initialized = false;
        node.isDAafterTrue_Variable_values = null;
        node.isDAafterFalse_Variable_values = null;
        node.isDAafter_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.isDUbefore_Variable_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public void toString(StringBuffer s)
    {
        getLeftOperand().toString(s);
        s.append(printOp());
        getRightOperand().toString(s);
    }

    public Value eval(Body b)
    {
        return asLocal(b, emitOperation(b, getLeftOperand().type().emitCastTo(b, getLeftOperand(), type()), getRightOperand().type().emitCastTo(b, getRightOperand(), type())));
    }

    public Value emitShiftExpr(Body b)
    {
        return asLocal(b, emitOperation(b, getLeftOperand().type().emitCastTo(b, getLeftOperand(), type()), getRightOperand().type().emitCastTo(b, getRightOperand(), typeInt())));
    }

    public Value emitOperation(Body b, Value left, Value right)
    {
        throw new Error((new StringBuilder()).append("emitOperation not implemented in ").append(getClass().getName()).toString());
    }

    public Binary()
    {
        isConstant_visited = -1;
        isConstant_computed = false;
        isConstant_initialized = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public Binary(Expr p0, Expr p1)
    {
        isConstant_visited = -1;
        isConstant_computed = false;
        isConstant_initialized = false;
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

    public void setLeftOperand(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getLeftOperand()
    {
        return (Expr)getChild(0);
    }

    public Expr getLeftOperandNoTransform()
    {
        return (Expr)getChildNoTransform(0);
    }

    public void setRightOperand(Expr node)
    {
        setChild(node, 1);
    }

    public Expr getRightOperand()
    {
        return (Expr)getChild(1);
    }

    public Expr getRightOperandNoTransform()
    {
        return (Expr)getChildNoTransform(1);
    }

    private TypeDecl refined_ConstantExpression_Binary_binaryNumericPromotedType()
    {
        TypeDecl leftType = left().type();
        TypeDecl rightType = right().type();
        if(leftType.isString())
            return leftType;
        if(rightType.isString())
            return rightType;
        if(leftType.isNumericType() && rightType.isNumericType())
            return leftType.binaryNumericPromotion(rightType);
        if(leftType.isBoolean() && rightType.isBoolean())
            return leftType;
        else
            return unknownType();
    }

    public abstract String printOp();

    public boolean isConstant()
    {
        if(isConstant_computed)
            return isConstant_value;
        ASTNode.State state = state();
        if(!isConstant_initialized)
        {
            isConstant_initialized = true;
            isConstant_value = false;
        }
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            do
            {
                isConstant_visited = state.CIRCLE_INDEX;
                state.CHANGE = false;
                boolean new_isConstant_value = isConstant_compute();
                if(new_isConstant_value != isConstant_value)
                    state.CHANGE = true;
                isConstant_value = new_isConstant_value;
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            if(isFinal && num == state().boundariesCrossed)
            {
                isConstant_computed = true;
            } else
            {
                state.RESET_CYCLE = true;
                isConstant_compute();
                state.RESET_CYCLE = false;
                isConstant_computed = false;
                isConstant_initialized = false;
            }
            state.IN_CIRCLE = false;
            return isConstant_value;
        }
        if(isConstant_visited != state.CIRCLE_INDEX)
        {
            isConstant_visited = state.CIRCLE_INDEX;
            if(state.RESET_CYCLE)
            {
                isConstant_computed = false;
                isConstant_initialized = false;
                isConstant_visited = -1;
                return isConstant_value;
            }
            boolean new_isConstant_value = isConstant_compute();
            if(new_isConstant_value != isConstant_value)
                state.CHANGE = true;
            isConstant_value = new_isConstant_value;
            return isConstant_value;
        } else
        {
            return isConstant_value;
        }
    }

    private boolean isConstant_compute()
    {
        return getLeftOperand().isConstant() && getRightOperand().isConstant();
    }

    public Expr left()
    {
        ASTNode.State state = state();
        return getLeftOperand();
    }

    public Expr right()
    {
        ASTNode.State state = state();
        return getRightOperand();
    }

    public TypeDecl binaryNumericPromotedType()
    {
        ASTNode.State state = state();
        TypeDecl leftType = left().type();
        TypeDecl rightType = right().type();
        if(leftType.isBoolean() && rightType.isBoolean())
            return leftType.isReferenceType() ? leftType.unboxed() : leftType;
        else
            return refined_ConstantExpression_Binary_binaryNumericPromotedType();
    }

    public boolean isDAafterTrue(Variable v)
    {
        Object _parameters = v;
        if(isDAafterTrue_Variable_values == null)
            isDAafterTrue_Variable_values = new HashMap(4);
        if(isDAafterTrue_Variable_values.containsKey(_parameters))
            return ((Boolean)isDAafterTrue_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDAafterTrue_Variable_value = isDAafterTrue_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDAafterTrue_Variable_values.put(_parameters, Boolean.valueOf(isDAafterTrue_Variable_value));
        return isDAafterTrue_Variable_value;
    }

    private boolean isDAafterTrue_compute(Variable v)
    {
        return getRightOperand().isDAafter(v) || isFalse();
    }

    public boolean isDAafterFalse(Variable v)
    {
        Object _parameters = v;
        if(isDAafterFalse_Variable_values == null)
            isDAafterFalse_Variable_values = new HashMap(4);
        if(isDAafterFalse_Variable_values.containsKey(_parameters))
            return ((Boolean)isDAafterFalse_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDAafterFalse_Variable_value = isDAafterFalse_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDAafterFalse_Variable_values.put(_parameters, Boolean.valueOf(isDAafterFalse_Variable_value));
        return isDAafterFalse_Variable_value;
    }

    private boolean isDAafterFalse_compute(Variable v)
    {
        return getRightOperand().isDAafter(v) || isTrue();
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
        return getRightOperand().isDAafter(v);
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
        return getRightOperand().isDUafter(v);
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

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getRightOperandNoTransform())
            return getLeftOperand().isDAafter(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getRightOperandNoTransform())
            return getLeftOperand().isDUafter(v);
        else
            return getParent().Define_boolean_isDUbefore(this, caller, v);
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

    protected int isConstant_visited;
    protected boolean isConstant_computed;
    protected boolean isConstant_initialized;
    protected boolean isConstant_value;
    protected Map isDAafterTrue_Variable_values;
    protected Map isDAafterFalse_Variable_values;
    protected Map isDAafter_Variable_values;
    protected Map isDUafter_Variable_values;
    protected Map isDUbefore_Variable_values;
}

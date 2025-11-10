// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConditionalExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.ArrayList;
import soot.Local;
import soot.Value;
import soot.jimple.Stmt;

// Referenced classes of package soot.JastAddJ:
//            Expr, ASTNode, TypeDecl, Body, 
//            Constant, Variable

public class ConditionalExpr extends Expr
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        constant_computed = false;
        constant_value = null;
        isConstant_computed = false;
        booleanOperator_computed = false;
        type_computed = false;
        type_value = null;
        else_branch_label_computed = false;
        else_branch_label_value = null;
        then_branch_label_computed = false;
        then_branch_label_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ConditionalExpr clone()
        throws CloneNotSupportedException
    {
        ConditionalExpr node = (ConditionalExpr)super.clone();
        node.constant_computed = false;
        node.constant_value = null;
        node.isConstant_computed = false;
        node.booleanOperator_computed = false;
        node.type_computed = false;
        node.type_value = null;
        node.else_branch_label_computed = false;
        node.else_branch_label_value = null;
        node.then_branch_label_computed = false;
        node.then_branch_label_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ConditionalExpr copy()
    {
        try
        {
            ConditionalExpr node = clone();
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

    public ConditionalExpr fullCopy()
    {
        ConditionalExpr tree = copy();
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
        getCondition().toString(s);
        s.append(" ? ");
        getTrueExpr().toString(s);
        s.append(" : ");
        getFalseExpr().toString(s);
    }

    public void typeCheck()
    {
        if(!getCondition().type().isBoolean())
            error("The first operand of a conditional expression must be a boolean");
        if(type().isUnknown() && !getTrueExpr().type().isUnknown() && !getFalseExpr().type().isUnknown())
            error("The types of the second and third operand in this conditional expression do not match");
    }

    public Value eval(Body b)
    {
        b.setLine(this);
        if(type().isBoolean())
            return emitBooleanCondition(b);
        Local result = b.newTemp(type().getSootType());
        Stmt endBranch = newLabel();
        getCondition().emitEvalBranch(b);
        if(getCondition().canBeTrue())
        {
            b.addLabel(then_branch_label());
            b.add(b.newAssignStmt(result, getTrueExpr().type().emitCastTo(b, getTrueExpr(), type()), this));
            if(getCondition().canBeFalse())
                b.add(b.newGotoStmt(endBranch, this));
        }
        if(getCondition().canBeFalse())
        {
            b.addLabel(else_branch_label());
            b.add(b.newAssignStmt(result, getFalseExpr().type().emitCastTo(b, getFalseExpr(), type()), this));
        }
        b.addLabel(endBranch);
        return result;
    }

    public void emitEvalBranch(Body b)
    {
        b.setLine(this);
        Stmt endBranch = newLabel();
        getCondition().emitEvalBranch(b);
        b.addLabel(then_branch_label());
        if(getCondition().canBeTrue())
        {
            getTrueExpr().emitEvalBranch(b);
            b.add(b.newGotoStmt(true_label(), this));
        }
        b.addLabel(else_branch_label());
        if(getCondition().canBeFalse())
        {
            getFalseExpr().emitEvalBranch(b);
            b.add(b.newGotoStmt(true_label(), this));
        }
    }

    public ConditionalExpr()
    {
        constant_computed = false;
        isConstant_computed = false;
        booleanOperator_computed = false;
        type_computed = false;
        else_branch_label_computed = false;
        then_branch_label_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[3];
    }

    public ConditionalExpr(Expr p0, Expr p1, Expr p2)
    {
        constant_computed = false;
        isConstant_computed = false;
        booleanOperator_computed = false;
        type_computed = false;
        else_branch_label_computed = false;
        then_branch_label_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setChild(p2, 2);
    }

    protected int numChildren()
    {
        return 3;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setCondition(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getCondition()
    {
        return (Expr)getChild(0);
    }

    public Expr getConditionNoTransform()
    {
        return (Expr)getChildNoTransform(0);
    }

    public void setTrueExpr(Expr node)
    {
        setChild(node, 1);
    }

    public Expr getTrueExpr()
    {
        return (Expr)getChild(1);
    }

    public Expr getTrueExprNoTransform()
    {
        return (Expr)getChildNoTransform(1);
    }

    public void setFalseExpr(Expr node)
    {
        setChild(node, 2);
    }

    public Expr getFalseExpr()
    {
        return (Expr)getChild(2);
    }

    public Expr getFalseExprNoTransform()
    {
        return (Expr)getChildNoTransform(2);
    }

    private TypeDecl refined_TypeAnalysis_ConditionalExpr_type()
    {
        TypeDecl trueType = getTrueExpr().type();
        TypeDecl falseType = getFalseExpr().type();
        if(trueType == falseType)
            return trueType;
        if(trueType.isNumericType() && falseType.isNumericType())
        {
            if(trueType.isByte() && falseType.isShort())
                return falseType;
            if(trueType.isShort() && falseType.isByte())
                return trueType;
            if((trueType.isByte() || trueType.isShort() || trueType.isChar()) && falseType.isInt() && getFalseExpr().isConstant() && getFalseExpr().representableIn(trueType))
                return trueType;
            if((falseType.isByte() || falseType.isShort() || falseType.isChar()) && trueType.isInt() && getTrueExpr().isConstant() && getTrueExpr().representableIn(falseType))
                return falseType;
            else
                return trueType.binaryNumericPromotion(falseType);
        }
        if(trueType.isBoolean() && falseType.isBoolean())
            return trueType;
        if(trueType.isReferenceType() && falseType.isNull())
            return trueType;
        if(trueType.isNull() && falseType.isReferenceType())
            return falseType;
        if(trueType.isReferenceType() && falseType.isReferenceType())
        {
            if(trueType.assignConversionTo(falseType, null))
                return falseType;
            if(falseType.assignConversionTo(trueType, null))
                return trueType;
            else
                return unknownType();
        } else
        {
            return unknownType();
        }
    }

    private TypeDecl refined_AutoBoxing_ConditionalExpr_type()
    {
        TypeDecl trueType = getTrueExpr().type();
        TypeDecl falseType = getFalseExpr().type();
        if(trueType.isBoolean() && falseType.isBoolean())
        {
            if(trueType == falseType)
                return trueType;
            if(trueType.isReferenceType())
                return trueType.unboxed();
            else
                return trueType;
        } else
        {
            return refined_TypeAnalysis_ConditionalExpr_type();
        }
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
        return type().questionColon(getCondition().constant(), getTrueExpr().constant(), getFalseExpr().constant());
    }

    public boolean isConstant()
    {
        if(isConstant_computed)
            return isConstant_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isConstant_value = isConstant_compute();
        if(isFinal && num == state().boundariesCrossed)
            isConstant_computed = true;
        return isConstant_value;
    }

    private boolean isConstant_compute()
    {
        return getCondition().isConstant() && getTrueExpr().isConstant() && getFalseExpr().isConstant();
    }

    public boolean booleanOperator()
    {
        if(booleanOperator_computed)
            return booleanOperator_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        booleanOperator_value = booleanOperator_compute();
        if(isFinal && num == state().boundariesCrossed)
            booleanOperator_computed = true;
        return booleanOperator_value;
    }

    private boolean booleanOperator_compute()
    {
        return getTrueExpr().type().isBoolean() && getFalseExpr().type().isBoolean();
    }

    public boolean isDAafterTrue(Variable v)
    {
        ASTNode.State state = state();
        return getTrueExpr().isDAafterTrue(v) && getFalseExpr().isDAafterTrue(v) || isFalse();
    }

    public boolean isDAafterFalse(Variable v)
    {
        ASTNode.State state = state();
        return getTrueExpr().isDAafterFalse(v) && getFalseExpr().isDAafterFalse(v) || isTrue();
    }

    public boolean isDAafter(Variable v)
    {
        ASTNode.State state = state();
        return booleanOperator() ? isDAafterTrue(v) && isDAafterFalse(v) : getTrueExpr().isDAafter(v) && getFalseExpr().isDAafter(v);
    }

    public boolean isDUafterTrue(Variable v)
    {
        ASTNode.State state = state();
        return getTrueExpr().isDUafterTrue(v) && getFalseExpr().isDUafterTrue(v);
    }

    public boolean isDUafterFalse(Variable v)
    {
        ASTNode.State state = state();
        return getTrueExpr().isDUafterFalse(v) && getFalseExpr().isDUafterFalse(v);
    }

    public boolean isDUafter(Variable v)
    {
        ASTNode.State state = state();
        return booleanOperator() ? isDUafterTrue(v) && isDUafterFalse(v) : getTrueExpr().isDUafter(v) && getFalseExpr().isDUafter(v);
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
        TypeDecl type = refined_AutoBoxing_ConditionalExpr_type();
        TypeDecl trueType = getTrueExpr().type();
        TypeDecl falseType = getFalseExpr().type();
        if(type.isUnknown())
        {
            if(!trueType.isReferenceType() && !trueType.boxed().isUnknown())
                trueType = trueType.boxed();
            if(!falseType.isReferenceType() && !falseType.boxed().isUnknown())
                falseType = falseType.boxed();
            ArrayList list = new ArrayList();
            list.add(trueType);
            list.add(falseType);
            return type.lookupLUBType(list);
        } else
        {
            return type;
        }
    }

    public boolean definesLabel()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean canBeTrue()
    {
        ASTNode.State state = state();
        return type().isBoolean() && (getTrueExpr().canBeTrue() && getFalseExpr().canBeTrue() || getCondition().isTrue() && getTrueExpr().canBeTrue() || getCondition().isFalse() && getFalseExpr().canBeTrue());
    }

    public boolean canBeFalse()
    {
        ASTNode.State state = state();
        return type().isBoolean() && (getTrueExpr().canBeFalse() && getFalseExpr().canBeFalse() || getCondition().isTrue() && getTrueExpr().canBeFalse() || getCondition().isFalse() && getFalseExpr().canBeFalse());
    }

    public Stmt else_branch_label()
    {
        if(else_branch_label_computed)
            return else_branch_label_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        else_branch_label_value = else_branch_label_compute();
        if(isFinal && num == state().boundariesCrossed)
            else_branch_label_computed = true;
        return else_branch_label_value;
    }

    private Stmt else_branch_label_compute()
    {
        return newLabel();
    }

    public Stmt then_branch_label()
    {
        if(then_branch_label_computed)
            return then_branch_label_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        then_branch_label_value = then_branch_label_compute();
        if(isFinal && num == state().boundariesCrossed)
            then_branch_label_computed = true;
        return then_branch_label_value;
    }

    private Stmt then_branch_label_compute()
    {
        return newLabel();
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getFalseExprNoTransform())
            return getCondition().isDAafterFalse(v);
        if(caller == getTrueExprNoTransform())
            return getCondition().isDAafterTrue(v);
        if(caller == getConditionNoTransform())
            return isDAbefore(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getFalseExprNoTransform())
            return getCondition().isDUafterFalse(v);
        if(caller == getTrueExprNoTransform())
            return getCondition().isDUafterTrue(v);
        if(caller == getConditionNoTransform())
            return isDUbefore(v);
        else
            return getParent().Define_boolean_isDUbefore(this, caller, v);
    }

    public Stmt Define_soot_jimple_Stmt_condition_false_label(ASTNode caller, ASTNode child)
    {
        if(caller == getFalseExprNoTransform())
            return false_label();
        if(caller == getTrueExprNoTransform())
            return false_label();
        if(caller == getConditionNoTransform())
            return else_branch_label();
        else
            return getParent().Define_soot_jimple_Stmt_condition_false_label(this, caller);
    }

    public Stmt Define_soot_jimple_Stmt_condition_true_label(ASTNode caller, ASTNode child)
    {
        if(caller == getFalseExprNoTransform())
            return true_label();
        if(caller == getTrueExprNoTransform())
            return true_label();
        if(caller == getConditionNoTransform())
            return then_branch_label();
        else
            return getParent().Define_soot_jimple_Stmt_condition_true_label(this, caller);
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

    protected boolean constant_computed;
    protected Constant constant_value;
    protected boolean isConstant_computed;
    protected boolean isConstant_value;
    protected boolean booleanOperator_computed;
    protected boolean booleanOperator_value;
    protected boolean type_computed;
    protected TypeDecl type_value;
    protected boolean else_branch_label_computed;
    protected Stmt else_branch_label_value;
    protected boolean then_branch_label_computed;
    protected Stmt then_branch_label_value;
}

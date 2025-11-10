// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JAssignStmt.java

package soot.jimple.internal;

import java.util.List;
import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractDefinitionStmt, RValueBox, VariableBox

public class JAssignStmt extends AbstractDefinitionStmt
    implements AssignStmt
{
    public static class LinkedRValueBox extends RValueBox
    {

        public void setOtherBox(ValueBox otherBox)
        {
            this.otherBox = otherBox;
        }

        public boolean canContainValue(Value v)
        {
            if(super.canContainValue(v))
                return otherBox == null || (v instanceof Immediate) || (otherBox.getValue() instanceof Immediate);
            else
                return false;
        }

        ValueBox otherBox;

        public LinkedRValueBox(Value v)
        {
            super(v);
            otherBox = null;
        }
    }

    public static class LinkedVariableBox extends VariableBox
    {

        public void setOtherBox(ValueBox otherBox)
        {
            this.otherBox = otherBox;
        }

        public boolean canContainValue(Value v)
        {
            if(super.canContainValue(v))
                return otherBox == null || (v instanceof Immediate) || (otherBox.getValue() instanceof Immediate);
            else
                return false;
        }

        ValueBox otherBox;

        public LinkedVariableBox(Value v)
        {
            super(v);
            otherBox = null;
        }
    }


    public JAssignStmt(Value variable, Value rvalue)
    {
        this(((ValueBox) (new LinkedVariableBox(variable))), ((ValueBox) (new LinkedRValueBox(rvalue))));
        ((LinkedVariableBox)leftBox).setOtherBox(rightBox);
        ((LinkedRValueBox)rightBox).setOtherBox(leftBox);
        if(!leftBox.canContainValue(variable) || !rightBox.canContainValue(rvalue))
            throw new RuntimeException((new StringBuilder()).append("Illegal assignment statement. Make sure that either left side or right hand side has a local or constant.Variable is class ").append(variable.getClass().getName()).append("(").append(leftBox.canContainValue(variable)).append(") and rvalue is class ").append(rvalue.getClass().getName()).append("(").append(rightBox.canContainValue(rvalue)).append(").").toString());
        else
            return;
    }

    protected JAssignStmt(ValueBox variableBox, ValueBox rvalueBox)
    {
        super(variableBox, rvalueBox);
        if(leftBox instanceof LinkedVariableBox)
            ((LinkedVariableBox)leftBox).setOtherBox(rightBox);
        if(rightBox instanceof LinkedRValueBox)
            ((LinkedRValueBox)rightBox).setOtherBox(leftBox);
    }

    public boolean containsInvokeExpr()
    {
        return getRightOp() instanceof InvokeExpr;
    }

    public InvokeExpr getInvokeExpr()
    {
        return (InvokeExpr)getInvokeExprBox().getValue();
    }

    public ValueBox getInvokeExprBox()
    {
        if(!containsInvokeExpr())
            throw new RuntimeException("getInvokeExprBox() called with no invokeExpr present!");
        else
            return rightBox;
    }

    public boolean containsArrayRef()
    {
        return (getLeftOp() instanceof ArrayRef) || (getRightOp() instanceof ArrayRef);
    }

    public ArrayRef getArrayRef()
    {
        return (ArrayRef)getArrayRefBox().getValue();
    }

    public ValueBox getArrayRefBox()
    {
        if(!containsArrayRef())
            throw new RuntimeException("getArrayRefBox() called with no ArrayRef present!");
        else
            return (leftBox.getValue() instanceof ArrayRef) ? leftBox : rightBox;
    }

    public boolean containsFieldRef()
    {
        return (getLeftOp() instanceof FieldRef) || (getRightOp() instanceof FieldRef);
    }

    public FieldRef getFieldRef()
    {
        return (FieldRef)getFieldRefBox().getValue();
    }

    public ValueBox getFieldRefBox()
    {
        if(!containsFieldRef())
            throw new RuntimeException("getFieldRefBox() called with no FieldRef present!");
        else
            return (leftBox.getValue() instanceof FieldRef) ? leftBox : rightBox;
    }

    public List getUnitBoxes()
    {
        Value rValue = rightBox.getValue();
        if(rValue instanceof UnitBoxOwner)
            return ((UnitBoxOwner)rValue).getUnitBoxes();
        else
            return super.getUnitBoxes();
    }

    public String toString()
    {
        return (new StringBuilder()).append(leftBox.getValue().toString()).append(" = ").append(rightBox.getValue().toString()).toString();
    }

    public void toString(UnitPrinter up)
    {
        leftBox.toString(up);
        up.literal(" = ");
        rightBox.toString(up);
    }

    public Object clone()
    {
        return new JAssignStmt(Jimple.cloneIfNecessary(getLeftOp()), Jimple.cloneIfNecessary(getRightOp()));
    }

    public void setLeftOp(Value variable)
    {
        getLeftOpBox().setValue(variable);
    }

    public void setRightOp(Value rvalue)
    {
        getRightOpBox().setValue(rvalue);
    }

    public void apply(Switch sw)
    {
        ((StmtSwitch)sw).caseAssignStmt(this);
    }

    public void convertToBaf(final JimpleToBafContext context, final List out)
    {
        Value lvalue = getLeftOp();
        final Value rvalue = getRightOp();
        if((lvalue instanceof Local) && ((rvalue instanceof AddExpr) || (rvalue instanceof SubExpr)))
        {
            Local l = (Local)lvalue;
            BinopExpr expr = (BinopExpr)rvalue;
            Value op1 = expr.getOp1();
            Value op2 = expr.getOp2();
            if(IntType.v().equals(l.getType()))
            {
                boolean isValidCase = false;
                int x = 0;
                if(op1 == l && (op2 instanceof IntConstant))
                {
                    x = ((IntConstant)op2).value;
                    isValidCase = true;
                } else
                if((expr instanceof AddExpr) && op2 == l && (op1 instanceof IntConstant))
                {
                    x = ((IntConstant)op1).value;
                    isValidCase = true;
                }
                if(isValidCase && x >= -32768 && x <= 32767)
                {
                    Baf baf = Baf.v();
                    Unit u = baf.newIncInst(context.getBafLocalOfJimpleLocal(l), IntConstant.v((expr instanceof AddExpr) ? x : -x));
                    u.addAllTagsOf(this);
                    out.add(u);
                    return;
                }
            }
        }
        context.setCurrentUnit(this);
        lvalue.apply(new AbstractJimpleValueSwitch() {

            public void caseArrayRef(ArrayRef v)
            {
                ((ConvertToBaf)(ConvertToBaf)v.getBase()).convertToBaf(context, out);
                ((ConvertToBaf)(ConvertToBaf)v.getIndex()).convertToBaf(context, out);
                ((ConvertToBaf)rvalue).convertToBaf(context, out);
                Unit u = Baf.v().newArrayWriteInst(v.getType());
                u.addAllTagsOf(JAssignStmt.this);
                out.add(u);
            }

            public void caseInstanceFieldRef(InstanceFieldRef v)
            {
                ((ConvertToBaf)(ConvertToBaf)v.getBase()).convertToBaf(context, out);
                ((ConvertToBaf)rvalue).convertToBaf(context, out);
                Unit u = Baf.v().newFieldPutInst(v.getFieldRef());
                u.addAllTagsOf(JAssignStmt.this);
                out.add(u);
            }

            public void caseLocal(Local v)
            {
                ((ConvertToBaf)rvalue).convertToBaf(context, out);
                Unit u = Baf.v().newStoreInst(v.getType(), context.getBafLocalOfJimpleLocal(v));
                u.addAllTagsOf(JAssignStmt.this);
                out.add(u);
            }

            public void caseStaticFieldRef(StaticFieldRef v)
            {
                ((ConvertToBaf)rvalue).convertToBaf(context, out);
                Unit u = Baf.v().newStaticPutInst(v.getFieldRef());
                u.addAllTagsOf(JAssignStmt.this);
                out.add(u);
            }

            final JimpleToBafContext val$context;
            final List val$out;
            final Value val$rvalue;
            final JAssignStmt this$0;

            
            {
                this.this$0 = JAssignStmt.this;
                context = jimpletobafcontext;
                out = list;
                rvalue = value;
                super();
            }
        }
);
    }
}

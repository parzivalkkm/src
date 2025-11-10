// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JIfStmt.java

package soot.jimple.internal;

import java.util.*;
import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractStmt

public class JIfStmt extends AbstractStmt
    implements IfStmt
{

    public JIfStmt(Value condition, Unit target)
    {
        this(condition, Jimple.v().newStmtBox(target));
    }

    public JIfStmt(Value condition, UnitBox target)
    {
        this(Jimple.v().newConditionExprBox(condition), target);
    }

    protected JIfStmt(ValueBox conditionBox, UnitBox targetBox)
    {
        this.conditionBox = conditionBox;
        this.targetBox = targetBox;
        targetBoxes = Collections.singletonList(targetBox);
    }

    public Object clone()
    {
        return new JIfStmt(Jimple.cloneIfNecessary(getCondition()), getTarget());
    }

    public String toString()
    {
        Unit t = getTarget();
        String target = t.branches() ? "(branch)" : t.toString();
        return (new StringBuilder()).append("if ").append(getCondition().toString()).append(" ").append("goto").append(" ").append(target).toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("if ");
        conditionBox.toString(up);
        up.literal(" goto ");
        targetBox.toString(up);
    }

    public Value getCondition()
    {
        return conditionBox.getValue();
    }

    public void setCondition(Value condition)
    {
        conditionBox.setValue(condition);
    }

    public ValueBox getConditionBox()
    {
        return conditionBox;
    }

    public Stmt getTarget()
    {
        return (Stmt)targetBox.getUnit();
    }

    public void setTarget(Unit target)
    {
        targetBox.setUnit(target);
    }

    public UnitBox getTargetBox()
    {
        return targetBox;
    }

    public List getUseBoxes()
    {
        List useBoxes = new ArrayList(conditionBox.getValue().getUseBoxes());
        useBoxes.add(conditionBox);
        return useBoxes;
    }

    public final List getUnitBoxes()
    {
        return targetBoxes;
    }

    public void apply(Switch sw)
    {
        ((StmtSwitch)sw).caseIfStmt(this);
    }

    public void convertToBaf(JimpleToBafContext context, final List out)
    {
        BinopExpr cond = (BinopExpr)getCondition();
        final Value op1 = cond.getOp1();
        Value op2 = cond.getOp2();
        context.setCurrentUnit(this);
        if((op2 instanceof NullConstant) || (op1 instanceof NullConstant))
        {
            if(op2 instanceof NullConstant)
                ((ConvertToBaf)op1).convertToBaf(context, out);
            else
                ((ConvertToBaf)op2).convertToBaf(context, out);
            Unit u;
            if(cond instanceof EqExpr)
                u = Baf.v().newIfNullInst(Baf.v().newPlaceholderInst(getTarget()));
            else
            if(cond instanceof NeExpr)
                u = Baf.v().newIfNonNullInst(Baf.v().newPlaceholderInst(getTarget()));
            else
                throw new RuntimeException("invalid condition");
            u.addAllTagsOf(this);
            out.add(u);
            return;
        }
        if((op2 instanceof IntConstant) && ((IntConstant)op2).value == 0)
        {
            ((ConvertToBaf)op1).convertToBaf(context, out);
            cond.apply(new AbstractJimpleValueSwitch() {

                private void add(Unit u)
                {
                    u.addAllTagsOf(JIfStmt.this);
                    out.add(u);
                }

                public void caseEqExpr(EqExpr expr)
                {
                    add(Baf.v().newIfEqInst(Baf.v().newPlaceholderInst(getTarget())));
                }

                public void caseNeExpr(NeExpr expr)
                {
                    add(Baf.v().newIfNeInst(Baf.v().newPlaceholderInst(getTarget())));
                }

                public void caseLtExpr(LtExpr expr)
                {
                    add(Baf.v().newIfLtInst(Baf.v().newPlaceholderInst(getTarget())));
                }

                public void caseLeExpr(LeExpr expr)
                {
                    add(Baf.v().newIfLeInst(Baf.v().newPlaceholderInst(getTarget())));
                }

                public void caseGtExpr(GtExpr expr)
                {
                    add(Baf.v().newIfGtInst(Baf.v().newPlaceholderInst(getTarget())));
                }

                public void caseGeExpr(GeExpr expr)
                {
                    add(Baf.v().newIfGeInst(Baf.v().newPlaceholderInst(getTarget())));
                }

                final List val$out;
                final JIfStmt this$0;

            
            {
                this.this$0 = JIfStmt.this;
                out = list;
                super();
            }
            }
);
            return;
        }
        if((op1 instanceof IntConstant) && ((IntConstant)op1).value == 0)
        {
            ((ConvertToBaf)op2).convertToBaf(context, out);
            cond.apply(new AbstractJimpleValueSwitch() {

                private void add(Unit u)
                {
                    u.addAllTagsOf(JIfStmt.this);
                    out.add(u);
                }

                public void caseEqExpr(EqExpr expr)
                {
                    add(Baf.v().newIfEqInst(Baf.v().newPlaceholderInst(getTarget())));
                }

                public void caseNeExpr(NeExpr expr)
                {
                    add(Baf.v().newIfNeInst(Baf.v().newPlaceholderInst(getTarget())));
                }

                public void caseLtExpr(LtExpr expr)
                {
                    add(Baf.v().newIfGtInst(Baf.v().newPlaceholderInst(getTarget())));
                }

                public void caseLeExpr(LeExpr expr)
                {
                    add(Baf.v().newIfGeInst(Baf.v().newPlaceholderInst(getTarget())));
                }

                public void caseGtExpr(GtExpr expr)
                {
                    add(Baf.v().newIfLtInst(Baf.v().newPlaceholderInst(getTarget())));
                }

                public void caseGeExpr(GeExpr expr)
                {
                    add(Baf.v().newIfLeInst(Baf.v().newPlaceholderInst(getTarget())));
                }

                final List val$out;
                final JIfStmt this$0;

            
            {
                this.this$0 = JIfStmt.this;
                out = list;
                super();
            }
            }
);
            return;
        } else
        {
            ((ConvertToBaf)op1).convertToBaf(context, out);
            ((ConvertToBaf)op2).convertToBaf(context, out);
            cond.apply(new AbstractJimpleValueSwitch() {

                private void add(Unit u)
                {
                    u.addAllTagsOf(JIfStmt.this);
                    out.add(u);
                }

                public void caseEqExpr(EqExpr expr)
                {
                    add(Baf.v().newIfCmpEqInst(op1.getType(), Baf.v().newPlaceholderInst(getTarget())));
                }

                public void caseNeExpr(NeExpr expr)
                {
                    add(Baf.v().newIfCmpNeInst(op1.getType(), Baf.v().newPlaceholderInst(getTarget())));
                }

                public void caseLtExpr(LtExpr expr)
                {
                    add(Baf.v().newIfCmpLtInst(op1.getType(), Baf.v().newPlaceholderInst(getTarget())));
                }

                public void caseLeExpr(LeExpr expr)
                {
                    add(Baf.v().newIfCmpLeInst(op1.getType(), Baf.v().newPlaceholderInst(getTarget())));
                }

                public void caseGtExpr(GtExpr expr)
                {
                    add(Baf.v().newIfCmpGtInst(op1.getType(), Baf.v().newPlaceholderInst(getTarget())));
                }

                public void caseGeExpr(GeExpr expr)
                {
                    add(Baf.v().newIfCmpGeInst(op1.getType(), Baf.v().newPlaceholderInst(getTarget())));
                }

                final List val$out;
                final Value val$op1;
                final JIfStmt this$0;

            
            {
                this.this$0 = JIfStmt.this;
                out = list;
                op1 = value;
                super();
            }
            }
);
            return;
        }
    }

    public boolean fallsThrough()
    {
        return true;
    }

    public boolean branches()
    {
        return true;
    }

    protected final ValueBox conditionBox;
    protected final UnitBox targetBox;
    protected final List targetBoxes;
}

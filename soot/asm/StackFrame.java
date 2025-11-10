// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StackFrame.java

package soot.asm;

import java.util.ArrayList;
import soot.*;
import soot.jimple.*;

// Referenced classes of package soot.asm:
//            UnitContainer, Operand, AsmMethodSource, AsmUtil

final class StackFrame
{

    StackFrame(AsmMethodSource src)
    {
        this.src = src;
    }

    Operand[] out()
    {
        return out;
    }

    transient void in(Operand oprs[])
    {
        ArrayList in = this.in;
        if(in == null)
            in = this.in = new ArrayList(1);
        else
            in.clear();
        in.add(oprs);
        inStackLocals = new Local[oprs.length];
    }

    transient void boxes(ValueBox boxes[])
    {
        this.boxes = boxes;
    }

    transient void out(Operand oprs[])
    {
        out = oprs;
    }

    transient void mergeIn(Operand oprs[])
    {
        ArrayList in = this.in;
        if(((Operand[])in.get(0)).length != oprs.length)
            throw new IllegalArgumentException("Invalid in operands length!");
        int nrIn = in.size();
        boolean diff = false;
        for(int i = 0; i != oprs.length; i++)
        {
            Operand newOp = oprs[i];
            diff = true;
            Local stack = inStackLocals[i];
            if(stack != null)
            {
                if(newOp.stack == null)
                {
                    newOp.stack = stack;
                    AssignStmt as = Jimple.v().newAssignStmt(stack, newOp.value);
                    src.setUnit(newOp.insn, as);
                    newOp.updateBoxes();
                    continue;
                }
                Unit prev = src.getUnit(newOp.insn);
                boolean merge = true;
                if(prev instanceof UnitContainer)
                {
                    Unit aunit[] = ((UnitContainer)prev).units;
                    int k = aunit.length;
                    int l = 0;
                    do
                    {
                        if(l >= k)
                            break;
                        Unit t = aunit[l];
                        if(AsmUtil.alreadyExists(t, stack, newOp.stackOrValue()))
                        {
                            merge = false;
                            break;
                        }
                        l++;
                    } while(true);
                } else
                if(AsmUtil.alreadyExists(prev, stack, newOp.stackOrValue()))
                    merge = false;
                if(merge)
                {
                    AssignStmt as = Jimple.v().newAssignStmt(stack, newOp.stackOrValue());
                    src.mergeUnits(newOp.insn, as);
                    newOp.addBox(as.getRightOpBox());
                }
                continue;
            }
            int j = 0;
            do
            {
                if(j == nrIn)
                    break;
                stack = ((Operand[])in.get(j))[i].stack;
                if(stack != null)
                    break;
                j++;
            } while(true);
            if(stack == null)
            {
                stack = newOp.stack;
                if(stack == null)
                    stack = src.newStackLocal();
            }
            ValueBox box = boxes != null ? boxes[i] : null;
            for(int j = 0; j != nrIn; j++)
            {
                Operand prevOp = ((Operand[])in.get(j))[i];
                if(prevOp.stack == stack)
                    continue;
                prevOp.removeBox(box);
                if(prevOp.stack == null)
                {
                    prevOp.stack = stack;
                    AssignStmt as = Jimple.v().newAssignStmt(stack, prevOp.value);
                    src.setUnit(prevOp.insn, as);
                } else
                {
                    Unit u = src.getUnit(prevOp.insn);
                    DefinitionStmt as = (DefinitionStmt)(DefinitionStmt)((u instanceof UnitContainer) ? ((UnitContainer)u).getFirstUnit() : u);
                    ValueBox lvb = as.getLeftOpBox();
                    if(!$assertionsDisabled && lvb.getValue() != prevOp.stack)
                        throw new AssertionError("Invalid stack local!");
                    lvb.setValue(stack);
                    prevOp.stack = stack;
                }
                prevOp.updateBoxes();
            }

            if(newOp.stack != stack)
            {
                if(newOp.stack == null)
                {
                    newOp.stack = stack;
                    AssignStmt as = Jimple.v().newAssignStmt(stack, newOp.value);
                    src.setUnit(newOp.insn, as);
                } else
                {
                    Unit u = src.getUnit(newOp.insn);
                    DefinitionStmt as = (DefinitionStmt)(DefinitionStmt)((u instanceof UnitContainer) ? ((UnitContainer)u).getFirstUnit() : u);
                    ValueBox lvb = as.getLeftOpBox();
                    if(!$assertionsDisabled && lvb.getValue() != newOp.stack)
                        throw new AssertionError("Invalid stack local!");
                    lvb.setValue(stack);
                    newOp.stack = stack;
                }
                newOp.updateBoxes();
            }
            if(box != null)
                box.setValue(stack);
            inStackLocals[i] = stack;
        }

        if(diff)
            in.add(oprs);
    }

    private Operand out[];
    private Local inStackLocals[];
    private ValueBox boxes[];
    private ArrayList in;
    private final AsmMethodSource src;
    static final boolean $assertionsDisabled = !soot/asm/StackFrame.desiredAssertionStatus();

}

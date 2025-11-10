// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConditionalJumpInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.Instruction;
import soot.*;
import soot.dexpler.DexBody;
import soot.jimple.*;

// Referenced classes of package soot.dexpler.instructions:
//            JumpInstruction, DeferableInstruction, DexlibAbstractInstruction

public abstract class ConditionalJumpInstruction extends JumpInstruction
    implements DeferableInstruction
{

    public ConditionalJumpInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    protected abstract IfStmt ifStatement(DexBody dexbody);

    public void jimplify(DexBody body)
    {
        DexlibAbstractInstruction ins = getTargetInstruction(body);
        if(ins != null && ins.getUnit() != null)
        {
            IfStmt s = ifStatement(body);
            body.add(s);
            setUnit(s);
        } else
        {
            body.addDeferredJimplification(this);
            markerUnit = Jimple.v().newNopStmt();
            unit = markerUnit;
            body.add(markerUnit);
        }
    }

    public void deferredJimplify(DexBody body)
    {
        IfStmt s = ifStatement(body);
        body.getBody().getUnits().swapWith(markerUnit, s);
        setUnit(s);
    }

    protected ConditionExpr getComparisonExpr(DexBody body, int reg)
    {
        soot.Local one = body.getRegisterLocal(reg);
        return getComparisonExpr(((Immediate) (one)), ((Immediate) (IntConstant.v(0))));
    }

    protected ConditionExpr getComparisonExpr(Immediate one, Immediate other)
    {
        Opcode opcode = instruction.getOpcode();
        static class _cls1
        {

            static final int $SwitchMap$org$jf$dexlib2$Opcode[];

            static 
            {
                $SwitchMap$org$jf$dexlib2$Opcode = new int[Opcode.values().length];
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_EQ.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_EQZ.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_NE.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_NEZ.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_LT.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_LTZ.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_GE.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_GEZ.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_GT.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_GTZ.ordinal()] = 10;
                }
                catch(NoSuchFieldError nosuchfielderror9) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_LE.ordinal()] = 11;
                }
                catch(NoSuchFieldError nosuchfielderror10) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_LEZ.ordinal()] = 12;
                }
                catch(NoSuchFieldError nosuchfielderror11) { }
            }
        }

        switch(_cls1..SwitchMap.org.jf.dexlib2.Opcode[opcode.ordinal()])
        {
        case 1: // '\001'
        case 2: // '\002'
            return Jimple.v().newEqExpr(one, other);

        case 3: // '\003'
        case 4: // '\004'
            return Jimple.v().newNeExpr(one, other);

        case 5: // '\005'
        case 6: // '\006'
            return Jimple.v().newLtExpr(one, other);

        case 7: // '\007'
        case 8: // '\b'
            return Jimple.v().newGeExpr(one, other);

        case 9: // '\t'
        case 10: // '\n'
            return Jimple.v().newGtExpr(one, other);

        case 11: // '\013'
        case 12: // '\f'
            return Jimple.v().newLeExpr(one, other);
        }
        throw new RuntimeException("Instruction is not an IfTest(z) instruction.");
    }
}

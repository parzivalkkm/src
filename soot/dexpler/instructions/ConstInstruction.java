// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.*;
import soot.dexpler.DexBody;
import soot.dexpler.IDalvikTyper;
import soot.jimple.*;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction

public class ConstInstruction extends DexlibAbstractInstruction
{

    public ConstInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        int dest = ((OneRegisterInstruction)instruction).getRegisterA();
        Constant cst = getConstant(dest, body);
        soot.jimple.AssignStmt assign = Jimple.v().newAssignStmt(body.getRegisterLocal(dest), cst);
        setUnit(assign);
        addTags(assign);
        body.add(assign);
    }

    private Constant getConstant(int dest, DexBody body)
    {
        long literal = 0L;
        if(instruction instanceof WideLiteralInstruction)
            literal = ((WideLiteralInstruction)instruction).getWideLiteral();
        else
        if(instruction instanceof NarrowLiteralInstruction)
            literal = ((NarrowLiteralInstruction)instruction).getNarrowLiteral();
        else
            throw new RuntimeException("literal error: expected narrow or wide literal.");
        Opcode opcode = instruction.getOpcode();
        static class _cls1
        {

            static final int $SwitchMap$org$jf$dexlib2$Opcode[];

            static 
            {
                $SwitchMap$org$jf$dexlib2$Opcode = new int[Opcode.values().length];
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_4.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_16.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_HIGH16.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_WIDE_HIGH16.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_WIDE.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_WIDE_16.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_WIDE_32.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
            }
        }

        switch(_cls1..SwitchMap.org.jf.dexlib2.Opcode[opcode.ordinal()])
        {
        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
            return IntConstant.v((int)literal);

        case 4: // '\004'
            return IntConstant.v((int)literal);

        case 5: // '\005'
            return LongConstant.v(literal);

        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
            return LongConstant.v(literal);
        }
        throw new IllegalArgumentException("Expected a const or a const-wide instruction, got neither.");
    }

    boolean overridesRegister(int register)
    {
        OneRegisterInstruction i = (OneRegisterInstruction)instruction;
        int dest = i.getRegisterA();
        return register == dest;
    }
}

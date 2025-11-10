// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedInstruction.java

package org.jf.dexlib2.dexbacked.instruction;

import org.jf.dexlib2.*;
import org.jf.dexlib2.dexbacked.*;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.dexbacked.instruction:
//            DexBackedUnknownInstruction, DexBackedInstruction10t, DexBackedInstruction10x, DexBackedInstruction11n, 
//            DexBackedInstruction11x, DexBackedInstruction12x, DexBackedInstruction20bc, DexBackedInstruction20t, 
//            DexBackedInstruction21c, DexBackedInstruction21ih, DexBackedInstruction21lh, DexBackedInstruction21s, 
//            DexBackedInstruction21t, DexBackedInstruction22b, DexBackedInstruction22c, DexBackedInstruction22cs, 
//            DexBackedInstruction22s, DexBackedInstruction22t, DexBackedInstruction22x, DexBackedInstruction23x, 
//            DexBackedInstruction30t, DexBackedInstruction31c, DexBackedInstruction31i, DexBackedInstruction31t, 
//            DexBackedInstruction32x, DexBackedInstruction35c, DexBackedInstruction35ms, DexBackedInstruction35mi, 
//            DexBackedInstruction3rc, DexBackedInstruction3rmi, DexBackedInstruction3rms, DexBackedInstruction45cc, 
//            DexBackedInstruction4rcc, DexBackedInstruction51l, DexBackedPackedSwitchPayload, DexBackedSparseSwitchPayload, 
//            DexBackedArrayPayload

public abstract class DexBackedInstruction
    implements Instruction
{

    public DexBackedInstruction(DexBackedDexFile dexFile, Opcode opcode, int instructionStart)
    {
        this.dexFile = dexFile;
        this.opcode = opcode;
        this.instructionStart = instructionStart;
    }

    public Opcode getOpcode()
    {
        return opcode;
    }

    public int getCodeUnits()
    {
        return opcode.format.size / 2;
    }

    public static Instruction readFrom(DexBackedDexFile dexFile, DexReader reader)
    {
        int opcodeValue = reader.peekUbyte();
        if(opcodeValue == 0)
            opcodeValue = reader.peekUshort();
        Opcode opcode = dexFile.getOpcodes().getOpcodeByValue(opcodeValue);
        Instruction instruction = buildInstruction(dexFile, opcode, (reader.getOffset() + reader.dexBuf.getBaseOffset()) - dexFile.getBuffer().getBaseOffset() - dexFile.getBaseDataOffset());
        reader.moveRelative(instruction.getCodeUnits() * 2);
        return instruction;
    }

    private static DexBackedInstruction buildInstruction(DexBackedDexFile dexFile, Opcode opcode, int instructionStartOffset)
    {
        if(opcode == null)
            return new DexBackedUnknownInstruction(dexFile, instructionStartOffset);
        static class _cls1
        {

            static final int $SwitchMap$org$jf$dexlib2$Format[];

            static 
            {
                $SwitchMap$org$jf$dexlib2$Format = new int[Format.values().length];
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format10t.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format10x.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format11n.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format11x.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format12x.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format20bc.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format20t.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format21c.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format21ih.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format21lh.ordinal()] = 10;
                }
                catch(NoSuchFieldError nosuchfielderror9) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format21s.ordinal()] = 11;
                }
                catch(NoSuchFieldError nosuchfielderror10) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format21t.ordinal()] = 12;
                }
                catch(NoSuchFieldError nosuchfielderror11) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format22b.ordinal()] = 13;
                }
                catch(NoSuchFieldError nosuchfielderror12) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format22c.ordinal()] = 14;
                }
                catch(NoSuchFieldError nosuchfielderror13) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format22cs.ordinal()] = 15;
                }
                catch(NoSuchFieldError nosuchfielderror14) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format22s.ordinal()] = 16;
                }
                catch(NoSuchFieldError nosuchfielderror15) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format22t.ordinal()] = 17;
                }
                catch(NoSuchFieldError nosuchfielderror16) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format22x.ordinal()] = 18;
                }
                catch(NoSuchFieldError nosuchfielderror17) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format23x.ordinal()] = 19;
                }
                catch(NoSuchFieldError nosuchfielderror18) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format30t.ordinal()] = 20;
                }
                catch(NoSuchFieldError nosuchfielderror19) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format31c.ordinal()] = 21;
                }
                catch(NoSuchFieldError nosuchfielderror20) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format31i.ordinal()] = 22;
                }
                catch(NoSuchFieldError nosuchfielderror21) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format31t.ordinal()] = 23;
                }
                catch(NoSuchFieldError nosuchfielderror22) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format32x.ordinal()] = 24;
                }
                catch(NoSuchFieldError nosuchfielderror23) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format35c.ordinal()] = 25;
                }
                catch(NoSuchFieldError nosuchfielderror24) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format35ms.ordinal()] = 26;
                }
                catch(NoSuchFieldError nosuchfielderror25) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format35mi.ordinal()] = 27;
                }
                catch(NoSuchFieldError nosuchfielderror26) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format3rc.ordinal()] = 28;
                }
                catch(NoSuchFieldError nosuchfielderror27) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format3rmi.ordinal()] = 29;
                }
                catch(NoSuchFieldError nosuchfielderror28) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format3rms.ordinal()] = 30;
                }
                catch(NoSuchFieldError nosuchfielderror29) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format45cc.ordinal()] = 31;
                }
                catch(NoSuchFieldError nosuchfielderror30) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format4rcc.ordinal()] = 32;
                }
                catch(NoSuchFieldError nosuchfielderror31) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format51l.ordinal()] = 33;
                }
                catch(NoSuchFieldError nosuchfielderror32) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.PackedSwitchPayload.ordinal()] = 34;
                }
                catch(NoSuchFieldError nosuchfielderror33) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.SparseSwitchPayload.ordinal()] = 35;
                }
                catch(NoSuchFieldError nosuchfielderror34) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.ArrayPayload.ordinal()] = 36;
                }
                catch(NoSuchFieldError nosuchfielderror35) { }
            }
        }

        switch(_cls1..SwitchMap.org.jf.dexlib2.Format[opcode.format.ordinal()])
        {
        case 1: // '\001'
            return new DexBackedInstruction10t(dexFile, opcode, instructionStartOffset);

        case 2: // '\002'
            return new DexBackedInstruction10x(dexFile, opcode, instructionStartOffset);

        case 3: // '\003'
            return new DexBackedInstruction11n(dexFile, opcode, instructionStartOffset);

        case 4: // '\004'
            return new DexBackedInstruction11x(dexFile, opcode, instructionStartOffset);

        case 5: // '\005'
            return new DexBackedInstruction12x(dexFile, opcode, instructionStartOffset);

        case 6: // '\006'
            return new DexBackedInstruction20bc(dexFile, opcode, instructionStartOffset);

        case 7: // '\007'
            return new DexBackedInstruction20t(dexFile, opcode, instructionStartOffset);

        case 8: // '\b'
            return new DexBackedInstruction21c(dexFile, opcode, instructionStartOffset);

        case 9: // '\t'
            return new DexBackedInstruction21ih(dexFile, opcode, instructionStartOffset);

        case 10: // '\n'
            return new DexBackedInstruction21lh(dexFile, opcode, instructionStartOffset);

        case 11: // '\013'
            return new DexBackedInstruction21s(dexFile, opcode, instructionStartOffset);

        case 12: // '\f'
            return new DexBackedInstruction21t(dexFile, opcode, instructionStartOffset);

        case 13: // '\r'
            return new DexBackedInstruction22b(dexFile, opcode, instructionStartOffset);

        case 14: // '\016'
            return new DexBackedInstruction22c(dexFile, opcode, instructionStartOffset);

        case 15: // '\017'
            return new DexBackedInstruction22cs(dexFile, opcode, instructionStartOffset);

        case 16: // '\020'
            return new DexBackedInstruction22s(dexFile, opcode, instructionStartOffset);

        case 17: // '\021'
            return new DexBackedInstruction22t(dexFile, opcode, instructionStartOffset);

        case 18: // '\022'
            return new DexBackedInstruction22x(dexFile, opcode, instructionStartOffset);

        case 19: // '\023'
            return new DexBackedInstruction23x(dexFile, opcode, instructionStartOffset);

        case 20: // '\024'
            return new DexBackedInstruction30t(dexFile, opcode, instructionStartOffset);

        case 21: // '\025'
            return new DexBackedInstruction31c(dexFile, opcode, instructionStartOffset);

        case 22: // '\026'
            return new DexBackedInstruction31i(dexFile, opcode, instructionStartOffset);

        case 23: // '\027'
            return new DexBackedInstruction31t(dexFile, opcode, instructionStartOffset);

        case 24: // '\030'
            return new DexBackedInstruction32x(dexFile, opcode, instructionStartOffset);

        case 25: // '\031'
            return new DexBackedInstruction35c(dexFile, opcode, instructionStartOffset);

        case 26: // '\032'
            return new DexBackedInstruction35ms(dexFile, opcode, instructionStartOffset);

        case 27: // '\033'
            return new DexBackedInstruction35mi(dexFile, opcode, instructionStartOffset);

        case 28: // '\034'
            return new DexBackedInstruction3rc(dexFile, opcode, instructionStartOffset);

        case 29: // '\035'
            return new DexBackedInstruction3rmi(dexFile, opcode, instructionStartOffset);

        case 30: // '\036'
            return new DexBackedInstruction3rms(dexFile, opcode, instructionStartOffset);

        case 31: // '\037'
            return new DexBackedInstruction45cc(dexFile, opcode, instructionStartOffset);

        case 32: // ' '
            return new DexBackedInstruction4rcc(dexFile, opcode, instructionStartOffset);

        case 33: // '!'
            return new DexBackedInstruction51l(dexFile, opcode, instructionStartOffset);

        case 34: // '"'
            return new DexBackedPackedSwitchPayload(dexFile, instructionStartOffset);

        case 35: // '#'
            return new DexBackedSparseSwitchPayload(dexFile, instructionStartOffset);

        case 36: // '$'
            return new DexBackedArrayPayload(dexFile, instructionStartOffset);
        }
        throw new ExceptionWithContext("Unexpected opcode format: %s", new Object[] {
            opcode.format.toString()
        });
    }

    public final DexBackedDexFile dexFile;
    public final Opcode opcode;
    public final int instructionStart;
}

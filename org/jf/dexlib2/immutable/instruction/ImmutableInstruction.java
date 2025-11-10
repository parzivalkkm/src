// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction.java

package org.jf.dexlib2.immutable.instruction;

import com.google.common.collect.ImmutableList;
import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.formats.*;
import org.jf.dexlib2.util.Preconditions;
import org.jf.util.ImmutableConverter;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction10t, ImmutableUnknownInstruction, ImmutableInstruction10x, ImmutableInstruction11n, 
//            ImmutableInstruction11x, ImmutableInstruction12x, ImmutableInstruction20bc, ImmutableInstruction20t, 
//            ImmutableInstruction21c, ImmutableInstruction21ih, ImmutableInstruction21lh, ImmutableInstruction21s, 
//            ImmutableInstruction21t, ImmutableInstruction22b, ImmutableInstruction22c, ImmutableInstruction22cs, 
//            ImmutableInstruction22s, ImmutableInstruction22t, ImmutableInstruction22x, ImmutableInstruction23x, 
//            ImmutableInstruction30t, ImmutableInstruction31c, ImmutableInstruction31i, ImmutableInstruction31t, 
//            ImmutableInstruction32x, ImmutableInstruction35c, ImmutableInstruction35mi, ImmutableInstruction35ms, 
//            ImmutableInstruction3rc, ImmutableInstruction3rmi, ImmutableInstruction3rms, ImmutableInstruction45cc, 
//            ImmutableInstruction4rcc, ImmutableInstruction51l, ImmutablePackedSwitchPayload, ImmutableSparseSwitchPayload, 
//            ImmutableArrayPayload

public abstract class ImmutableInstruction
    implements Instruction
{

    protected ImmutableInstruction(Opcode opcode)
    {
        Preconditions.checkFormat(opcode, getFormat());
        this.opcode = opcode;
    }

    public static ImmutableInstruction of(Instruction instruction)
    {
        if(instruction instanceof ImmutableInstruction)
            return (ImmutableInstruction)instruction;
        static class _cls2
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
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format35mi.ordinal()] = 26;
                }
                catch(NoSuchFieldError nosuchfielderror25) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Format[Format.Format35ms.ordinal()] = 27;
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

        switch(_cls2..SwitchMap.org.jf.dexlib2.Format[instruction.getOpcode().format.ordinal()])
        {
        case 1: // '\001'
            return ImmutableInstruction10t.of((Instruction10t)instruction);

        case 2: // '\002'
            if(instruction instanceof UnknownInstruction)
                return ImmutableUnknownInstruction.of((UnknownInstruction)instruction);
            else
                return ImmutableInstruction10x.of((Instruction10x)instruction);

        case 3: // '\003'
            return ImmutableInstruction11n.of((Instruction11n)instruction);

        case 4: // '\004'
            return ImmutableInstruction11x.of((Instruction11x)instruction);

        case 5: // '\005'
            return ImmutableInstruction12x.of((Instruction12x)instruction);

        case 6: // '\006'
            return ImmutableInstruction20bc.of((Instruction20bc)instruction);

        case 7: // '\007'
            return ImmutableInstruction20t.of((Instruction20t)instruction);

        case 8: // '\b'
            return ImmutableInstruction21c.of((Instruction21c)instruction);

        case 9: // '\t'
            return ImmutableInstruction21ih.of((Instruction21ih)instruction);

        case 10: // '\n'
            return ImmutableInstruction21lh.of((Instruction21lh)instruction);

        case 11: // '\013'
            return ImmutableInstruction21s.of((Instruction21s)instruction);

        case 12: // '\f'
            return ImmutableInstruction21t.of((Instruction21t)instruction);

        case 13: // '\r'
            return ImmutableInstruction22b.of((Instruction22b)instruction);

        case 14: // '\016'
            return ImmutableInstruction22c.of((Instruction22c)instruction);

        case 15: // '\017'
            return ImmutableInstruction22cs.of((Instruction22cs)instruction);

        case 16: // '\020'
            return ImmutableInstruction22s.of((Instruction22s)instruction);

        case 17: // '\021'
            return ImmutableInstruction22t.of((Instruction22t)instruction);

        case 18: // '\022'
            return ImmutableInstruction22x.of((Instruction22x)instruction);

        case 19: // '\023'
            return ImmutableInstruction23x.of((Instruction23x)instruction);

        case 20: // '\024'
            return ImmutableInstruction30t.of((Instruction30t)instruction);

        case 21: // '\025'
            return ImmutableInstruction31c.of((Instruction31c)instruction);

        case 22: // '\026'
            return ImmutableInstruction31i.of((Instruction31i)instruction);

        case 23: // '\027'
            return ImmutableInstruction31t.of((Instruction31t)instruction);

        case 24: // '\030'
            return ImmutableInstruction32x.of((Instruction32x)instruction);

        case 25: // '\031'
            return ImmutableInstruction35c.of((Instruction35c)instruction);

        case 26: // '\032'
            return ImmutableInstruction35mi.of((Instruction35mi)instruction);

        case 27: // '\033'
            return ImmutableInstruction35ms.of((Instruction35ms)instruction);

        case 28: // '\034'
            return ImmutableInstruction3rc.of((Instruction3rc)instruction);

        case 29: // '\035'
            return ImmutableInstruction3rmi.of((Instruction3rmi)instruction);

        case 30: // '\036'
            return ImmutableInstruction3rms.of((Instruction3rms)instruction);

        case 31: // '\037'
            return ImmutableInstruction45cc.of((Instruction45cc)instruction);

        case 32: // ' '
            return ImmutableInstruction4rcc.of((Instruction4rcc)instruction);

        case 33: // '!'
            return ImmutableInstruction51l.of((Instruction51l)instruction);

        case 34: // '"'
            return ImmutablePackedSwitchPayload.of((PackedSwitchPayload)instruction);

        case 35: // '#'
            return ImmutableSparseSwitchPayload.of((SparseSwitchPayload)instruction);

        case 36: // '$'
            return ImmutableArrayPayload.of((ArrayPayload)instruction);
        }
        throw new RuntimeException("Unexpected instruction type");
    }

    public Opcode getOpcode()
    {
        return opcode;
    }

    public abstract Format getFormat();

    public int getCodeUnits()
    {
        return getFormat().size / 2;
    }

    public static ImmutableList immutableListOf(Iterable list)
    {
        return CONVERTER.toList(list);
    }

    protected final Opcode opcode;
    private static final ImmutableConverter CONVERTER = new ImmutableConverter() {

        protected boolean isImmutable(Instruction item)
        {
            return item instanceof ImmutableInstruction;
        }

        protected ImmutableInstruction makeImmutable(Instruction item)
        {
            return ImmutableInstruction.of(item);
        }

        protected volatile Object makeImmutable(Object obj)
        {
            return makeImmutable((Instruction)obj);
        }

        protected volatile boolean isImmutable(Object obj)
        {
            return isImmutable((Instruction)obj);
        }

    }
;

}

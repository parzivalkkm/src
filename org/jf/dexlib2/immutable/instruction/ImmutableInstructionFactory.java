// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstructionFactory.java

package org.jf.dexlib2.immutable.instruction;

import java.util.List;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.reference.Reference;
import org.jf.dexlib2.writer.InstructionFactory;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction10t, ImmutableInstruction10x, ImmutableInstruction11n, ImmutableInstruction11x, 
//            ImmutableInstruction12x, ImmutableInstruction20bc, ImmutableInstruction20t, ImmutableInstruction21c, 
//            ImmutableInstruction21ih, ImmutableInstruction21lh, ImmutableInstruction21s, ImmutableInstruction21t, 
//            ImmutableInstruction22b, ImmutableInstruction22c, ImmutableInstruction22s, ImmutableInstruction22t, 
//            ImmutableInstruction22x, ImmutableInstruction23x, ImmutableInstruction30t, ImmutableInstruction31c, 
//            ImmutableInstruction31i, ImmutableInstruction31t, ImmutableInstruction32x, ImmutableInstruction35c, 
//            ImmutableInstruction3rc, ImmutableInstruction51l, ImmutableSparseSwitchPayload, ImmutablePackedSwitchPayload, 
//            ImmutableArrayPayload

public class ImmutableInstructionFactory
    implements InstructionFactory
{

    private ImmutableInstructionFactory()
    {
    }

    public ImmutableInstruction10t makeInstruction10t(Opcode opcode, int codeOffset)
    {
        return new ImmutableInstruction10t(opcode, codeOffset);
    }

    public ImmutableInstruction10x makeInstruction10x(Opcode opcode)
    {
        return new ImmutableInstruction10x(opcode);
    }

    public ImmutableInstruction11n makeInstruction11n(Opcode opcode, int registerA, int literal)
    {
        return new ImmutableInstruction11n(opcode, registerA, literal);
    }

    public ImmutableInstruction11x makeInstruction11x(Opcode opcode, int registerA)
    {
        return new ImmutableInstruction11x(opcode, registerA);
    }

    public ImmutableInstruction12x makeInstruction12x(Opcode opcode, int registerA, int registerB)
    {
        return new ImmutableInstruction12x(opcode, registerA, registerB);
    }

    public ImmutableInstruction20bc makeInstruction20bc(Opcode opcode, int verificationError, Reference reference)
    {
        return new ImmutableInstruction20bc(opcode, verificationError, reference);
    }

    public ImmutableInstruction20t makeInstruction20t(Opcode opcode, int codeOffset)
    {
        return new ImmutableInstruction20t(opcode, codeOffset);
    }

    public ImmutableInstruction21c makeInstruction21c(Opcode opcode, int registerA, Reference reference)
    {
        return new ImmutableInstruction21c(opcode, registerA, reference);
    }

    public ImmutableInstruction21ih makeInstruction21ih(Opcode opcode, int registerA, int literal)
    {
        return new ImmutableInstruction21ih(opcode, registerA, literal);
    }

    public ImmutableInstruction21lh makeInstruction21lh(Opcode opcode, int registerA, long literal)
    {
        return new ImmutableInstruction21lh(opcode, registerA, literal);
    }

    public ImmutableInstruction21s makeInstruction21s(Opcode opcode, int registerA, int literal)
    {
        return new ImmutableInstruction21s(opcode, registerA, literal);
    }

    public ImmutableInstruction21t makeInstruction21t(Opcode opcode, int registerA, int codeOffset)
    {
        return new ImmutableInstruction21t(opcode, registerA, codeOffset);
    }

    public ImmutableInstruction22b makeInstruction22b(Opcode opcode, int registerA, int registerB, int literal)
    {
        return new ImmutableInstruction22b(opcode, registerA, registerB, literal);
    }

    public ImmutableInstruction22c makeInstruction22c(Opcode opcode, int registerA, int registerB, Reference reference)
    {
        return new ImmutableInstruction22c(opcode, registerA, registerB, reference);
    }

    public ImmutableInstruction22s makeInstruction22s(Opcode opcode, int registerA, int registerB, int literal)
    {
        return new ImmutableInstruction22s(opcode, registerA, registerB, literal);
    }

    public ImmutableInstruction22t makeInstruction22t(Opcode opcode, int registerA, int registerB, int codeOffset)
    {
        return new ImmutableInstruction22t(opcode, registerA, registerB, codeOffset);
    }

    public ImmutableInstruction22x makeInstruction22x(Opcode opcode, int registerA, int registerB)
    {
        return new ImmutableInstruction22x(opcode, registerA, registerB);
    }

    public ImmutableInstruction23x makeInstruction23x(Opcode opcode, int registerA, int registerB, int registerC)
    {
        return new ImmutableInstruction23x(opcode, registerA, registerB, registerC);
    }

    public ImmutableInstruction30t makeInstruction30t(Opcode opcode, int codeOffset)
    {
        return new ImmutableInstruction30t(opcode, codeOffset);
    }

    public ImmutableInstruction31c makeInstruction31c(Opcode opcode, int registerA, Reference reference)
    {
        return new ImmutableInstruction31c(opcode, registerA, reference);
    }

    public ImmutableInstruction31i makeInstruction31i(Opcode opcode, int registerA, int literal)
    {
        return new ImmutableInstruction31i(opcode, registerA, literal);
    }

    public ImmutableInstruction31t makeInstruction31t(Opcode opcode, int registerA, int codeOffset)
    {
        return new ImmutableInstruction31t(opcode, registerA, codeOffset);
    }

    public ImmutableInstruction32x makeInstruction32x(Opcode opcode, int registerA, int registerB)
    {
        return new ImmutableInstruction32x(opcode, registerA, registerB);
    }

    public ImmutableInstruction35c makeInstruction35c(Opcode opcode, int registerCount, int registerC, int registerD, int registerE, int registerF, int registerG, 
            Reference reference)
    {
        return new ImmutableInstruction35c(opcode, registerCount, registerC, registerD, registerE, registerF, registerG, reference);
    }

    public ImmutableInstruction3rc makeInstruction3rc(Opcode opcode, int startRegister, int registerCount, Reference reference)
    {
        return new ImmutableInstruction3rc(opcode, startRegister, registerCount, reference);
    }

    public ImmutableInstruction51l makeInstruction51l(Opcode opcode, int registerA, long literal)
    {
        return new ImmutableInstruction51l(opcode, registerA, literal);
    }

    public ImmutableSparseSwitchPayload makeSparseSwitchPayload(List switchElements)
    {
        return new ImmutableSparseSwitchPayload(switchElements);
    }

    public ImmutablePackedSwitchPayload makePackedSwitchPayload(List switchElements)
    {
        return new ImmutablePackedSwitchPayload(switchElements);
    }

    public ImmutableArrayPayload makeArrayPayload(int elementWidth, List arrayElements)
    {
        return new ImmutableArrayPayload(elementWidth, arrayElements);
    }

    public volatile Instruction makeArrayPayload(int i, List list)
    {
        return makeArrayPayload(i, list);
    }

    public volatile Instruction makePackedSwitchPayload(List list)
    {
        return makePackedSwitchPayload(list);
    }

    public volatile Instruction makeSparseSwitchPayload(List list)
    {
        return makeSparseSwitchPayload(list);
    }

    public volatile Instruction makeInstruction51l(Opcode opcode, int i, long l)
    {
        return makeInstruction51l(opcode, i, l);
    }

    public volatile Instruction makeInstruction3rc(Opcode opcode, int i, int j, Reference reference)
    {
        return makeInstruction3rc(opcode, i, j, reference);
    }

    public volatile Instruction makeInstruction35c(Opcode opcode, int i, int j, int k, int l, int i1, int j1, 
            Reference reference)
    {
        return makeInstruction35c(opcode, i, j, k, l, i1, j1, reference);
    }

    public volatile Instruction makeInstruction32x(Opcode opcode, int i, int j)
    {
        return makeInstruction32x(opcode, i, j);
    }

    public volatile Instruction makeInstruction31t(Opcode opcode, int i, int j)
    {
        return makeInstruction31t(opcode, i, j);
    }

    public volatile Instruction makeInstruction31i(Opcode opcode, int i, int j)
    {
        return makeInstruction31i(opcode, i, j);
    }

    public volatile Instruction makeInstruction31c(Opcode opcode, int i, Reference reference)
    {
        return makeInstruction31c(opcode, i, reference);
    }

    public volatile Instruction makeInstruction30t(Opcode opcode, int i)
    {
        return makeInstruction30t(opcode, i);
    }

    public volatile Instruction makeInstruction23x(Opcode opcode, int i, int j, int k)
    {
        return makeInstruction23x(opcode, i, j, k);
    }

    public volatile Instruction makeInstruction22x(Opcode opcode, int i, int j)
    {
        return makeInstruction22x(opcode, i, j);
    }

    public volatile Instruction makeInstruction22t(Opcode opcode, int i, int j, int k)
    {
        return makeInstruction22t(opcode, i, j, k);
    }

    public volatile Instruction makeInstruction22s(Opcode opcode, int i, int j, int k)
    {
        return makeInstruction22s(opcode, i, j, k);
    }

    public volatile Instruction makeInstruction22c(Opcode opcode, int i, int j, Reference reference)
    {
        return makeInstruction22c(opcode, i, j, reference);
    }

    public volatile Instruction makeInstruction22b(Opcode opcode, int i, int j, int k)
    {
        return makeInstruction22b(opcode, i, j, k);
    }

    public volatile Instruction makeInstruction21t(Opcode opcode, int i, int j)
    {
        return makeInstruction21t(opcode, i, j);
    }

    public volatile Instruction makeInstruction21s(Opcode opcode, int i, int j)
    {
        return makeInstruction21s(opcode, i, j);
    }

    public volatile Instruction makeInstruction21lh(Opcode opcode, int i, long l)
    {
        return makeInstruction21lh(opcode, i, l);
    }

    public volatile Instruction makeInstruction21ih(Opcode opcode, int i, int j)
    {
        return makeInstruction21ih(opcode, i, j);
    }

    public volatile Instruction makeInstruction21c(Opcode opcode, int i, Reference reference)
    {
        return makeInstruction21c(opcode, i, reference);
    }

    public volatile Instruction makeInstruction20t(Opcode opcode, int i)
    {
        return makeInstruction20t(opcode, i);
    }

    public volatile Instruction makeInstruction20bc(Opcode opcode, int i, Reference reference)
    {
        return makeInstruction20bc(opcode, i, reference);
    }

    public volatile Instruction makeInstruction12x(Opcode opcode, int i, int j)
    {
        return makeInstruction12x(opcode, i, j);
    }

    public volatile Instruction makeInstruction11x(Opcode opcode, int i)
    {
        return makeInstruction11x(opcode, i);
    }

    public volatile Instruction makeInstruction11n(Opcode opcode, int i, int j)
    {
        return makeInstruction11n(opcode, i, j);
    }

    public volatile Instruction makeInstruction10x(Opcode opcode)
    {
        return makeInstruction10x(opcode);
    }

    public volatile Instruction makeInstruction10t(Opcode opcode, int i)
    {
        return makeInstruction10t(opcode, i);
    }

    public static final ImmutableInstructionFactory INSTANCE = new ImmutableInstructionFactory();

}

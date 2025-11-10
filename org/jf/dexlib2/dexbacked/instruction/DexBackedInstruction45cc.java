// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedInstruction45cc.java

package org.jf.dexlib2.dexbacked.instruction;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.reference.DexBackedReference;
import org.jf.dexlib2.iface.instruction.formats.Instruction45cc;
import org.jf.dexlib2.iface.reference.Reference;
import org.jf.util.NibbleUtils;

// Referenced classes of package org.jf.dexlib2.dexbacked.instruction:
//            DexBackedInstruction

public class DexBackedInstruction45cc extends DexBackedInstruction
    implements Instruction45cc
{

    public DexBackedInstruction45cc(DexBackedDexFile dexFile, Opcode opcode, int instructionStart)
    {
        super(dexFile, opcode, instructionStart);
    }

    public int getRegisterCount()
    {
        return NibbleUtils.extractHighUnsignedNibble(dexFile.getDataBuffer().readUbyte(instructionStart + 1));
    }

    public int getRegisterC()
    {
        return NibbleUtils.extractLowUnsignedNibble(dexFile.getDataBuffer().readUbyte(instructionStart + 4));
    }

    public int getRegisterD()
    {
        return NibbleUtils.extractHighUnsignedNibble(dexFile.getDataBuffer().readUbyte(instructionStart + 4));
    }

    public int getRegisterE()
    {
        return NibbleUtils.extractLowUnsignedNibble(dexFile.getDataBuffer().readUbyte(instructionStart + 5));
    }

    public int getRegisterF()
    {
        return NibbleUtils.extractHighUnsignedNibble(dexFile.getDataBuffer().readUbyte(instructionStart + 5));
    }

    public int getRegisterG()
    {
        return NibbleUtils.extractLowUnsignedNibble(dexFile.getDataBuffer().readUbyte(instructionStart + 1));
    }

    public Reference getReference()
    {
        return DexBackedReference.makeReference(dexFile, opcode.referenceType, dexFile.getDataBuffer().readUshort(instructionStart + 2));
    }

    public int getReferenceType()
    {
        return opcode.referenceType;
    }

    public Reference getReference2()
    {
        return DexBackedReference.makeReference(dexFile, opcode.referenceType2, dexFile.getDataBuffer().readUshort(instructionStart + 6));
    }

    public int getReferenceType2()
    {
        return opcode.referenceType2;
    }
}

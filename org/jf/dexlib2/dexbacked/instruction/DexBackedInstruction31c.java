// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedInstruction31c.java

package org.jf.dexlib2.dexbacked.instruction;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.reference.DexBackedReference;
import org.jf.dexlib2.iface.instruction.formats.Instruction31c;
import org.jf.dexlib2.iface.reference.Reference;

// Referenced classes of package org.jf.dexlib2.dexbacked.instruction:
//            DexBackedInstruction

public class DexBackedInstruction31c extends DexBackedInstruction
    implements Instruction31c
{

    public DexBackedInstruction31c(DexBackedDexFile dexFile, Opcode opcode, int instructionStart)
    {
        super(dexFile, opcode, instructionStart);
    }

    public int getRegisterA()
    {
        return dexFile.getDataBuffer().readUbyte(instructionStart + 1);
    }

    public Reference getReference()
    {
        return DexBackedReference.makeReference(dexFile, opcode.referenceType, dexFile.getDataBuffer().readSmallUint(instructionStart + 2));
    }

    public int getReferenceType()
    {
        return opcode.referenceType;
    }
}

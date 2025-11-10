// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedInstruction3rmi.java

package org.jf.dexlib2.dexbacked.instruction;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.iface.instruction.formats.Instruction3rmi;

// Referenced classes of package org.jf.dexlib2.dexbacked.instruction:
//            DexBackedInstruction

public class DexBackedInstruction3rmi extends DexBackedInstruction
    implements Instruction3rmi
{

    public DexBackedInstruction3rmi(DexBackedDexFile dexFile, Opcode opcode, int instructionStart)
    {
        super(dexFile, opcode, instructionStart);
    }

    public int getRegisterCount()
    {
        return dexFile.getDataBuffer().readUbyte(instructionStart + 1);
    }

    public int getStartRegister()
    {
        return dexFile.getDataBuffer().readUshort(instructionStart + 4);
    }

    public int getInlineIndex()
    {
        return dexFile.getDataBuffer().readUshort(instructionStart + 2);
    }
}

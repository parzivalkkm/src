// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedUnknownInstruction.java

package org.jf.dexlib2.dexbacked.instruction;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.iface.instruction.formats.UnknownInstruction;

// Referenced classes of package org.jf.dexlib2.dexbacked.instruction:
//            DexBackedInstruction

public class DexBackedUnknownInstruction extends DexBackedInstruction
    implements UnknownInstruction
{

    public DexBackedUnknownInstruction(DexBackedDexFile dexFile, int instructionStart)
    {
        super(dexFile, Opcode.NOP, instructionStart);
    }

    public int getOriginalOpcode()
    {
        int opcode = dexFile.getDataBuffer().readUbyte(instructionStart);
        if(opcode == 0)
            opcode = dexFile.getDataBuffer().readUshort(instructionStart);
        return opcode;
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedInstruction10t.java

package org.jf.dexlib2.dexbacked.instruction;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.iface.instruction.formats.Instruction10t;

// Referenced classes of package org.jf.dexlib2.dexbacked.instruction:
//            DexBackedInstruction

public class DexBackedInstruction10t extends DexBackedInstruction
    implements Instruction10t
{

    public DexBackedInstruction10t(DexBackedDexFile dexFile, Opcode opcode, int instructionStart)
    {
        super(dexFile, opcode, instructionStart);
    }

    public int getCodeOffset()
    {
        return dexFile.getDataBuffer().readByte(instructionStart + 1);
    }
}

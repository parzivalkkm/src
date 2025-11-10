// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedInstruction22t.java

package org.jf.dexlib2.dexbacked.instruction;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.iface.instruction.formats.Instruction22t;
import org.jf.util.NibbleUtils;

// Referenced classes of package org.jf.dexlib2.dexbacked.instruction:
//            DexBackedInstruction

public class DexBackedInstruction22t extends DexBackedInstruction
    implements Instruction22t
{

    public DexBackedInstruction22t(DexBackedDexFile dexFile, Opcode opcode, int instructionStart)
    {
        super(dexFile, opcode, instructionStart);
    }

    public int getRegisterA()
    {
        return NibbleUtils.extractLowUnsignedNibble(dexFile.getDataBuffer().readByte(instructionStart + 1));
    }

    public int getRegisterB()
    {
        return NibbleUtils.extractHighUnsignedNibble(dexFile.getDataBuffer().readByte(instructionStart + 1));
    }

    public int getCodeOffset()
    {
        return dexFile.getDataBuffer().readShort(instructionStart + 2);
    }
}

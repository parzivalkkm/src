// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedInstruction23x.java

package org.jf.dexlib2.dexbacked.instruction;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.iface.instruction.formats.Instruction23x;

// Referenced classes of package org.jf.dexlib2.dexbacked.instruction:
//            DexBackedInstruction

public class DexBackedInstruction23x extends DexBackedInstruction
    implements Instruction23x
{

    public DexBackedInstruction23x(DexBackedDexFile dexFile, Opcode opcode, int instructionStart)
    {
        super(dexFile, opcode, instructionStart);
    }

    public int getRegisterA()
    {
        return dexFile.getDataBuffer().readUbyte(instructionStart + 1);
    }

    public int getRegisterB()
    {
        return dexFile.getDataBuffer().readUbyte(instructionStart + 2);
    }

    public int getRegisterC()
    {
        return dexFile.getDataBuffer().readUbyte(instructionStart + 3);
    }
}

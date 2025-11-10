// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedInstruction21lh.java

package org.jf.dexlib2.dexbacked.instruction;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.iface.instruction.formats.Instruction21lh;

// Referenced classes of package org.jf.dexlib2.dexbacked.instruction:
//            DexBackedInstruction

public class DexBackedInstruction21lh extends DexBackedInstruction
    implements Instruction21lh
{

    public DexBackedInstruction21lh(DexBackedDexFile dexFile, Opcode opcode, int instructionStart)
    {
        super(dexFile, opcode, instructionStart);
    }

    public int getRegisterA()
    {
        return dexFile.getDataBuffer().readUbyte(instructionStart + 1);
    }

    public long getWideLiteral()
    {
        return (long)getHatLiteral() << 48;
    }

    public short getHatLiteral()
    {
        return (short)dexFile.getDataBuffer().readShort(instructionStart + 2);
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CDexBackedMethodImplementation.java

package org.jf.dexlib2.dexbacked;

import org.jf.dexlib2.dexbacked.raw.CodeItem;

// Referenced classes of package org.jf.dexlib2.dexbacked:
//            DexBackedMethodImplementation, CDexBackedDexFile, DexReader, DexBackedDexFile, 
//            DexBuffer, DexBackedMethod

public class CDexBackedMethodImplementation extends DexBackedMethodImplementation
{

    public CDexBackedMethodImplementation(DexBackedDexFile dexFile, DexBackedMethod method, int codeOffset)
    {
        super(dexFile, method, codeOffset);
    }

    public int getInsCount()
    {
        int insCount = dexFile.getDataBuffer().readUshort(codeOffset) >> CodeItem.CDEX_INS_COUNT_SHIFT & 0xf;
        if((getPreheaderFlags() & CodeItem.CDEX_PREHEADER_FLAG_INS_COUNT) != 0)
        {
            int preheaderCount = 1;
            if((getPreheaderFlags() & CodeItem.CDEX_PREHEADER_FLAG_INSTRUCTIONS_SIZE) != 0)
                preheaderCount += 2;
            if((getPreheaderFlags() & CodeItem.CDEX_PREHEADER_FLAG_REGISTER_COUNT) != 0)
                preheaderCount++;
            insCount += dexFile.getDataBuffer().readUshort(codeOffset - 2 * preheaderCount);
        }
        return insCount;
    }

    public int getRegisterCount()
    {
        int registerCount = dexFile.getDataBuffer().readUshort(codeOffset) >> CodeItem.CDEX_REGISTER_COUNT_SHIFT & 0xf;
        registerCount += getInsCount();
        if((getPreheaderFlags() & CodeItem.CDEX_PREHEADER_FLAG_REGISTER_COUNT) != 0)
        {
            int preheaderCount = 1;
            if((getPreheaderFlags() & CodeItem.CDEX_PREHEADER_FLAG_INSTRUCTIONS_SIZE) > 0)
                preheaderCount += 2;
            registerCount += dexFile.getDataBuffer().readUshort(codeOffset - 2 * preheaderCount);
        }
        return registerCount;
    }

    protected int getInstructionsSize()
    {
        int instructionsSize = dexFile.getDataBuffer().readUshort(codeOffset + CodeItem.CDEX_INSTRUCTIONS_SIZE_AND_PREHEADER_FLAGS_OFFSET) >> CodeItem.CDEX_INSTRUCTIONS_SIZE_SHIFT;
        if((getPreheaderFlags() & CodeItem.CDEX_PREHEADER_FLAG_INSTRUCTIONS_SIZE) != 0)
        {
            instructionsSize += dexFile.getDataBuffer().readUshort(codeOffset - 2);
            instructionsSize += dexFile.getDataBuffer().readUshort(codeOffset - 4) << 16;
        }
        return instructionsSize;
    }

    protected int getInstructionsStartOffset()
    {
        return codeOffset + 4;
    }

    private int getPreheaderFlags()
    {
        return dexFile.getDataBuffer().readUshort(codeOffset + CodeItem.CDEX_INSTRUCTIONS_SIZE_AND_PREHEADER_FLAGS_OFFSET) & CodeItem.CDEX_PREHEADER_FLAGS_MASK;
    }

    protected int getTriesSize()
    {
        int triesCount = dexFile.getDataBuffer().readUshort(codeOffset) >> CodeItem.CDEX_TRIES_SIZE_SHIFT & 0xf;
        if((getPreheaderFlags() & CodeItem.CDEX_PREHEADER_FLAG_TRIES_COUNT) != 0)
        {
            int preheaderCount = Integer.bitCount(getPreheaderFlags());
            if((getPreheaderFlags() & CodeItem.CDEX_PREHEADER_FLAG_INSTRUCTIONS_SIZE) != 0)
                preheaderCount++;
            triesCount += dexFile.getDataBuffer().readUshort(codeOffset - 2 * preheaderCount);
        }
        return triesCount;
    }

    protected int getDebugOffset()
    {
        CDexBackedDexFile cdexFile = (CDexBackedDexFile)dexFile;
        int debugTableItemOffset = (method.methodIndex / 16) * 4;
        int bitIndex = method.methodIndex % 16;
        int debugInfoOffsetsPos = cdexFile.getDebugInfoOffsetsPos();
        int debugTableOffset = debugInfoOffsetsPos + cdexFile.getDebugInfoOffsetsTableOffset();
        int debugOffsetsOffset = cdexFile.getDataBuffer().readSmallUint(debugTableOffset + debugTableItemOffset);
        DexReader reader = cdexFile.getDataBuffer().readerAt(debugInfoOffsetsPos + debugOffsetsOffset);
        int bitMask = reader.readUbyte() << 8;
        bitMask += reader.readUbyte();
        if((bitMask & 1 << bitIndex) == 0)
            return 0;
        int offsetCount = Integer.bitCount(bitMask & 65535 >> 16 - bitIndex);
        int baseDebugOffset = cdexFile.getDebugInfoBase();
        for(int i = 0; i < offsetCount; i++)
            baseDebugOffset += reader.readBigUleb128();

        baseDebugOffset += reader.readBigUleb128();
        return baseDebugOffset;
    }
}

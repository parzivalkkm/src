// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CDexBackedDexFile.java

package org.jf.dexlib2.dexbacked;

import java.io.UnsupportedEncodingException;
import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.dexbacked.raw.CdexHeaderItem;
import org.jf.dexlib2.dexbacked.raw.HeaderItem;
import org.jf.dexlib2.util.DexUtil;

// Referenced classes of package org.jf.dexlib2.dexbacked:
//            DexBackedDexFile, CDexBackedMethodImplementation, DexBuffer, DexBackedMethod, 
//            DexBackedMethodImplementation

public class CDexBackedDexFile extends DexBackedDexFile
{

    public CDexBackedDexFile(Opcodes opcodes, byte buf[], int offset, boolean verifyMagic)
    {
        super(opcodes, buf, offset, verifyMagic);
    }

    public CDexBackedDexFile(Opcodes opcodes, DexBuffer buf)
    {
        super(opcodes, buf);
    }

    public CDexBackedDexFile(Opcodes opcodes, byte buf[], int offset)
    {
        super(opcodes, buf, offset);
    }

    public CDexBackedDexFile(Opcodes opcodes, byte buf[])
    {
        super(opcodes, buf);
    }

    public static boolean isCdex(byte buf[], int offset)
    {
        if(offset + 4 > buf.length)
            return false;
        byte cdexMagic[];
        try
        {
            cdexMagic = "cdex".getBytes("US-ASCII");
        }
        catch(UnsupportedEncodingException ex)
        {
            throw new RuntimeException(ex);
        }
        return buf[offset] == cdexMagic[0] && buf[offset + 1] == cdexMagic[1] && buf[offset + 2] == cdexMagic[2] && buf[offset + 3] == cdexMagic[3];
    }

    protected int getVersion(byte buf[], int offset, boolean verifyMagic)
    {
        if(verifyMagic)
            return DexUtil.verifyCdexHeader(buf, offset);
        else
            return CdexHeaderItem.getVersion(buf, offset);
    }

    protected Opcodes getDefaultOpcodes(int version)
    {
        return Opcodes.forApi(28);
    }

    public int getBaseDataOffset()
    {
        return getBuffer().readSmallUint(108);
    }

    public int getDebugInfoOffsetsPos()
    {
        return getBuffer().readSmallUint(116);
    }

    public int getDebugInfoOffsetsTableOffset()
    {
        return getBuffer().readSmallUint(120);
    }

    public int getDebugInfoBase()
    {
        return getBuffer().readSmallUint(124);
    }

    protected DexBackedMethodImplementation createMethodImplementation(DexBackedDexFile dexFile, DexBackedMethod method, int codeOffset)
    {
        return new CDexBackedMethodImplementation(dexFile, method, codeOffset);
    }
}

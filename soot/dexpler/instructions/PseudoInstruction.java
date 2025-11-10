// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PseudoInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.iface.instruction.Instruction;
import soot.dexpler.DexBody;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction

public abstract class PseudoInstruction extends DexlibAbstractInstruction
{

    public PseudoInstruction(Instruction instruction, int codeAddress)
    {
        super(instruction, codeAddress);
        dataFirstByte = -1;
        dataLastByte = -1;
        dataSize = -1;
        data = null;
        loaded = false;
    }

    public boolean isLoaded()
    {
        return loaded;
    }

    public void setLoaded(boolean loaded)
    {
        this.loaded = loaded;
    }

    public byte[] getData()
    {
        return data;
    }

    protected void setData(byte data[])
    {
        this.data = data;
    }

    public int getDataFirstByte()
    {
        if(dataFirstByte == -1)
            throw new RuntimeException("Error: dataFirstByte was not set!");
        else
            return dataFirstByte;
    }

    protected void setDataFirstByte(int dataFirstByte)
    {
        this.dataFirstByte = dataFirstByte;
    }

    public int getDataLastByte()
    {
        if(dataLastByte == -1)
            throw new RuntimeException("Error: dataLastByte was not set!");
        else
            return dataLastByte;
    }

    protected void setDataLastByte(int dataLastByte)
    {
        this.dataLastByte = dataLastByte;
    }

    public int getDataSize()
    {
        if(dataSize == -1)
            throw new RuntimeException("Error: dataFirstByte was not set!");
        else
            return dataSize;
    }

    protected void setDataSize(int dataSize)
    {
        this.dataSize = dataSize;
    }

    public abstract void computeDataOffsets(DexBody dexbody);

    protected int dataFirstByte;
    protected int dataLastByte;
    protected int dataSize;
    protected byte data[];
    protected boolean loaded;
}

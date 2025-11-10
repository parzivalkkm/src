// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_byteindex.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction, cp_info

class Instruction_byteindex extends Instruction
{

    public Instruction_byteindex(byte c)
    {
        super(c);
    }

    public String toString(cp_info constant_pool[])
    {
        int i = arg_b & 0xff;
        return (new StringBuilder()).append(super.toString(constant_pool)).append(" ").append("[").append(constant_pool[i].toString(constant_pool)).append("]").toString();
    }

    public int nextOffset(int curr)
    {
        return curr + 2;
    }

    public void markCPRefs(boolean refs[])
    {
        refs[arg_b & 0xff] = true;
    }

    public void redirectCPRefs(short redirect[])
    {
        arg_b = (byte)redirect[arg_b & 0xff];
    }

    public int parse(byte bc[], int index)
    {
        arg_b = bc[index];
        arg_b = arg_b < 0 ? (short)(256 + arg_b) : arg_b;
        return index + 1;
    }

    public int compile(byte bc[], int index)
    {
        bc[index++] = code;
        bc[index++] = (byte)arg_b;
        return index;
    }

    public short arg_b;
}

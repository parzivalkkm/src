// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_intindex.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction, cp_info

class Instruction_intindex extends Instruction
{

    public Instruction_intindex(byte c)
    {
        super(c);
    }

    public String toString(cp_info constant_pool[])
    {
        return (new StringBuilder()).append(super.toString(constant_pool)).append(" ").append("[").append(constant_pool[arg_i].toString(constant_pool)).append("]").toString();
    }

    public int nextOffset(int curr)
    {
        return curr + 3;
    }

    public void markCPRefs(boolean refs[])
    {
        refs[arg_i] = true;
    }

    public void redirectCPRefs(short redirect[])
    {
        arg_i = redirect[arg_i];
    }

    public int parse(byte bc[], int index)
    {
        arg_i = getShort(bc, index);
        return index + 2;
    }

    public int compile(byte bc[], int index)
    {
        bc[index++] = code;
        shortToBytes((short)arg_i, bc, index);
        return index + 2;
    }

    public int arg_i;
}

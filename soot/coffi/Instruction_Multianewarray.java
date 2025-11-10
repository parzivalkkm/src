// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Multianewarray.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_intindex, ByteCode, Instruction, cp_info

class Instruction_Multianewarray extends Instruction_intindex
{

    public Instruction_Multianewarray()
    {
        super((byte)-59);
        name = "multianewarray";
    }

    public String toString(cp_info constant_pool[])
    {
        return (new StringBuilder()).append(super.toString(constant_pool)).append(" ").append(dims).toString();
    }

    public int nextOffset(int curr)
    {
        return super.nextOffset(curr) + 1;
    }

    public int parse(byte bc[], int index)
    {
        index = super.parse(bc, index);
        dims = bc[index];
        return index + 1;
    }

    public int compile(byte bc[], int index)
    {
        index = super.compile(bc, index);
        bc[index] = dims;
        return index + 1;
    }

    public byte dims;
}

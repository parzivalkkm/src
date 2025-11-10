// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_byte.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction, cp_info

class Instruction_byte extends Instruction
{

    public Instruction_byte(byte c)
    {
        super(c);
    }

    public String toString(cp_info constant_pool[])
    {
        return (new StringBuilder()).append(super.toString(constant_pool)).append(" ").append(arg_b).toString();
    }

    public int nextOffset(int curr)
    {
        return curr + 2;
    }

    public int parse(byte bc[], int index)
    {
        arg_b = bc[index];
        return index + 1;
    }

    public int compile(byte bc[], int index)
    {
        bc[index++] = code;
        bc[index++] = arg_b;
        return index;
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append("    ").append(arg_b).toString();
    }

    public byte arg_b;
}

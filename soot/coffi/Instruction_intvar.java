// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_intvar.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction, Interface_OneIntArg, cp_info

class Instruction_intvar extends Instruction
    implements Interface_OneIntArg
{

    public Instruction_intvar(byte c)
    {
        super(c);
    }

    public String toString(cp_info constant_pool[])
    {
        return (new StringBuilder()).append(super.toString(constant_pool)).append(" ").append("local_").append(arg_i).toString();
    }

    public int nextOffset(int curr)
    {
        return curr + 3;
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

    public int getIntArg()
    {
        return arg_i;
    }

    public int arg_i;
}

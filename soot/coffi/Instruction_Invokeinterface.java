// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Invokeinterface.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_intindex, ByteCode, Instruction, cp_info

class Instruction_Invokeinterface extends Instruction_intindex
{

    public Instruction_Invokeinterface()
    {
        super((byte)-71);
        name = "invokeinterface";
        calls = true;
    }

    public String toString(cp_info constant_pool[])
    {
        return (new StringBuilder()).append(super.toString(constant_pool)).append(" ").append(nargs).append(" ").append("(reserved ").append(reserved).append(")").toString();
    }

    public int nextOffset(int curr)
    {
        return super.nextOffset(curr) + 2;
    }

    public int parse(byte bc[], int index)
    {
        index = super.parse(bc, index);
        nargs = bc[index];
        index++;
        reserved = bc[index];
        return index + 1;
    }

    public int compile(byte bc[], int index)
    {
        index = super.compile(bc, index);
        bc[index++] = nargs;
        bc[index++] = reserved;
        return index;
    }

    public byte nargs;
    public byte reserved;
}

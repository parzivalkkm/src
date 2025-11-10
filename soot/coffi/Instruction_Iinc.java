// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Iinc.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_bytevar, ByteCode, Instruction, cp_info

class Instruction_Iinc extends Instruction_bytevar
{

    public Instruction_Iinc()
    {
        super((byte)-124);
        name = "iinc";
    }

    public String toString(cp_info constant_pool[])
    {
        return (new StringBuilder()).append(super.toString(constant_pool)).append(" ").append(arg_c).toString();
    }

    public int nextOffset(int curr)
    {
        return super.nextOffset(curr) + (isWide ? 2 : 1);
    }

    public int parse(byte bc[], int index)
    {
        index = super.parse(bc, index);
        if(!isWide)
        {
            arg_c = bc[index];
            return index + 1;
        } else
        {
            int constbyte1 = bc[index] & 0xff;
            int constbyte2 = bc[index + 1] & 0xff;
            arg_c = (short)(constbyte1 << 8 | constbyte2);
            return index + 2;
        }
    }

    public int compile(byte bc[], int index)
    {
        index = super.compile(bc, index);
        bc[index] = (byte)(arg_c & 0xff);
        return index + 1;
    }

    public int arg_c;
}

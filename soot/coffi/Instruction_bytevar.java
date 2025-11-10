// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_bytevar.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction, Interface_OneIntArg, cp_info

class Instruction_bytevar extends Instruction
    implements Interface_OneIntArg
{

    public Instruction_bytevar(byte c)
    {
        super(c);
    }

    public String toString(cp_info constant_pool[])
    {
        return (new StringBuilder()).append(super.toString(constant_pool)).append(" ").append("local_").append(arg_b).toString();
    }

    public int nextOffset(int curr)
    {
        return curr + 1 + (isWide ? 3 : 1);
    }

    public int parse(byte bc[], int index)
    {
        int indexbyte1 = bc[index] & 0xff;
        if(isWide)
        {
            int indexbyte2 = bc[index + 1] & 0xff;
            arg_b = indexbyte1 << 8 | indexbyte2;
            return index + 2;
        } else
        {
            arg_b = indexbyte1;
            return index + 1;
        }
    }

    public int compile(byte bc[], int index)
    {
        bc[index++] = code;
        bc[index++] = (byte)arg_b;
        return index;
    }

    public int getIntArg()
    {
        return arg_b;
    }

    public int arg_b;
    public boolean isWide;
}

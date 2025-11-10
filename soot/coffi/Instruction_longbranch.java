// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_longbranch.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_branch, Instruction

class Instruction_longbranch extends Instruction_branch
{

    public Instruction_longbranch(byte c)
    {
        super(c);
    }

    public int nextOffset(int curr)
    {
        return curr + 5;
    }

    public int parse(byte bc[], int index)
    {
        arg_i = getInt(bc, index);
        return index + 4;
    }

    public int compile(byte bc[], int index)
    {
        bc[index++] = code;
        if(target != null)
            shortToBytes((short)(target.label - label), bc, index);
        else
            shortToBytes((short)arg_i, bc, index);
        return index + 4;
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_noargs.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction

class Instruction_noargs extends Instruction
{

    public Instruction_noargs(byte c)
    {
        super(c);
    }

    public int parse(byte bc[], int index)
    {
        return index;
    }

    public int compile(byte bc[], int index)
    {
        bc[index++] = code;
        return index;
    }
}

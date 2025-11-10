// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Sipush.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_int, ByteCode

class Instruction_Sipush extends Instruction_int
{

    public Instruction_Sipush()
    {
        super((byte)17);
        name = "sipush";
    }

    public Instruction_Sipush(int i)
    {
        this();
        arg_i = i;
    }
}

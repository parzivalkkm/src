// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Bipush.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_byte, ByteCode

class Instruction_Bipush extends Instruction_byte
{

    public Instruction_Bipush()
    {
        super((byte)16);
        name = "bipush";
    }

    public Instruction_Bipush(byte b)
    {
        this();
        arg_b = b;
    }
}

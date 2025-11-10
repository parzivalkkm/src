// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Invokestatic.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_intindex, ByteCode

class Instruction_Invokestatic extends Instruction_intindex
{

    public Instruction_Invokestatic()
    {
        super((byte)-72);
        name = "invokestatic";
        calls = true;
    }
}

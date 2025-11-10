// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Invokevirtual.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_intindex, ByteCode

class Instruction_Invokevirtual extends Instruction_intindex
{

    public Instruction_Invokevirtual()
    {
        super((byte)-74);
        name = "invokevirtual";
        calls = true;
    }
}

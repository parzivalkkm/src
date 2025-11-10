// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Ret_w.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_intvar, ByteCode

class Instruction_Ret_w extends Instruction_intvar
{

    public Instruction_Ret_w()
    {
        super((byte)-47);
        name = "ret_w";
        branches = true;
    }
}

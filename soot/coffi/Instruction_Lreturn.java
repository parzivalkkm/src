// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Lreturn.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_noargs, ByteCode

class Instruction_Lreturn extends Instruction_noargs
{

    public Instruction_Lreturn()
    {
        super((byte)-83);
        name = "lreturn";
        branches = true;
        returns = true;
    }
}

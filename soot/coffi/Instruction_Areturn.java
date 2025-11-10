// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Areturn.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_noargs, ByteCode

class Instruction_Areturn extends Instruction_noargs
{

    public Instruction_Areturn()
    {
        super((byte)-80);
        name = "areturn";
        branches = true;
        returns = true;
    }
}

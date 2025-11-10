// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Freturn.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_noargs, ByteCode

class Instruction_Freturn extends Instruction_noargs
{

    public Instruction_Freturn()
    {
        super((byte)-82);
        name = "freturn";
        branches = true;
        returns = true;
    }
}

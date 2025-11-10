// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Ret.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_bytevar, ByteCode

class Instruction_Ret extends Instruction_bytevar
{

    public Instruction_Ret()
    {
        super((byte)-87);
        name = "ret";
        branches = true;
    }
}

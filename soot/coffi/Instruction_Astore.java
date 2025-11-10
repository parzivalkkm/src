// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Astore.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_bytevar, ByteCode, Interface_Astore

class Instruction_Astore extends Instruction_bytevar
    implements Interface_Astore
{

    public Instruction_Astore()
    {
        super((byte)58);
        name = "astore";
    }

    public int getLocalNumber()
    {
        return arg_b;
    }
}

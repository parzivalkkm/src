// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Astore_1.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_noargs, ByteCode, Interface_Astore

class Instruction_Astore_1 extends Instruction_noargs
    implements Interface_Astore
{

    public Instruction_Astore_1()
    {
        super((byte)76);
        name = "astore_1";
    }

    public int getLocalNumber()
    {
        return 1;
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Astore_2.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_noargs, ByteCode, Interface_Astore

class Instruction_Astore_2 extends Instruction_noargs
    implements Interface_Astore
{

    public Instruction_Astore_2()
    {
        super((byte)77);
        name = "astore_2";
    }

    public int getLocalNumber()
    {
        return 2;
    }
}

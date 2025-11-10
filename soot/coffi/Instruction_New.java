// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_New.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_intindex, ByteCode, Instruction

class Instruction_New extends Instruction_intindex
{

    public Instruction_New()
    {
        super((byte)-69);
        name = "new";
        calls = true;
    }

    public Instruction[] branchpoints(Instruction next)
    {
        Instruction i[] = new Instruction[1];
        i[0] = null;
        return i;
    }
}

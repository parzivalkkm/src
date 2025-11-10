// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Goto_w.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_longbranch, ByteCode, Instruction

class Instruction_Goto_w extends Instruction_longbranch
{

    public Instruction_Goto_w()
    {
        super((byte)-56);
        name = "goto_w";
    }

    public Instruction[] branchpoints(Instruction next)
    {
        Instruction i[] = new Instruction[1];
        i[0] = target;
        return i;
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Athrow.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_noargs, ByteCode, Instruction

class Instruction_Athrow extends Instruction_noargs
{

    public Instruction_Athrow()
    {
        super((byte)-65);
        name = "athrow";
        branches = true;
    }

    public Instruction[] branchpoints(Instruction next)
    {
        Instruction i[] = new Instruction[1];
        i[0] = null;
        return i;
    }
}

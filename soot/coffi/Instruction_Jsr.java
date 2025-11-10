// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Jsr.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_intbranch, ByteCode, Instruction

class Instruction_Jsr extends Instruction_intbranch
{

    public Instruction_Jsr()
    {
        super((byte)-88);
        name = "jsr";
    }

    public Instruction[] branchpoints(Instruction next)
    {
        Instruction i[] = new Instruction[1];
        i[0] = target;
        return i;
    }
}

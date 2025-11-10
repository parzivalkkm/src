// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   exception_table_entry.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction, BasicBlock

class exception_table_entry
{

    exception_table_entry()
    {
    }

    public int start_pc;
    public int end_pc;
    public int handler_pc;
    public int catch_type;
    public Instruction start_inst;
    public Instruction end_inst;
    public Instruction handler_inst;
    public BasicBlock b;
}

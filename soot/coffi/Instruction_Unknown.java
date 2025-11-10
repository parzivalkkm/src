// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Unknown.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction_noargs

class Instruction_Unknown extends Instruction_noargs
{

    public Instruction_Unknown(byte c)
    {
        super(c);
        name = (new StringBuilder()).append("unknown instruction (").append(c & 0xff).append(")").toString();
    }
}

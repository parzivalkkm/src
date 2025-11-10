// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LookupswitchInsn.java

package jas;


// Referenced classes of package jas:
//            Insn, RuntimeConstants, LookupswitchOperand, Label

public class LookupswitchInsn extends Insn
    implements RuntimeConstants
{

    public LookupswitchInsn(Label def, int match[], Label target[])
    {
        opc = 171;
        operand = new LookupswitchOperand(this, def, match, target);
    }
}

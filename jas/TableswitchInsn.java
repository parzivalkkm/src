// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TableswitchInsn.java

package jas;


// Referenced classes of package jas:
//            Insn, RuntimeConstants, TableswitchOperand, Label

public class TableswitchInsn extends Insn
    implements RuntimeConstants
{

    public TableswitchInsn(int min, int max, Label def, Label j[])
    {
        opc = 170;
        operand = new TableswitchOperand(this, min, max, def, j);
    }
}

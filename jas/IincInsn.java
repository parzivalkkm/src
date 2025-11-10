// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IincInsn.java

package jas;


// Referenced classes of package jas:
//            Insn, RuntimeConstants, IincOperand

public class IincInsn extends Insn
    implements RuntimeConstants
{

    public IincInsn(int vindex, int increment)
    {
        opc = 132;
        operand = new IincOperand(vindex, increment);
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvokedynamicInsn.java

package jas;


// Referenced classes of package jas:
//            Insn, RuntimeConstants, InvokeinterfaceOperand, CP

public class InvokedynamicInsn extends Insn
    implements RuntimeConstants
{

    public InvokedynamicInsn(CP cpe, int nargs)
    {
        opc = 185;
        operand = new InvokeinterfaceOperand(cpe, nargs);
    }
}

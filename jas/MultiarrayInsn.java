// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiarrayInsn.java

package jas;


// Referenced classes of package jas:
//            Insn, RuntimeConstants, MultiarrayOperand, CP

public class MultiarrayInsn extends Insn
    implements RuntimeConstants
{

    public MultiarrayInsn(CP cpe, int sz)
    {
        opc = 197;
        operand = new MultiarrayOperand(cpe, sz);
    }
}

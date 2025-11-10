// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OneRegInsn.java

package soot.toDex.instructions;

import soot.toDex.Register;

// Referenced classes of package soot.toDex.instructions:
//            Insn

public interface OneRegInsn
    extends Insn
{

    public abstract Register getRegA();

    public static final int REG_A_IDX = 0;
}

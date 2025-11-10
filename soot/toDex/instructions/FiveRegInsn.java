// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FiveRegInsn.java

package soot.toDex.instructions;

import soot.toDex.Register;

// Referenced classes of package soot.toDex.instructions:
//            Insn

public interface FiveRegInsn
    extends Insn
{

    public abstract Register getRegD();

    public abstract Register getRegE();

    public abstract Register getRegF();

    public abstract Register getRegG();

    public abstract Register getRegA();

    public static final int REG_D_IDX = 0;
    public static final int REG_E_IDX = 1;
    public static final int REG_F_IDX = 2;
    public static final int REG_G_IDX = 3;
    public static final int REG_A_IDX = 4;
}

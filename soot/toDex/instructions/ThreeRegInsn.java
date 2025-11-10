// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThreeRegInsn.java

package soot.toDex.instructions;

import soot.toDex.Register;

// Referenced classes of package soot.toDex.instructions:
//            TwoRegInsn

public interface ThreeRegInsn
    extends TwoRegInsn
{

    public abstract Register getRegC();

    public static final int REG_C_IDX = 2;
}

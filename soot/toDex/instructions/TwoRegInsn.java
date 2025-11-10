// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TwoRegInsn.java

package soot.toDex.instructions;

import soot.toDex.Register;

// Referenced classes of package soot.toDex.instructions:
//            OneRegInsn

public interface TwoRegInsn
    extends OneRegInsn
{

    public abstract Register getRegB();

    public static final int REG_B_IDX = 1;
}

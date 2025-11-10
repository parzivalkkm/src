// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Dup2_x2Inst.java

package soot.baf;

import soot.Type;

// Referenced classes of package soot.baf:
//            DupInst

public interface Dup2_x2Inst
    extends DupInst
{

    public abstract Type getOp1Type();

    public abstract Type getOp2Type();

    public abstract Type getUnder1Type();

    public abstract Type getUnder2Type();
}

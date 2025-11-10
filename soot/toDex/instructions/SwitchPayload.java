// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SwitchPayload.java

package soot.toDex.instructions;

import java.util.List;

// Referenced classes of package soot.toDex.instructions:
//            AbstractPayload, Insn31t

public abstract class SwitchPayload extends AbstractPayload
{

    public SwitchPayload(List targets)
    {
        this.targets = targets;
    }

    public void setSwitchInsn(Insn31t switchInsn)
    {
        this.switchInsn = switchInsn;
    }

    public int getMaxJumpOffset()
    {
        return 32767;
    }

    protected Insn31t switchInsn;
    protected List targets;
}

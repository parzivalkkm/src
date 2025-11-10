// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsnWithOffset.java

package soot.toDex.instructions;

import org.jf.dexlib2.Opcode;
import soot.jimple.Stmt;

// Referenced classes of package soot.toDex.instructions:
//            AbstractInsn

public abstract class InsnWithOffset extends AbstractInsn
{

    public InsnWithOffset(Opcode opc)
    {
        super(opc);
    }

    public void setTarget(Stmt target)
    {
        if(target == null)
        {
            throw new RuntimeException("Cannot jump to a NULL target");
        } else
        {
            this.target = target;
            return;
        }
    }

    public Stmt getTarget()
    {
        return target;
    }

    public abstract int getMaxJumpOffset();

    protected Stmt target;
}

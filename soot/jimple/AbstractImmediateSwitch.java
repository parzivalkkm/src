// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractImmediateSwitch.java

package soot.jimple;

import soot.Local;

// Referenced classes of package soot.jimple:
//            AbstractConstantSwitch, ImmediateSwitch

public abstract class AbstractImmediateSwitch extends AbstractConstantSwitch
    implements ImmediateSwitch
{

    public AbstractImmediateSwitch()
    {
    }

    public void caseLocal(Local v)
    {
        defaultCase(v);
    }
}

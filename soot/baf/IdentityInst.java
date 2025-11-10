// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IdentityInst.java

package soot.baf;

import soot.IdentityUnit;
import soot.Value;

// Referenced classes of package soot.baf:
//            Inst

public interface IdentityInst
    extends Inst, IdentityUnit
{

    public abstract void setLeftOp(Value value);

    public abstract void setRightOp(Value value);
}

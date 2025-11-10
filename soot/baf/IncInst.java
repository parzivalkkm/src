// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IncInst.java

package soot.baf;

import soot.Local;
import soot.jimple.Constant;

// Referenced classes of package soot.baf:
//            Inst

public interface IncInst
    extends Inst
{

    public abstract Constant getConstant();

    public abstract void setConstant(Constant constant);

    public abstract void setLocal(Local local);

    public abstract Local getLocal();
}

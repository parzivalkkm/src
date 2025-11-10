// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StoreInst.java

package soot.baf;

import soot.Local;
import soot.Type;

// Referenced classes of package soot.baf:
//            Inst

public interface StoreInst
    extends Inst
{

    public abstract Type getOpType();

    public abstract void setOpType(Type type);

    public abstract Local getLocal();

    public abstract void setLocal(Local local);
}

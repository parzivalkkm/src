// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstanceCastInst.java

package soot.baf;

import soot.Type;

// Referenced classes of package soot.baf:
//            Inst

public interface InstanceCastInst
    extends Inst
{

    public abstract Type getCastType();

    public abstract void setCastType(Type type);
}

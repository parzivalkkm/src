// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrimitiveCastInst.java

package soot.baf;

import soot.Type;

// Referenced classes of package soot.baf:
//            Inst

public interface PrimitiveCastInst
    extends Inst
{

    public abstract Type getFromType();

    public abstract void setFromType(Type type);

    public abstract Type getToType();

    public abstract void setToType(Type type);
}

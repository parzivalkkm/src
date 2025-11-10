// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstanceOfInst.java

package soot.baf;

import soot.Type;

// Referenced classes of package soot.baf:
//            Inst

public interface InstanceOfInst
    extends Inst
{

    public abstract Type getCheckType();

    public abstract void setCheckType(Type type);
}

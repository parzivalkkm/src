// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewInst.java

package soot.baf;

import soot.RefType;

// Referenced classes of package soot.baf:
//            Inst

public interface NewInst
    extends Inst
{

    public abstract RefType getBaseType();

    public abstract void setBaseType(RefType reftype);
}

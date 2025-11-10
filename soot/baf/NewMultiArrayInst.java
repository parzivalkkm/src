// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewMultiArrayInst.java

package soot.baf;

import soot.ArrayType;

// Referenced classes of package soot.baf:
//            Inst

public interface NewMultiArrayInst
    extends Inst
{

    public abstract ArrayType getBaseType();

    public abstract void setBaseType(ArrayType arraytype);

    public abstract int getDimensionCount();

    public abstract void setDimensionCount(int i);
}

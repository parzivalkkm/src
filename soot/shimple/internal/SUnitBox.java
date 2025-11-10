// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SUnitBox.java

package soot.shimple.internal;

import soot.UnitBox;

public interface SUnitBox
    extends UnitBox
{

    public abstract boolean isUnitChanged();

    public abstract void setUnitChanged(boolean flag);
}

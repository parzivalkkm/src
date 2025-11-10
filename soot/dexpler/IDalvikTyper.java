// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IDalvikTyper.java

package soot.dexpler;

import soot.*;

public interface IDalvikTyper
{

    public abstract void setType(ValueBox valuebox, Type type, boolean flag);

    public abstract void addConstraint(ValueBox valuebox, ValueBox valuebox1);

    public abstract void assignType(Body body);

    public static final boolean ENABLE_DVKTYPER = false;
    public static final boolean DEBUG = false;
}

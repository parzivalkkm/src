// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DvkTyperBase.java

package soot.dexpler;

import soot.Type;
import soot.ValueBox;

public abstract class DvkTyperBase
{

    public DvkTyperBase()
    {
    }

    public abstract void setType(ValueBox valuebox, Type type);

    public abstract void setObjectType(ValueBox valuebox);

    public abstract void setConstraint(ValueBox valuebox, ValueBox valuebox1);

    abstract void assignType();

    public static DvkTyperBase getDvkTyper()
    {
        return null;
    }

    public static boolean ENABLE_DVKTYPER = false;

}

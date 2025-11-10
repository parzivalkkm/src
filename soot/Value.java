// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Value.java

package soot;

import java.io.Serializable;
import java.util.List;
import soot.util.Switchable;

// Referenced classes of package soot:
//            EquivTo, Type, UnitPrinter

public interface Value
    extends Switchable, EquivTo, Serializable
{

    public abstract List getUseBoxes();

    public abstract Type getType();

    public abstract Object clone();

    public abstract void toString(UnitPrinter unitprinter);
}

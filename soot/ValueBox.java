// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValueBox.java

package soot;

import java.io.Serializable;
import soot.tagkit.Host;

// Referenced classes of package soot:
//            Value, UnitPrinter

public interface ValueBox
    extends Host, Serializable
{

    public abstract void setValue(Value value);

    public abstract Value getValue();

    public abstract boolean canContainValue(Value value);

    public abstract void toString(UnitPrinter unitprinter);
}

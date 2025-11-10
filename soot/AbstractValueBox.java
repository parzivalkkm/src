// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractValueBox.java

package soot;

import soot.tagkit.AbstractHost;

// Referenced classes of package soot:
//            ValueBox, UnitPrinter, Value

public abstract class AbstractValueBox extends AbstractHost
    implements ValueBox
{

    public AbstractValueBox()
    {
    }

    public void setValue(Value value)
    {
        if(value == null)
            throw new IllegalArgumentException("value may not be null");
        if(canContainValue(value))
            this.value = value;
        else
            throw new RuntimeException((new StringBuilder()).append("Box ").append(this).append(" cannot contain value: ").append(value).append("(").append(value.getClass()).append(")").toString());
    }

    public Value getValue()
    {
        return value;
    }

    public void toString(UnitPrinter up)
    {
        up.startValueBox(this);
        value.toString(up);
        up.endValueBox(this);
    }

    public String toString()
    {
        return (new StringBuilder()).append(getClass().getSimpleName()).append("(").append(value).append(")").toString();
    }

    protected Value value;
}

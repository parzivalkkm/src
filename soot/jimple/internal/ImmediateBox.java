// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmediateBox.java

package soot.jimple.internal;

import soot.*;

public class ImmediateBox extends AbstractValueBox
{

    public ImmediateBox(Value value)
    {
        setValue(value);
    }

    public boolean canContainValue(Value value)
    {
        return value instanceof Immediate;
    }
}

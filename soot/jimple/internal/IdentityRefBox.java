// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IdentityRefBox.java

package soot.jimple.internal;

import soot.AbstractValueBox;
import soot.Value;
import soot.jimple.IdentityRef;

public class IdentityRefBox extends AbstractValueBox
{

    public IdentityRefBox(Value value)
    {
        setValue(value);
    }

    public boolean canContainValue(Value value)
    {
        return value instanceof IdentityRef;
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JimpleLocalBox.java

package soot.jimple.internal;

import soot.AbstractValueBox;
import soot.Value;

// Referenced classes of package soot.jimple.internal:
//            JimpleLocal

public class JimpleLocalBox extends AbstractValueBox
{

    public JimpleLocalBox(Value value)
    {
        setValue(value);
    }

    public boolean canContainValue(Value value)
    {
        return value instanceof JimpleLocal;
    }
}

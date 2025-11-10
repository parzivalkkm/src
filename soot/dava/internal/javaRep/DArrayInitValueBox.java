// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DArrayInitValueBox.java

package soot.dava.internal.javaRep;

import soot.AbstractValueBox;
import soot.Value;

// Referenced classes of package soot.dava.internal.javaRep:
//            DArrayInitExpr

public class DArrayInitValueBox extends AbstractValueBox
{

    public DArrayInitValueBox(Value value)
    {
        setValue(value);
    }

    public boolean canContainValue(Value value)
    {
        return value instanceof DArrayInitExpr;
    }
}

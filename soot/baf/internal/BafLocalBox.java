// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BafLocalBox.java

package soot.baf.internal;

import soot.AbstractValueBox;
import soot.Value;

// Referenced classes of package soot.baf.internal:
//            BafLocal

public class BafLocalBox extends AbstractValueBox
{

    public BafLocalBox(Value value)
    {
        setValue(value);
    }

    public boolean canContainValue(Value value)
    {
        return value instanceof BafLocal;
    }
}

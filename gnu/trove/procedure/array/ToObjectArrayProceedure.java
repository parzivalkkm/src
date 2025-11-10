// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ToObjectArrayProceedure.java

package gnu.trove.procedure.array;

import gnu.trove.procedure.TObjectProcedure;

public final class ToObjectArrayProceedure
    implements TObjectProcedure
{

    public ToObjectArrayProceedure(Object target[])
    {
        pos = 0;
        this.target = target;
    }

    public final boolean execute(Object value)
    {
        target[pos++] = value;
        return true;
    }

    private final Object target[];
    private int pos;
}

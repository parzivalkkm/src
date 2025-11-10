// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Transfer.java

package heros.flowfunc;

import heros.FlowFunction;
import heros.TwoElementSet;
import java.util.Collections;
import java.util.Set;

public class Transfer
    implements FlowFunction
{

    public Transfer(Object toValue, Object fromValue)
    {
        this.toValue = toValue;
        this.fromValue = fromValue;
    }

    public Set computeTargets(Object source)
    {
        if(source.equals(fromValue))
            return TwoElementSet.twoElementSet(source, toValue);
        if(source.equals(toValue))
            return Collections.emptySet();
        else
            return Collections.singleton(source);
    }

    private final Object toValue;
    private final Object fromValue;
}

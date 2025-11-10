// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Gen.java

package heros.flowfunc;

import heros.FlowFunction;
import heros.TwoElementSet;
import java.util.Collections;
import java.util.Set;

public class Gen
    implements FlowFunction
{

    public Gen(Object genValue, Object zeroValue)
    {
        this.genValue = genValue;
        this.zeroValue = zeroValue;
    }

    public Set computeTargets(Object source)
    {
        if(source.equals(zeroValue))
            return TwoElementSet.twoElementSet(source, genValue);
        else
            return Collections.singleton(source);
    }

    private final Object genValue;
    private final Object zeroValue;
}

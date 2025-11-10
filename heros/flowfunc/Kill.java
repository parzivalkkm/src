// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Kill.java

package heros.flowfunc;

import heros.FlowFunction;
import java.util.Collections;
import java.util.Set;

public class Kill
    implements FlowFunction
{

    public Kill(Object killValue)
    {
        this.killValue = killValue;
    }

    public Set computeTargets(Object source)
    {
        if(source.equals(killValue))
            return Collections.emptySet();
        else
            return Collections.singleton(source);
    }

    private final Object killValue;
}

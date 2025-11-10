// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KillAll.java

package heros.flowfunc;

import heros.FlowFunction;
import java.util.Collections;
import java.util.Set;

public class KillAll
    implements FlowFunction
{

    private KillAll()
    {
    }

    public Set computeTargets(Object source)
    {
        return Collections.emptySet();
    }

    public static KillAll v()
    {
        return instance;
    }

    private static final KillAll instance = new KillAll();

}

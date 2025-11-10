// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Identity.java

package heros.flowfunc;

import heros.FlowFunction;
import java.util.Collections;
import java.util.Set;

public class Identity
    implements FlowFunction
{

    private Identity()
    {
    }

    public Set computeTargets(Object source)
    {
        return Collections.singleton(source);
    }

    public static Identity v()
    {
        return instance;
    }

    private static final Identity instance = new Identity();

}

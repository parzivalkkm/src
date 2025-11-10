// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WeakObjectType.java

package soot.jimple.toolkits.typing.fast;

import soot.RefType;
import soot.Singletons;

public class WeakObjectType extends RefType
{

    public WeakObjectType(soot.Singletons.Global g)
    {
        super(g);
    }

    public WeakObjectType(String className)
    {
        super(className);
    }
}

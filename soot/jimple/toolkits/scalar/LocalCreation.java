// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalCreation.java

package soot.jimple.toolkits.scalar;

import java.util.Collection;
import soot.Local;
import soot.Type;

public abstract class LocalCreation
{

    public LocalCreation(Collection locals, String prefix)
    {
        localChain = locals;
        this.prefix = prefix;
    }

    public abstract Local newLocal(Type type);

    public abstract Local newLocal(String s, Type type);

    protected final Collection localChain;
    protected final String prefix;
}

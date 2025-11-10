// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IHierarchy.java

package soot.jimple.toolkits.typing.fast;

import java.util.Collection;
import soot.Type;

public interface IHierarchy
{

    public abstract Collection lcas(Type type, Type type1, boolean flag);

    public abstract boolean ancestor(Type type, Type type1);
}

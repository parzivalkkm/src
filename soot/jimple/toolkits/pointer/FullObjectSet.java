// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FullObjectSet.java

package soot.jimple.toolkits.pointer;

import java.util.*;
import soot.*;

// Referenced classes of package soot.jimple.toolkits.pointer:
//            Union

public class FullObjectSet extends Union
{

    public static FullObjectSet v()
    {
        return G.v().soot_jimple_toolkits_pointer_FullObjectSet();
    }

    public static FullObjectSet v(RefType t)
    {
        return Scene.v().getObjectType().toString().equals(t.getClassName()) ? v() : new FullObjectSet(t);
    }

    public static FullObjectSet v(PrimType t)
    {
        return new FullObjectSet(t);
    }

    public FullObjectSet(soot.Singletons.Global g)
    {
        this(Scene.v().getObjectType());
    }

    private FullObjectSet(PrimType declaredType)
    {
        types = Collections.singleton(declaredType);
    }

    private FullObjectSet(RefType declaredType)
    {
        types = Collections.singleton(AnySubType.v(declaredType));
    }

    public Type type()
    {
        return (Type)types.iterator().next();
    }

    public boolean isEmpty()
    {
        return false;
    }

    public boolean hasNonEmptyIntersection(PointsToSet other)
    {
        return other != null;
    }

    public Set possibleTypes()
    {
        return types;
    }

    public boolean addAll(PointsToSet s)
    {
        return false;
    }

    public Set possibleStringConstants()
    {
        return null;
    }

    public Set possibleClassConstants()
    {
        return null;
    }

    public int depth()
    {
        return 0;
    }

    private final Set types;
}

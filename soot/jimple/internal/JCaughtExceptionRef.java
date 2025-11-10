// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JCaughtExceptionRef.java

package soot.jimple.internal;

import java.util.Collections;
import java.util.List;
import soot.*;
import soot.jimple.CaughtExceptionRef;
import soot.jimple.RefSwitch;
import soot.util.Switch;

public class JCaughtExceptionRef
    implements CaughtExceptionRef
{

    public JCaughtExceptionRef()
    {
    }

    public boolean equivTo(Object c)
    {
        return c instanceof CaughtExceptionRef;
    }

    public int equivHashCode()
    {
        return 1729;
    }

    public Object clone()
    {
        return new JCaughtExceptionRef();
    }

    public String toString()
    {
        return "@caughtexception";
    }

    public void toString(UnitPrinter up)
    {
        up.identityRef(this);
    }

    public final List getUseBoxes()
    {
        return Collections.emptyList();
    }

    public Type getType()
    {
        return RefType.v(Scene.v().getBaseExceptionType().getClassName());
    }

    public void apply(Switch sw)
    {
        ((RefSwitch)sw).caseCaughtExceptionRef(this);
    }
}

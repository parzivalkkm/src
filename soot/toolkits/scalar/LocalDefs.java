// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalDefs.java

package soot.toolkits.scalar;

import java.util.List;
import soot.Local;
import soot.Unit;

public interface LocalDefs
{

    public abstract List getDefsOfAt(Local local, Unit unit);

    public abstract List getDefsOf(Local local);
}

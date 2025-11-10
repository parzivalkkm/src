// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClientAccessibilityOracle.java

package soot.jimple.spark.internal;

import soot.SootField;
import soot.SootMethod;

public interface ClientAccessibilityOracle
{

    public abstract boolean isAccessible(SootMethod sootmethod);

    public abstract boolean isAccessible(SootField sootfield);
}

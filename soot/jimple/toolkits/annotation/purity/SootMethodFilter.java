// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootMethodFilter.java

package soot.jimple.toolkits.annotation.purity;

import soot.SootMethod;

public interface SootMethodFilter
{

    public abstract boolean want(SootMethod sootmethod);
}

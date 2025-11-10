// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IMemoryManager.java

package soot.jimple.infoflow.solver.memory;


public interface IMemoryManager
{

    public abstract Object handleMemoryObject(Object obj);

    public abstract Object handleGeneratedMemoryObject(Object obj, Object obj1);

    public abstract boolean isEssentialJoinPoint(Object obj, Object obj1);
}

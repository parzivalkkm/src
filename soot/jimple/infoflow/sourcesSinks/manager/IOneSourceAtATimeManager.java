// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IOneSourceAtATimeManager.java

package soot.jimple.infoflow.sourcesSinks.manager;


public interface IOneSourceAtATimeManager
{

    public abstract void setOneSourceAtATimeEnabled(boolean flag);

    public abstract boolean isOneSourceAtATimeEnabled();

    public abstract void resetCurrentSource();

    public abstract void nextSource();

    public abstract boolean hasNextSource();
}

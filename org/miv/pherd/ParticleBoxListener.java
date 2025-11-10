// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParticleBoxListener.java

package org.miv.pherd;


public interface ParticleBoxListener
{

    public abstract void particleAdded(Object obj, double d, double d1, double d2);

    public abstract void particleMoved(Object obj, double d, double d1, double d2);

    public abstract void particleAttributeChanged(Object obj, String s, Object obj1, boolean flag);

    public abstract void particleRemoved(Object obj);

    public abstract void stepFinished(int i);
}

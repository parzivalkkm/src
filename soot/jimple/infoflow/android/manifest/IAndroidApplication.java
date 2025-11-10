// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IAndroidApplication.java

package soot.jimple.infoflow.android.manifest;


public interface IAndroidApplication
{

    public abstract boolean isEnabled();

    public abstract boolean isDebuggable();

    public abstract boolean isAllowBackup();

    public abstract String getName();

    public abstract Boolean isUsesCleartextTraffic();
}

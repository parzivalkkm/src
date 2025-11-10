// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComponentType.java

package soot.jimple.infoflow.android.manifest;


public final class ComponentType extends Enum
{

    public static ComponentType[] values()
    {
        return (ComponentType[])$VALUES.clone();
    }

    public static ComponentType valueOf(String name)
    {
        return (ComponentType)Enum.valueOf(soot/jimple/infoflow/android/manifest/ComponentType, name);
    }

    private ComponentType(String s, int i)
    {
        super(s, i);
    }

    public static final ComponentType Activity;
    public static final ComponentType Service;
    public static final ComponentType ContentProvider;
    public static final ComponentType BroadcastReceiver;
    private static final ComponentType $VALUES[];

    static 
    {
        Activity = new ComponentType("Activity", 0);
        Service = new ComponentType("Service", 1);
        ContentProvider = new ComponentType("ContentProvider", 2);
        BroadcastReceiver = new ComponentType("BroadcastReceiver", 3);
        $VALUES = (new ComponentType[] {
            Activity, Service, ContentProvider, BroadcastReceiver
        });
    }
}

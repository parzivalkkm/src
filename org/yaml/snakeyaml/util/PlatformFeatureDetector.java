// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PlatformFeatureDetector.java

package org.yaml.snakeyaml.util;


public class PlatformFeatureDetector
{

    public PlatformFeatureDetector()
    {
        isRunningOnAndroid = null;
    }

    public boolean isRunningOnAndroid()
    {
        if(isRunningOnAndroid == null)
        {
            String name = System.getProperty("java.runtime.name");
            isRunningOnAndroid = Boolean.valueOf(name != null && name.startsWith("Android Runtime"));
        }
        return isRunningOnAndroid.booleanValue();
    }

    private Boolean isRunningOnAndroid;
}

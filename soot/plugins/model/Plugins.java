// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Plugins.java

package soot.plugins.model;

import java.util.LinkedList;
import java.util.List;

public class Plugins
{

    public Plugins()
    {
    }

    public List getPluginDescriptions()
    {
        return pluginDescriptions;
    }

    private final List pluginDescriptions = new LinkedList();
}

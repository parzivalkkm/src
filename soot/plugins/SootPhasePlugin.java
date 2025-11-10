// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootPhasePlugin.java

package soot.plugins;

import soot.Transformer;
import soot.plugins.model.PhasePluginDescription;

public interface SootPhasePlugin
{

    public abstract String[] getDeclaredOptions();

    public abstract String[] getDefaultOptions();

    public abstract Transformer getTransformer();

    public abstract void setDescription(PhasePluginDescription phaseplugindescription);

    public static final String ENABLED_BY_DEFAULT = "enabled:true";
}

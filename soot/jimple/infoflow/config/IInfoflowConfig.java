// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IInfoflowConfig.java

package soot.jimple.infoflow.config;

import soot.jimple.infoflow.InfoflowConfiguration;
import soot.options.Options;

public interface IInfoflowConfig
{

    public abstract void setSootOptions(Options options, InfoflowConfiguration infoflowconfiguration);
}

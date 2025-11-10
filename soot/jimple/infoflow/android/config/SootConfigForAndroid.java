// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootConfigForAndroid.java

package soot.jimple.infoflow.android.config;

import java.util.LinkedList;
import java.util.List;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.config.IInfoflowConfig;
import soot.options.Options;

public class SootConfigForAndroid
    implements IInfoflowConfig
{

    public SootConfigForAndroid()
    {
    }

    public void setSootOptions(Options options, InfoflowConfiguration config)
    {
        List excludeList = new LinkedList();
        excludeList.add("java.*");
        excludeList.add("sun.*");
        excludeList.add("android.*");
        excludeList.add("org.apache.*");
        excludeList.add("org.eclipse.*");
        excludeList.add("soot.*");
        excludeList.add("javax.*");
        options.set_exclude(excludeList);
        Options.v().set_no_bodies_for_excluded(true);
    }
}

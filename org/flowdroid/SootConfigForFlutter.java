// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootConfigForFlutter.java

package org.flowdroid;

import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.android.config.SootConfigForAndroid;
import soot.options.Options;

public class SootConfigForFlutter extends SootConfigForAndroid
{

    public SootConfigForFlutter()
    {
    }

    public void setSootOptions(Options options, InfoflowConfiguration config)
    {
        super.setSootOptions(options, config);
        Options.v().set_allow_phantom_refs(true);
        Options.v().set_prepend_classpath(true);
        Options.v().set_validate(true);
        Options.v().set_whole_program(true);
        Options.v().set_include_all(true);
    }
}

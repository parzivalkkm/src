// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IJbcoTransform.java

package soot.jbco;

import java.io.PrintStream;
import soot.G;
import soot.options.Options;

// Referenced classes of package soot.jbco:
//            Main

public interface IJbcoTransform
{

    public abstract String getName();

    public abstract String[] getDependencies();

    public abstract void outputSummary();

    public boolean isVerbose()
    {
        return G.v().soot_options_Options().verbose() || Main.jbcoVerbose;
    }

    public boolean isDebugEnabled()
    {
        return Main.jbcoDebug;
    }

    /**
     * @deprecated Field out is deprecated
     */
    public static final PrintStream out = G.v().out;
    /**
     * @deprecated Field output is deprecated
     */
    public static final boolean output = G.v().soot_options_Options().verbose() || Main.jbcoVerbose;
    /**
     * @deprecated Field debug is deprecated
     */
    public static final boolean debug = Main.jbcoDebug;

}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MhpTransformer.java

package soot.jimple.toolkits.thread.mhp;

import java.util.Map;
import soot.*;

// Referenced classes of package soot.jimple.toolkits.thread.mhp:
//            SynchObliviousMhpAnalysis, MhpTester

public class MhpTransformer extends SceneTransformer
{

    public MhpTransformer(soot.Singletons.Global g)
    {
    }

    public static MhpTransformer v()
    {
        return G.v().soot_jimple_toolkits_thread_mhp_MhpTransformer();
    }

    protected void internalTransform(String phaseName, Map options)
    {
        getMhpTester().printMhpSummary();
    }

    public MhpTester getMhpTester()
    {
        if(mhpTester == null)
            mhpTester = new SynchObliviousMhpAnalysis();
        return mhpTester;
    }

    public void setMhpTester(MhpTester mhpTester)
    {
        this.mhpTester = mhpTester;
    }

    MhpTester mhpTester;
}

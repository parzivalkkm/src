// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DependenceTagAggregator.java

package soot.jimple.toolkits.pointer;

import soot.G;
import soot.Singletons;
import soot.tagkit.ImportantTagAggregator;
import soot.tagkit.Tag;

// Referenced classes of package soot.jimple.toolkits.pointer:
//            DependenceTag

public class DependenceTagAggregator extends ImportantTagAggregator
{

    public DependenceTagAggregator(soot.Singletons.Global g)
    {
    }

    public static DependenceTagAggregator v()
    {
        return G.v().soot_jimple_toolkits_pointer_DependenceTagAggregator();
    }

    public boolean wantTag(Tag t)
    {
        return t instanceof DependenceTag;
    }

    public String aggregatedName()
    {
        return "SideEffectAttribute";
    }
}

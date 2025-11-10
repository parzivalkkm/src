// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LineNumberTagAggregator.java

package soot.tagkit;

import java.util.LinkedList;
import soot.*;

// Referenced classes of package soot.tagkit:
//            FirstTagAggregator, LineNumberTag, SourceLnPosTag, Tag

public class LineNumberTagAggregator extends FirstTagAggregator
{

    public LineNumberTagAggregator(soot.Singletons.Global g)
    {
    }

    public static LineNumberTagAggregator v()
    {
        return G.v().soot_tagkit_LineNumberTagAggregator();
    }

    public boolean wantTag(Tag t)
    {
        return (t instanceof LineNumberTag) || (t instanceof SourceLnPosTag);
    }

    public String aggregatedName()
    {
        return "LineNumberTable";
    }

    public void considerTag(Tag t, Unit u, LinkedList tags, LinkedList units)
    {
        if(!(u instanceof IdentityUnit))
            super.considerTag(t, u, tags, units);
    }
}

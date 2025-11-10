// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayNullTagAggregator.java

package soot.jimple.toolkits.annotation.tags;

import java.util.LinkedList;
import soot.*;
import soot.baf.Inst;
import soot.tagkit.Tag;
import soot.tagkit.TagAggregator;

// Referenced classes of package soot.jimple.toolkits.annotation.tags:
//            OneByteCodeTag, ArrayNullCheckTag

public class ArrayNullTagAggregator extends TagAggregator
{

    public ArrayNullTagAggregator(soot.Singletons.Global g)
    {
    }

    public static ArrayNullTagAggregator v()
    {
        return G.v().soot_jimple_toolkits_annotation_tags_ArrayNullTagAggregator();
    }

    public boolean wantTag(Tag t)
    {
        return t instanceof OneByteCodeTag;
    }

    public void considerTag(Tag t, Unit u, LinkedList tags, LinkedList units)
    {
        Inst i = (Inst)u;
        if(!i.containsInvokeExpr() && !i.containsFieldRef() && !i.containsArrayRef())
            return;
        OneByteCodeTag obct = (OneByteCodeTag)t;
        if(units.size() == 0 || units.getLast() != u)
        {
            units.add(u);
            tags.add(new ArrayNullCheckTag());
        }
        ArrayNullCheckTag anct = (ArrayNullCheckTag)tags.getLast();
        anct.accumulate(obct.getValue()[0]);
    }

    public String aggregatedName()
    {
        return "ArrayNullCheckAttribute";
    }
}

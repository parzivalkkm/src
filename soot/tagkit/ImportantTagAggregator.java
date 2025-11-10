// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImportantTagAggregator.java

package soot.tagkit;

import java.util.LinkedList;
import soot.Unit;
import soot.baf.Inst;

// Referenced classes of package soot.tagkit:
//            TagAggregator, Tag

public abstract class ImportantTagAggregator extends TagAggregator
{

    public ImportantTagAggregator()
    {
    }

    public void considerTag(Tag t, Unit u, LinkedList tags, LinkedList units)
    {
        Inst i = (Inst)u;
        if(i.containsInvokeExpr() || i.containsFieldRef() || i.containsArrayRef() || i.containsNewExpr())
        {
            units.add(u);
            tags.add(t);
        }
    }
}

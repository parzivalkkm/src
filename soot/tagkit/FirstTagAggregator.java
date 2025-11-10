// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FirstTagAggregator.java

package soot.tagkit;

import java.util.LinkedList;
import soot.Unit;

// Referenced classes of package soot.tagkit:
//            TagAggregator, Tag

public abstract class FirstTagAggregator extends TagAggregator
{

    public FirstTagAggregator()
    {
    }

    public void considerTag(Tag t, Unit u, LinkedList tags, LinkedList units)
    {
        if(units.size() <= 0 || units.getLast() != u)
        {
            units.add(u);
            tags.add(t);
        }
    }
}

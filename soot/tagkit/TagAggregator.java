// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TagAggregator.java

package soot.tagkit;

import java.util.*;
import soot.*;
import soot.baf.BafBody;

// Referenced classes of package soot.tagkit:
//            Tag, CodeAttribute

public abstract class TagAggregator extends BodyTransformer
{

    public TagAggregator()
    {
    }

    public abstract boolean wantTag(Tag tag);

    public abstract void considerTag(Tag tag, Unit unit, LinkedList linkedlist, LinkedList linkedlist1);

    public abstract String aggregatedName();

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        BafBody body = (BafBody)b;
        LinkedList tags = new LinkedList();
        LinkedList units = new LinkedList();
        for(Iterator iterator = body.getUnits().iterator(); iterator.hasNext();)
        {
            Unit unit = (Unit)iterator.next();
            Iterator iterator1 = unit.getTags().iterator();
            while(iterator1.hasNext()) 
            {
                Tag tag = (Tag)iterator1.next();
                if(wantTag(tag))
                    considerTag(tag, unit, tags, units);
            }
        }

        if(units.size() > 0)
            b.addTag(new CodeAttribute(aggregatedName(), new LinkedList(units), new LinkedList(tags)));
        fini();
    }

    public void fini()
    {
    }
}

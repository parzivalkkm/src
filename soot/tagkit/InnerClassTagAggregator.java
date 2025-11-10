// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InnerClassTagAggregator.java

package soot.tagkit;

import java.util.*;
import soot.*;
import soot.util.Chain;

// Referenced classes of package soot.tagkit:
//            Tag, InnerClassTag, InnerClassAttribute

public class InnerClassTagAggregator extends SceneTransformer
{

    public InnerClassTagAggregator(soot.Singletons.Global g)
    {
    }

    public static InnerClassTagAggregator v()
    {
        return G.v().soot_tagkit_InnerClassTagAggregator();
    }

    public String aggregatedName()
    {
        return "InnerClasses";
    }

    public void internalTransform(String phaseName, Map options)
    {
        Iterator iterator = Scene.v().getApplicationClasses().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootClass nextSc = (SootClass)iterator.next();
            ArrayList list = new ArrayList();
            Iterator iterator1 = nextSc.getTags().iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Tag t = (Tag)iterator1.next();
                if(t instanceof InnerClassTag)
                    list.add((InnerClassTag)t);
            } while(true);
            if(!list.isEmpty())
                nextSc.addTag(new InnerClassAttribute(list));
        } while(true);
    }
}

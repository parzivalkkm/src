// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BafLineNumberer.java

package soot.jbco.bafTransformations;

import java.util.*;
import soot.*;
import soot.baf.IdentityInst;
import soot.baf.Inst;
import soot.jbco.IJbcoTransform;
import soot.tagkit.LineNumberTag;
import soot.tagkit.Tag;

public class BafLineNumberer extends BodyTransformer
    implements IJbcoTransform
{

    public BafLineNumberer()
    {
    }

    public void outputSummary()
    {
    }

    public String[] getDependencies()
    {
        return (new String[] {
            name
        });
    }

    public String getName()
    {
        return name;
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        int idx = 0;
        PatchingChain units = b.getUnits();
        Iterator it = units.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Inst i = (Inst)it.next();
            List tags = i.getTags();
            int k = 0;
            do
            {
                if(k >= tags.size())
                    break;
                Tag t = (Tag)tags.get(k);
                if(t instanceof LineNumberTag)
                {
                    tags.remove(k);
                    break;
                }
                k++;
            } while(true);
            if(!(i instanceof IdentityInst))
                i.addTag(new LineNumberTag(idx++));
        } while(true);
    }

    public static String name = "bb.jbco_bln";

}

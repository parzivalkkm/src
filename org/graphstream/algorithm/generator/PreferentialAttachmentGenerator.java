// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PreferentialAttachmentGenerator.java

package org.graphstream.algorithm.generator;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Random;

// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

/**
 * @deprecated Class PreferentialAttachmentGenerator is deprecated
 */

public class PreferentialAttachmentGenerator extends BaseGenerator
{

    public PreferentialAttachmentGenerator()
    {
        degreeMax = 0;
        edgesCount = 0;
        directed = false;
    }

    public void begin()
    {
        degrees = new ArrayList();
        degreeMax = 0;
        addNode("0");
        degrees.add(Integer.valueOf(0));
    }

    public boolean nextEvents()
    {
        int index = degrees.size();
        String id = Integer.toString(index);
        addNode(id);
        degrees.add(Integer.valueOf(0));
        int sumDeg = edgesCount * 2;
        double sumProba = 0.0D;
        double rnd = random.nextDouble();
        int otherIdx = -1;
        for(int i = 0; i < index; i++)
        {
            double proba = sumDeg != 0 ? (double)((Integer)degrees.get(i)).intValue() / (double)sumDeg : 1.0D;
            sumProba += proba;
            if(sumProba > rnd)
            {
                otherIdx = i;
                i = index;
            }
        }

        if(otherIdx >= 0)
        {
            String oid = Integer.toString(otherIdx);
            String eid = (new StringBuilder()).append(id).append("_").append(oid).toString();
            addEdge(eid, oid, id);
            edgesCount++;
            degrees.set(otherIdx, Integer.valueOf(((Integer)degrees.get(otherIdx)).intValue() + 1));
            degrees.set(index, Integer.valueOf(((Integer)degrees.get(index)).intValue() + 1));
        } else
        {
            System.err.printf("PreferentialAttachmentGenerator: Aieuu!%n", new Object[0]);
        }
        return true;
    }

    public void end()
    {
        degrees.clear();
        degrees = null;
        degreeMax = 0;
        super.end();
    }

    protected ArrayList degrees;
    protected int degreeMax;
    protected int edgesCount;
}

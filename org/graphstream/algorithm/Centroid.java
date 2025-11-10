// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Centroid.java

package org.graphstream.algorithm;

import java.io.PrintStream;
import java.util.HashSet;
import java.util.Iterator;
import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;

// Referenced classes of package org.graphstream.algorithm:
//            Algorithm, APSP

public class Centroid
    implements Algorithm
{

    public Centroid()
    {
        this("centroid");
    }

    public Centroid(String centroidAttribute)
    {
        this(centroidAttribute, Boolean.TRUE, Boolean.FALSE);
    }

    public Centroid(String centroidAttribute, Object isInCentroid, Object isNotInCentroid)
    {
        this(centroidAttribute, Boolean.TRUE, Boolean.FALSE, "APSPInfo");
    }

    public Centroid(String centroidAttribute, Object isInCentroid, Object isNotInCentroid, String apspInfoAttribute)
    {
        this.centroidAttribute = centroidAttribute;
        this.isInCentroid = isInCentroid;
        this.isNotInCentroid = isNotInCentroid;
        this.apspInfoAttribute = apspInfoAttribute;
    }

    public void init(Graph graph)
    {
        this.graph = graph;
    }

    public void compute()
    {
        float min = 3.402823E+038F;
        HashSet centroid = new HashSet();
        Iterator i$ = graph.getEachNode().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Node node = (Node)i$.next();
            float m = 0.0F;
            APSP.APSPInfo info = (APSP.APSPInfo)node.getAttribute(apspInfoAttribute);
            if(info == null)
                System.err.printf("APSPInfo missing. Did you compute APSP before ?\n", new Object[0]);
            Iterator i$ = graph.getEachNode().iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Node other = (Node)i$.next();
                if(node != other)
                {
                    double d = info.getLengthTo(other.getId());
                    if(d < 0.0D)
                        System.err.printf("Found a negative length value in centroid algorithm. Is graph connected ?\n", new Object[0]);
                    else
                        m = (float)((double)m + d);
                }
            } while(true);
            if(m < min)
            {
                centroid.clear();
                centroid.add(node);
                min = m;
            } else
            if(m == min)
                centroid.add(node);
        } while(true);
        Node node;
        for(i$ = graph.getEachNode().iterator(); i$.hasNext(); node.setAttribute(centroidAttribute, new Object[] {
    centroid.contains(node) ? isInCentroid : isNotInCentroid
}))
            node = (Node)i$.next();

        centroid.clear();
    }

    public String getAPSPInfoAttribute()
    {
        return apspInfoAttribute;
    }

    public void setAPSPInfoAttribute(String attribute)
    {
        apspInfoAttribute = attribute;
    }

    public Object getIsInCentroidValue()
    {
        return isInCentroid;
    }

    public void setIsInCentroidValue(Object value)
    {
        isInCentroid = value;
    }

    public Object getIsNotInCentroidValue()
    {
        return isNotInCentroid;
    }

    public void setIsNotInCentroidValue(Object value)
    {
        isNotInCentroid = value;
    }

    public String getCentroidAttribute()
    {
        return centroidAttribute;
    }

    public void setCentroidAttribute(String centroidAttribute)
    {
        this.centroidAttribute = centroidAttribute;
    }

    protected Graph graph;
    protected String apspInfoAttribute;
    protected String centroidAttribute;
    protected Object isInCentroid;
    protected Object isNotInCentroid;
}

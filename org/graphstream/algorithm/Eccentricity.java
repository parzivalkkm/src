// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Eccentricity.java

package org.graphstream.algorithm;

import java.io.PrintStream;
import java.util.HashSet;
import java.util.Iterator;
import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;

// Referenced classes of package org.graphstream.algorithm:
//            Algorithm, APSP

public class Eccentricity
    implements Algorithm
{

    public Eccentricity()
    {
        this("eccentricity");
    }

    public Eccentricity(String eccentricityAttribute)
    {
        this(eccentricityAttribute, Boolean.TRUE, Boolean.FALSE);
    }

    public Eccentricity(String eccentricityAttribute, Object isInEccentricity, Object isNotInEccentricity)
    {
        this(eccentricityAttribute, Boolean.TRUE, Boolean.FALSE, "APSPInfo");
    }

    public Eccentricity(String eccentricityAttribute, Object isInEccentricity, Object isNotInEccentricity, String apspInfoAttribute)
    {
        this.apspInfoAttribute = "APSPInfo";
        this.eccentricityAttribute = "eccentricity";
        this.isInEccentricity = Boolean.TRUE;
        this.isNotInEccentricity = Boolean.FALSE;
        this.eccentricityAttribute = eccentricityAttribute;
        this.isInEccentricity = isInEccentricity;
        this.isNotInEccentricity = isNotInEccentricity;
        this.apspInfoAttribute = apspInfoAttribute;
    }

    public void init(Graph graph)
    {
        this.graph = graph;
    }

    public void compute()
    {
        double min = 1.7976931348623157E+308D;
        HashSet eccentricity = new HashSet();
        Iterator i$ = graph.getEachNode().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Node node = (Node)i$.next();
            double m = 4.9406564584124654E-324D;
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
                        System.err.printf("Found a negative length value in eccentricity algorithm. Is graph connected ?\n", new Object[0]);
                    else
                    if(d > m)
                        m = d;
                }
            } while(true);
            if(m < min)
            {
                eccentricity.clear();
                eccentricity.add(node);
                min = m;
            } else
            if(m == min)
                eccentricity.add(node);
        } while(true);
        Node node;
        for(i$ = graph.getEachNode().iterator(); i$.hasNext(); node.setAttribute(eccentricityAttribute, new Object[] {
    eccentricity.contains(node) ? isInEccentricity : isNotInEccentricity
}))
            node = (Node)i$.next();

        eccentricity.clear();
    }

    public String getAPSPInfoAttribute()
    {
        return apspInfoAttribute;
    }

    public void setAPSPInfoAttribute(String attribute)
    {
        apspInfoAttribute = attribute;
    }

    public Object getIsInEccentricityValue()
    {
        return isInEccentricity;
    }

    public void setIsInEccentricityValue(Object value)
    {
        isInEccentricity = value;
    }

    public Object getIsNotInEccentricityValue()
    {
        return isNotInEccentricity;
    }

    public void setIsNotInEccentricityValue(Object value)
    {
        isNotInEccentricity = value;
    }

    public String getEccentricityAttribute()
    {
        return eccentricityAttribute;
    }

    public void setEccentricityAttribute(String eccentricityAttribute)
    {
        this.eccentricityAttribute = eccentricityAttribute;
    }

    protected Graph graph;
    protected String apspInfoAttribute;
    protected String eccentricityAttribute;
    protected Object isInEccentricity;
    protected Object isNotInEccentricity;
}

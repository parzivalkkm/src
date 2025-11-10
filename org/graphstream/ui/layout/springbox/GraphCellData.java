// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraphCellData.java

package org.graphstream.ui.layout.springbox;

import java.util.*;
import org.miv.pherd.geom.Point3;
import org.miv.pherd.ntree.*;

// Referenced classes of package org.graphstream.ui.layout.springbox:
//            NodeParticle

public class GraphCellData extends BarycenterCellData
{

    public GraphCellData()
    {
    }

    public double getDegree()
    {
        return degree;
    }

    public CellData newCellData()
    {
        return new GraphCellData();
    }

    public void recompute()
    {
        double x = 0.0D;
        double y = 0.0D;
        double z = 0.0D;
        double n = 0.0D;
        weight = 0.0D;
        degree = 0.0D;
        if(cell.isLeaf())
        {
            for(Iterator particles = cell.getParticles(); particles.hasNext();)
            {
                NodeParticle particle = (NodeParticle)particles.next();
                x += particle.getPosition().x;
                y += particle.getPosition().y;
                z += particle.getPosition().z;
                weight += particle.getWeight();
                degree += particle.getEdges().size();
                n++;
            }

            if(n > 0.0D)
            {
                x /= n;
                y /= n;
                z /= n;
            }
            center.set(x, y, z);
        } else
        {
            double subcnt = cell.getSpace().getDivisions();
            double totpop = cell.getPopulation();
            int verif = 0;
            if(totpop > 0.0D)
            {
                for(int i = 0; (double)i < subcnt; i++)
                {
                    Cell subcell = cell.getSub(i);
                    GraphCellData data = (GraphCellData)subcell.getData();
                    double pop = subcell.getPopulation();
                    verif = (int)((double)verif + pop);
                    x += data.center.x * pop;
                    y += data.center.y * pop;
                    z += data.center.z * pop;
                    weight += data.weight;
                    degree += data.degree;
                }

                if(!$assertionsDisabled && (double)verif != totpop)
                    throw new AssertionError("Discrepancy in population counts ?");
                x /= totpop;
                y /= totpop;
                z /= totpop;
            }
            center.set(x, y, z);
        }
        NTreeListener listener;
        for(Iterator i$ = cell.getTree().getListeners().iterator(); i$.hasNext(); listener.cellData(cell.getId(), "barycenter", this))
            listener = (NTreeListener)i$.next();

    }

    public double degree;
    static final boolean $assertionsDisabled = !org/graphstream/ui/layout/springbox/GraphCellData.desiredAssertionStatus();

}

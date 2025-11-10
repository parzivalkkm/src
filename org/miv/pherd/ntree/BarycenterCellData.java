// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BarycenterCellData.java

package org.miv.pherd.ntree;

import java.util.ArrayList;
import java.util.Iterator;
import org.miv.pherd.Particle;
import org.miv.pherd.geom.Point3;

// Referenced classes of package org.miv.pherd.ntree:
//            NTreeListener, CellData, Cell, CellSpace, 
//            NTree

public class BarycenterCellData
    implements CellData
{

    public BarycenterCellData()
    {
        marked = null;
        center = new Point3(0.0D, 0.0D, 0.0D);
    }

    public Point3 getCenter()
    {
        return center;
    }

    public double getWeight()
    {
        return weight;
    }

    public double distanceFrom(Point3 p)
    {
        return p.distance(center);
    }

    public CellData newCellData()
    {
        return new BarycenterCellData();
    }

    public void setCell(Cell cell)
    {
        this.cell = cell;
    }

    public void recompute()
    {
        double x = 0.0D;
        double y = 0.0D;
        double z = 0.0D;
        double n = 0.0D;
        weight = 0.0D;
        if(cell.isLeaf())
        {
            for(Iterator particles = cell.getParticles(); particles.hasNext();)
            {
                Particle particle = (Particle)particles.next();
                x += particle.getPosition().x;
                y += particle.getPosition().y;
                z += particle.getPosition().z;
                weight += particle.getWeight();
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
            double totpop = cell.population;
            int verif = 0;
            if(totpop > 0.0D)
            {
                for(int i = 0; (double)i < subcnt; i++)
                {
                    Cell subcell = cell.getSub(i);
                    BarycenterCellData data = (BarycenterCellData)subcell.getData();
                    double pop = subcell.population;
                    verif = (int)((double)verif + pop);
                    x += data.center.x * pop;
                    y += data.center.y * pop;
                    z += data.center.z * pop;
                    weight += data.weight;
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
        for(Iterator i$ = cell.tree.listeners.iterator(); i$.hasNext(); listener.cellData(cell.getId(), "barycenter", this))
            listener = (NTreeListener)i$.next();

    }

    public Point3 center;
    public double weight;
    public Cell cell;
    public Object marked;
    static final boolean $assertionsDisabled = !org/miv/pherd/ntree/BarycenterCellData.desiredAssertionStatus();

}

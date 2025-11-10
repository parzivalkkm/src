// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SpringBoxNodeParticle.java

package org.graphstream.ui.layout.springbox.implementations;

import java.util.ArrayList;
import java.util.Iterator;
import org.graphstream.ui.geom.Vector3;
import org.graphstream.ui.layout.springbox.*;
import org.miv.pherd.ParticleBox;
import org.miv.pherd.geom.Point3;
import org.miv.pherd.ntree.*;

// Referenced classes of package org.graphstream.ui.layout.springbox.implementations:
//            SpringBox

public class SpringBoxNodeParticle extends NodeParticle
{

    public SpringBoxNodeParticle(SpringBox box, String id)
    {
        this(box, id, box.randomXInsideBounds(), box.randomYInsideBounds(), box.is3D() ? box.randomZInsideBounds() : 0.0D);
        this.box = box;
    }

    public SpringBoxNodeParticle(SpringBox box, String id, double x, double y, double z)
    {
        super(box, id, x, y, z);
    }

    protected void repulsionN2(Vector3 delta)
    {
        SpringBox box = (SpringBox)this.box;
        boolean is3D = box.is3D();
        ParticleBox nodes = box.getSpatialIndex();
        Energies energies = box.getEnergies();
        Iterator i = nodes.getParticleIdIterator();
        do
        {
            if(!i.hasNext())
                break;
            SpringBoxNodeParticle node = (SpringBoxNodeParticle)nodes.getParticle(i.next());
            if(node != this)
            {
                delta.set(node.pos.x - pos.x, node.pos.y - pos.y, is3D ? node.pos.z - pos.z : 0.0D);
                double len = delta.normalize();
                if(len > 0.0D)
                {
                    if(len < box.k)
                        len = box.k;
                    double factor = len == 0.0D ? 1.0000000000000001E-005D : (box.K2 / (len * len)) * node.weight;
                    energies.accumulateEnergy(factor);
                    delta.scalarMult(-factor);
                    disp.add(delta);
                }
            }
        } while(true);
    }

    protected void repulsionNLogN(Vector3 delta)
    {
        recurseRepulsion(box.getSpatialIndex().getNTree().getRootCell(), delta);
    }

    protected void recurseRepulsion(Cell cell, Vector3 delta)
    {
        SpringBox box = (SpringBox)this.box;
        boolean is3D = box.is3D();
        Energies energies = box.getEnergies();
        if(intersection(cell))
        {
            if(cell.isLeaf())
            {
                Iterator i = cell.getParticles();
                do
                {
                    if(!i.hasNext())
                        break;
                    SpringBoxNodeParticle node = (SpringBoxNodeParticle)i.next();
                    if(node != this)
                    {
                        delta.set(node.pos.x - pos.x, node.pos.y - pos.y, is3D ? node.pos.z - pos.z : 0.0D);
                        double len = delta.normalize();
                        if(len > 0.0D)
                        {
                            if(len < box.k)
                                len = box.k;
                            double factor = len == 0.0D ? 1.0000000000000001E-005D : (box.K2 / (len * len)) * node.weight;
                            energies.accumulateEnergy(factor);
                            repE += factor;
                            delta.scalarMult(-factor);
                            disp.add(delta);
                        }
                    }
                } while(true);
            } else
            {
                int div = cell.getSpace().getDivisions();
                for(int i = 0; i < div; i++)
                    recurseRepulsion(cell.getSub(i), delta);

            }
        } else
        if(cell != this.cell)
        {
            GraphCellData bary = (GraphCellData)cell.getData();
            double dist = bary.distanceFrom(pos);
            double size = cell.getSpace().getSize();
            if(!cell.isLeaf() && size / dist > box.getBarnesHutTheta())
            {
                int div = cell.getSpace().getDivisions();
                for(int i = 0; i < div; i++)
                    recurseRepulsion(cell.getSub(i), delta);

            } else
            if(bary.weight != 0.0D)
            {
                delta.set(bary.center.x - pos.x, bary.center.y - pos.y, is3D ? bary.center.z - pos.z : 0.0D);
                double len = delta.normalize();
                if(len > 0.0D)
                {
                    if(len < box.k)
                        len = box.k;
                    double factor = len == 0.0D ? 9.9999997473787516E-006D : (box.K2 / (len * len)) * bary.weight;
                    energies.accumulateEnergy(factor);
                    delta.scalarMult(-factor);
                    repE += factor;
                    disp.add(delta);
                }
            }
        }
    }

    protected void attraction(Vector3 delta)
    {
        SpringBox box = (SpringBox)this.box;
        boolean is3D = box.is3D();
        Energies energies = box.getEnergies();
        int neighbourCount = neighbours.size();
        Iterator i$ = neighbours.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            EdgeSpring edge = (EdgeSpring)i$.next();
            if(!edge.ignored)
            {
                NodeParticle other = edge.getOpposite(this);
                Point3 opos = other.getPosition();
                delta.set(opos.x - pos.x, opos.y - pos.y, is3D ? opos.z - pos.z : 0.0D);
                double len = delta.normalize();
                double k = box.k * edge.weight;
                double factor = box.K1 * (len - k);
                delta.scalarMult(factor * (double)(1.0F / ((float)neighbourCount * 0.1F)));
                disp.add(delta);
                attE += factor;
                energies.accumulateEnergy(factor);
            }
        } while(true);
    }

    protected void gravity(Vector3 delta)
    {
        SpringBox box = (SpringBox)this.box;
        boolean is3D = box.is3D();
        delta.set(-pos.x, -pos.y, is3D ? -pos.z : 0.0D);
        delta.normalize();
        delta.scalarMult(box.getGravityFactor());
        disp.add(delta);
    }

    protected boolean intersection(Cell cell)
    {
        SpringBox box = (SpringBox)this.box;
        double k = box.k;
        double vz = box.getViewZone();
        Anchor lo = cell.getSpace().getLoAnchor();
        Anchor hi = cell.getSpace().getHiAnchor();
        double x1 = lo.x;
        double x2 = hi.x;
        double X1 = pos.x - k * vz;
        double X2 = pos.x + k * vz;
        if(X2 < x1 || X1 > x2)
            return false;
        double y1 = lo.y;
        double y2 = hi.y;
        double Y1 = pos.y - k * vz;
        double Y2 = pos.y + k * vz;
        if(Y2 < y1 || Y1 > y2)
            return false;
        double z1 = lo.z;
        double z2 = hi.z;
        double Z1 = pos.z - k * vz;
        double Z2 = pos.z + k * vz;
        return Z2 >= z1 && Z1 <= z2;
    }
}

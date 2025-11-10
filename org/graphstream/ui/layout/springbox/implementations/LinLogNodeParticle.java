// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinLogNodeParticle.java

package org.graphstream.ui.layout.springbox.implementations;

import java.util.*;
import org.graphstream.ui.geom.Vector3;
import org.graphstream.ui.layout.springbox.*;
import org.miv.pherd.ParticleBox;
import org.miv.pherd.geom.Point3;
import org.miv.pherd.ntree.*;

// Referenced classes of package org.graphstream.ui.layout.springbox.implementations:
//            LinLog

public class LinLogNodeParticle extends NodeParticle
{

    public LinLogNodeParticle(LinLog box, String id)
    {
        this(box, id, box.getRandom().nextDouble() * 2D * box.k - box.k, box.getRandom().nextDouble() * 2D * box.k - box.k, box.is3D() ? box.getRandom().nextDouble() * 2D * box.k - box.k : 0.0D);
        this.box = box;
    }

    public LinLogNodeParticle(LinLog box, String id, double x, double y, double z)
    {
        super(box, id, x, y, z);
    }

    protected void repulsionN2(Vector3 delta)
    {
        LinLog box = (LinLog)this.box;
        boolean is3D = box.is3D();
        ParticleBox nodes = box.getSpatialIndex();
        Energies energies = box.getEnergies();
        Iterator i = nodes.getParticleIdIterator();
        int deg = neighbours.size();
        do
        {
            if(!i.hasNext())
                break;
            LinLogNodeParticle node = (LinLogNodeParticle)nodes.getParticle(i.next());
            if(node != this)
            {
                delta.set(node.pos.x - pos.x, node.pos.y - pos.y, is3D ? node.pos.z - pos.z : 0.0D);
                double len = delta.length();
                if(len > 0.0D)
                {
                    double degFactor = box.edgeBased ? deg * node.neighbours.size() : 1.0D;
                    double factor = 1.0D;
                    double r = box.r;
                    factor = -degFactor * Math.pow(len, r - 2D) * node.weight * weight * box.rFactor;
                    if(factor < -box.maxR)
                        factor = -box.maxR;
                    energies.accumulateEnergy(factor);
                    delta.scalarMult(factor);
                    disp.add(delta);
                    repE += factor;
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
        LinLog box = (LinLog)this.box;
        boolean is3D = box.is3D();
        Energies energies = box.getEnergies();
        int deg = neighbours.size();
        if(intersection(cell))
        {
            if(cell.isLeaf())
            {
                Iterator i = cell.getParticles();
                do
                {
                    if(!i.hasNext())
                        break;
                    LinLogNodeParticle node = (LinLogNodeParticle)i.next();
                    if(node != this)
                    {
                        delta.set(node.pos.x - pos.x, node.pos.y - pos.y, is3D ? node.pos.z - pos.z : 0.0D);
                        double len = delta.length();
                        if(len > 0.0D)
                        {
                            double degFactor = box.edgeBased ? deg * node.neighbours.size() : 1.0D;
                            double factor = 1.0D;
                            double r = box.r;
                            factor = -degFactor * Math.pow(len, r - 2D) * node.weight * weight * box.rFactor;
                            if(factor < -box.maxR)
                                factor = -box.maxR;
                            energies.accumulateEnergy(factor);
                            delta.scalarMult(factor);
                            disp.add(delta);
                            repE += factor;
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
                double len = delta.length();
                if(len > 0.0D)
                {
                    double degFactor = box.edgeBased ? (double)deg * bary.degree : 1.0D;
                    double factor = 1.0D;
                    double r = box.r;
                    factor = -degFactor * Math.pow(len, r - 2D) * bary.weight * weight * box.rFactor;
                    if(factor < -box.maxR)
                        factor = -box.maxR;
                    energies.accumulateEnergy(factor);
                    delta.scalarMult(factor);
                    disp.add(delta);
                    repE += factor;
                }
            }
        }
    }

    protected void attraction(Vector3 delta)
    {
        LinLog box = (LinLog)this.box;
        boolean is3D = box.is3D();
        Energies energies = box.getEnergies();
        Iterator i$ = neighbours.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            EdgeSpring edge = (EdgeSpring)i$.next();
            if(!edge.ignored)
            {
                LinLogNodeParticle other = (LinLogNodeParticle)edge.getOpposite(this);
                delta.set(other.pos.x - pos.x, other.pos.y - pos.y, is3D ? other.pos.z - pos.z : 0.0D);
                double len = delta.length();
                if(len > 0.0D)
                {
                    double factor = 1.0D;
                    double a = box.a;
                    factor = Math.pow(len, a - 2D) * edge.weight * box.aFactor;
                    energies.accumulateEnergy(factor);
                    delta.scalarMult(factor);
                    disp.add(delta);
                    attE += factor;
                }
            }
        } while(true);
    }

    protected void gravity(Vector3 vector3)
    {
    }

    protected boolean intersection(Cell cell)
    {
        LinLog box = (LinLog)this.box;
        double k = box.k;
        double vz = box.getViewZone();
        double x1 = cell.getSpace().getLoAnchor().x;
        double y1 = cell.getSpace().getLoAnchor().y;
        double z1 = cell.getSpace().getLoAnchor().z;
        double x2 = cell.getSpace().getHiAnchor().x;
        double y2 = cell.getSpace().getHiAnchor().y;
        double z2 = cell.getSpace().getHiAnchor().z;
        double X1 = pos.x - k * vz;
        double Y1 = pos.y - k * vz;
        double Z1 = pos.z - k * vz;
        double X2 = pos.x + k * vz;
        double Y2 = pos.y + k * vz;
        double Z2 = pos.z + k * vz;
        if(X2 < x1 || X1 > x2)
            return false;
        if(Y2 < y1 || Y1 > y2)
            return false;
        return Z2 >= z1 && Z1 <= z2;
    }
}

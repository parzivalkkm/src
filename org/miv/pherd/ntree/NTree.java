// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NTree.java

package org.miv.pherd.ntree;

import java.util.ArrayList;
import org.miv.pherd.Particle;
import org.miv.pherd.ParticleBox;
import org.miv.pherd.geom.Point3;

// Referenced classes of package org.miv.pherd.ntree:
//            OctreeCellSpace, Anchor, Cell, CellSpace, 
//            CellData, NTreeListener

public class NTree
{
    public static final class OutOfUniverseMode extends Enum
    {

        public static OutOfUniverseMode[] values()
        {
            return (OutOfUniverseMode[])$VALUES.clone();
        }

        public static OutOfUniverseMode valueOf(String name)
        {
            return (OutOfUniverseMode)Enum.valueOf(org/miv/pherd/ntree/NTree$OutOfUniverseMode, name);
        }

        public static final OutOfUniverseMode DELETE;
        public static final OutOfUniverseMode RESIZE;
        private static final OutOfUniverseMode $VALUES[];

        static 
        {
            DELETE = new OutOfUniverseMode("DELETE", 0);
            RESIZE = new OutOfUniverseMode("RESIZE", 1);
            $VALUES = (new OutOfUniverseMode[] {
                DELETE, RESIZE
            });
        }

        private OutOfUniverseMode(String s, int i)
        {
            super(s, i);
        }
    }


    public NTree(int pmax, CellData data, ParticleBox pbox)
    {
        this(pmax, ((CellSpace) (new OctreeCellSpace(new Anchor(-1D, -1D, -1D), new Anchor(1.0D, 1.0D, 1.0D)))), data, pbox);
    }

    public NTree(int pmax, CellSpace space, CellData data, ParticleBox pbox)
    {
        this.pmax = 10;
        depthmax = 100;
        listeners = new ArrayList();
        oum = OutOfUniverseMode.RESIZE;
        needResize = false;
        min = new Point3();
        max = new Point3();
        this.pmax = pmax;
        this.pbox = pbox;
        laMama = new Cell(this, space, "laMama", data);
        min.copy(space.lo);
        max.copy(space.hi);
    }

    public Cell getRootCell()
    {
        return laMama;
    }

    public int getMaxParticlePerCell()
    {
        return pmax;
    }

    public int getMaxDepth()
    {
        return depthmax;
    }

    public ArrayList getListeners()
    {
        return listeners;
    }

    public OutOfUniverseMode getOutOfUniverseMode()
    {
        return oum;
    }

    public Point3 getLowestPoint()
    {
        return min;
    }

    public Point3 getHighestPoint()
    {
        return max;
    }

    public void setDepthMax(int max)
    {
        if(!$assertionsDisabled && max <= 0)
        {
            throw new AssertionError("invalid max depth");
        } else
        {
            depthmax = max;
            laMama.recompute();
            return;
        }
    }

    public void addListener(NTreeListener listener)
    {
        listeners.add(listener);
        describeTheCurrentState(listener);
    }

    public void removeListener(NTreeListener listener)
    {
        int n = listeners.indexOf(listener);
        if(n >= 0)
            listeners.remove(n);
    }

    protected void describeTheCurrentState(NTreeListener listener)
    {
        laMama.describe(listener);
    }

    public void removeParticle(Particle particle)
    {
        Cell cell = particle.getCell();
        if(cell != null)
            cell.removeParticle(particle.getId());
    }

    public void addParticle(Particle particle)
    {
        if(!laMama.contains(particle))
        {
            handleOutParticle(particle);
            checkDivisions();
            if(!$assertionsDisabled && !laMama.contains(particle))
                throw new AssertionError();
        }
        laMama.addParticle(particle);
    }

    public void checkDivisions()
    {
        if(needResize)
        {
            CellSpace space = laMama.getSpace();
            double dbMinX = space.lo.x - Math.abs(space.lo.x);
            double dbMinY = space.lo.y - Math.abs(space.lo.y);
            double dbMinZ = space.lo.z - Math.abs(space.lo.z);
            double dbMaxX = space.hi.x + Math.abs(space.hi.x);
            double dbMaxY = space.hi.y + Math.abs(space.hi.y);
            double dbMaxZ = space.hi.z + Math.abs(space.hi.z);
            if(min.x > dbMinX)
                min.x = dbMinX;
            if(min.y > dbMinY)
                min.y = dbMinY;
            if(min.z > dbMinZ)
                min.z = dbMinZ;
            if(max.x < dbMaxX)
                max.x = dbMaxX;
            if(max.y < dbMaxY)
                max.y = dbMaxY;
            if(max.z < dbMaxZ)
                max.z = dbMaxZ;
            double dx = (max.x - min.x) * 0.0010000000474974513D;
            double dy = (max.y - min.y) * 0.0010000000474974513D;
            double dz = (max.z - min.z) * 0.0010000000474974513D;
            max.x += dx;
            min.x -= dx;
            max.y += dy;
            min.y -= dy;
            max.z += dz;
            min.z -= dz;
            laMama.resize(min, max);
            needResize = false;
        } else
        {
            laMama.recompute();
        }
        if(!$assertionsDisabled && !isValid())
            throw new AssertionError();
        else
            return;
    }

    public String generateCellIdentifier(Cell parent, int index)
    {
        StringBuilder sb = new StringBuilder();
        sb.append("C[");
        sb.append(index);
        sb.append("/");
        sb.append(parent.index);
        for(parent = parent.getParent(); parent != null; parent = parent.getParent())
        {
            sb.append("/");
            sb.append(parent.index);
        }

        sb.append("]");
        return sb.toString();
    }

    public void setOutOfUniverseMode(OutOfUniverseMode mode)
    {
        oum = mode;
    }

    protected void handleOutParticle(Particle particle)
    {
        static class _cls1
        {

            static final int $SwitchMap$org$miv$pherd$ntree$NTree$OutOfUniverseMode[];

            static 
            {
                $SwitchMap$org$miv$pherd$ntree$NTree$OutOfUniverseMode = new int[OutOfUniverseMode.values().length];
                try
                {
                    $SwitchMap$org$miv$pherd$ntree$NTree$OutOfUniverseMode[OutOfUniverseMode.DELETE.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$miv$pherd$ntree$NTree$OutOfUniverseMode[OutOfUniverseMode.RESIZE.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.miv.pherd.ntree.NTree.OutOfUniverseMode[oum.ordinal()])
        {
        case 1: // '\001'
            delete(particle);
            break;

        case 2: // '\002'
            resize(particle);
            break;

        default:
            if(!$assertionsDisabled)
                throw new AssertionError("unknown OutOfUniverseMode");
            break;
        }
    }

    protected void delete(Particle particle)
    {
        particle.suicide();
    }

    protected void resize(Particle particle)
    {
        Point3 p = particle.getPosition();
        needResize = true;
        if(p.x > max.x)
            max.x = p.x;
        else
        if(p.x < min.x)
            min.x = p.x;
        if(p.y > max.y)
            max.y = p.y;
        else
        if(p.y < min.y)
            min.y = p.y;
        if(p.z > max.z)
            max.z = p.z;
        else
        if(p.z < min.z)
            min.z = p.z;
    }

    protected boolean isValid()
    {
        return laMama.isValid();
    }

    protected ParticleBox pbox;
    protected Cell laMama;
    protected int pmax;
    protected int depthmax;
    protected ArrayList listeners;
    protected OutOfUniverseMode oum;
    protected boolean needResize;
    protected Point3 min;
    protected Point3 max;
    static final boolean $assertionsDisabled = !org/miv/pherd/ntree/NTree.desiredAssertionStatus();

}

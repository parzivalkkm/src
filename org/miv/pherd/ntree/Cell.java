// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Cell.java

package org.miv.pherd.ntree;

import java.util.*;
import org.miv.pherd.Particle;
import org.miv.pherd.ParticleBox;
import org.miv.pherd.geom.Point3;

// Referenced classes of package org.miv.pherd.ntree:
//            NTreeListener, CellData, NTree, CellSpace

public class Cell
{

    public Cell(NTree tree, CellSpace space, String id, CellData data)
    {
        particles = new HashMap();
        this.id = id;
        this.tree = tree;
        depth = 0;
        this.space = space;
        this.data = data;
        if(data != null)
            data.setCell(this);
        NTreeListener listener;
        for(Iterator i$ = tree.listeners.iterator(); i$.hasNext(); listener.cellAdded(id, "", space.lo, space.hi, depth, index))
            listener = (NTreeListener)i$.next();

    }

    protected Cell(Cell parent, int index, CellSpace space, CellData data)
    {
        particles = new HashMap();
        tree = parent.tree;
        id = tree.generateCellIdentifier(parent, index);
        this.parent = parent;
        depth = parent.depth + 1;
        this.index = index;
        this.space = space;
        this.data = data;
        if(data != null)
            data.setCell(this);
        NTreeListener listener;
        for(Iterator i$ = tree.listeners.iterator(); i$.hasNext(); listener.cellAdded(id, parent.id, space.lo, space.hi, depth, index))
            listener = (NTreeListener)i$.next();

    }

    public NTree getTree()
    {
        return tree;
    }

    public String getId()
    {
        return id;
    }

    public boolean isLeaf()
    {
        return sub == null;
    }

    public boolean isRoot()
    {
        return parent == null;
    }

    public int getPopulation()
    {
        return population;
    }

    public Cell getParent()
    {
        return parent;
    }

    public Cell getSub(int i)
    {
        if(sub != null)
            return sub[i];
        else
            return null;
    }

    public int getDepth()
    {
        return depth;
    }

    public int getIndex()
    {
        return index;
    }

    public CellSpace getSpace()
    {
        return space;
    }

    public CellData getData()
    {
        return data;
    }

    public Iterator getParticles()
    {
        if(isLeaf())
            return particles.values().iterator();
        else
            return null;
    }

    public boolean contains(Particle particle)
    {
        return space.contains(particle);
    }

    public boolean contains(double x, double y, double z)
    {
        return space.contains(x, y, z);
    }

    public boolean hasParticle(Particle particle)
    {
        return particles.get(particle.getId()) != null;
    }

    public void addParticle(Particle particle)
    {
        population++;
        if(!isLeaf())
        {
            int k = 0;
            for(int i = 0; i < sub.length; i++)
            {
                if(!sub[i].contains(particle))
                    continue;
                if(k == 0)
                    sub[i].addParticle(particle);
                k++;
            }

            if(!$assertionsDisabled && k != 1)
                throw new AssertionError((new StringBuilder()).append("no subcell or too many subcells (").append(k).append(") found to add particle ").append(particle.getId()).toString());
        } else
        {
            Particle old = (Particle)particles.put(particle.getId(), particle);
            particle.setCell(this);
            if(!$assertionsDisabled && old != null)
                throw new AssertionError((new StringBuilder()).append("Particle ID ").append(particle.getId()).append(" added in the cell already exists.").toString());
            if(!$assertionsDisabled && population != particles.size())
                throw new AssertionError((new StringBuilder()).append("Discepancy in population count of ").append(id).append(" ? (population=").append(population).append(" p.size=").append(particles.size()).append(")").toString());
        }
    }

    public void removeParticle(Object id)
    {
        population--;
        if(isLeaf())
        {
            Particle p = (Particle)particles.remove(id);
            if(!$assertionsDisabled && p == null)
                throw new AssertionError((new StringBuilder()).append("particle ").append(id).append(" wrongly removed?").toString());
            if(!$assertionsDisabled && population != particles.size())
                throw new AssertionError((new StringBuilder()).append("discrepancy between the population ").append(population).append(" and set of particles ").append(particles.size()).toString());
            p.setCell(null);
        }
        if(!isRoot())
            parent.removeParticle(this.id);
    }

    public void particleMoved(Particle particle)
    {
        if(!$assertionsDisabled && !isLeaf())
            throw new AssertionError((new StringBuilder()).append("particle moved event in non-leaf cell ").append(id).append(" ?").toString());
        if(!contains(particle))
            if(tree.laMama.contains(particle))
            {
                removeParticle(particle.getId());
                tree.laMama.addParticle(particle);
            } else
            {
                tree.handleOutParticle(particle);
            }
    }

    public void recompute()
    {
        if(isLeaf())
        {
            if(!$assertionsDisabled && population != particles.size())
                throw new AssertionError((new StringBuilder()).append("Discepancy in population count of ").append(id).append(" ? (population=").append(population).append(" p.size=").append(particles.size()).append(")").toString());
            if(depth < tree.depthmax && population > tree.pmax)
            {
                mitosis();
                Cell arr$[] = sub;
                int len$ = arr$.length;
                for(int i$ = 0; i$ < len$; i$++)
                {
                    Cell cell = arr$[i$];
                    cell.recompute();
                }

            }
        } else
        {
            int hasLeafs = 0;
            int divs = space.getDivisions();
            Cell arr$[] = sub;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                Cell cell = arr$[i$];
                cell.recompute();
                hasLeafs += cell.isLeaf() ? 1 : 0;
            }

            if(hasLeafs == divs && population <= tree.pmax)
                fusion();
        }
        if(data != null)
            data.recompute();
    }

    protected void mitosis()
    {
        if(!$assertionsDisabled && sub != null)
            throw new AssertionError("sub should be null here");
        if(!$assertionsDisabled && particles.size() <= tree.pmax)
            throw new AssertionError("no subdivision needed ?");
        int div = space.getDivisions();
        sub = new Cell[div];
label0:
        for(int i = 0; i < div; i++)
        {
            sub[i] = new Cell(this, i, space.newSubCellSpace(i), data == null ? null : data.newCellData());
            Iterator k = particles.values().iterator();
            do
            {
                if(!k.hasNext())
                    continue label0;
                Particle p = (Particle)k.next();
                if(sub[i].contains(p))
                {
                    k.remove();
                    sub[i].addParticle(p);
                }
            } while(true);
        }

        if(!$assertionsDisabled && particles.size() != 0)
            throw new AssertionError((new StringBuilder()).append("there are ").append(particles.size()).append(" unclassified particles after mitosis ?").toString());
        else
            return;
    }

    protected void fusion()
    {
        if(!$assertionsDisabled && particles.size() != 0)
            throw new AssertionError();
        Cell arr$[] = sub;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Cell cell = arr$[i$];
            if(!$assertionsDisabled && !cell.isLeaf())
                throw new AssertionError("Fusion of non leaf-subcells !!");
            particles.putAll(cell.particles);
            NTreeListener listener;
            for(Iterator i$ = tree.listeners.iterator(); i$.hasNext(); listener.cellRemoved(cell.id))
                listener = (NTreeListener)i$.next();

        }

        sub = null;
        Particle particle;
        for(Iterator i$ = particles.values().iterator(); i$.hasNext(); particle.setCell(this))
            particle = (Particle)i$.next();

    }

    protected void describe(NTreeListener listener)
    {
        String parentId = "";
        if(parent != null)
            parentId = parent.id;
        listener.cellAdded(id, parentId, space.lo, space.hi, depth, index);
        if(sub != null)
        {
            Cell arr$[] = sub;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                Cell cell = arr$[i$];
                cell.describe(listener);
            }

        }
    }

    protected void resize(Point3 min, Point3 max)
    {
        if(parent != null)
            throw new RuntimeException("can only resize the root cell");
        ArrayList particles = new ArrayList();
        Iterator k = tree.pbox.getParticleIdIterator();
        int oldPop = population;
        Object id;
        for(; k.hasNext(); particles.add(tree.pbox.getParticle(id)))
            id = k.next();

        tree.pbox.removeAllParticles();
        if(!$assertionsDisabled && population != 0)
            throw new AssertionError((new StringBuilder()).append("after removal of all particles the root cell still contains ").append(population).append(" particles...").toString());
        if(!$assertionsDisabled && this.particles.size() != 0)
            throw new AssertionError((new StringBuilder()).append("after removal of all particles the root cell still contains ").append(this.particles.size()).append(" particles...").toString());
        recompute();
        NTreeListener listener;
        for(Iterator i$ = tree.listeners.iterator(); i$.hasNext(); listener.cellRemoved(this.id))
            listener = (NTreeListener)i$.next();

        if(!$assertionsDisabled && !isLeaf())
            throw new AssertionError("after particles removal the mama cell should be root and leaf");
        space.resize(min, max);
        NTreeListener listener;
        for(Iterator i$ = tree.listeners.iterator(); i$.hasNext(); listener.cellAdded(this.id, "", space.lo, space.hi, depth, index))
            listener = (NTreeListener)i$.next();

        Particle particle;
        for(Iterator i$ = particles.iterator(); i$.hasNext(); tree.pbox.addParticle(particle))
            particle = (Particle)i$.next();

        recompute();
        if(!$assertionsDisabled && population != tree.pbox.getParticleCount())
            throw new AssertionError("discrepancy when resinserting particles during mama resize");
        if(!$assertionsDisabled && population != oldPop)
            throw new AssertionError((new StringBuilder()).append("after resize new population size != old (").append(population).append(" != ").append(oldPop).append(")").toString());
        else
            return;
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("[Cell ");
        sb.append(id);
        sb.append(" depth=");
        sb.append(depth);
        sb.append(" pop=");
        sb.append(population);
        if(isLeaf())
            sb.append(" L");
        if(isRoot())
            sb.append(" R");
        sb.append("]");
        return sb.toString();
    }

    public boolean isValid()
    {
        int div = space.getDivisions();
        int pop = 0;
        if(!isLeaf())
        {
            if(div != sub.length)
                return false;
            for(int i = 0; i < div; i++)
            {
                if(!sub[i].isValid())
                    return false;
                pop += sub[i].getPopulation();
                if(sub[i].depth != depth + 1)
                    return false;
            }

            if(pop != getPopulation())
                return false;
        }
        return true;
    }

    protected String id;
    protected NTree tree;
    protected int depth;
    protected int index;
    protected Cell parent;
    protected Cell sub[];
    protected CellSpace space;
    protected CellData data;
    protected HashMap particles;
    protected int population;
    static final boolean $assertionsDisabled = !org/miv/pherd/ntree/Cell.desiredAssertionStatus();

}

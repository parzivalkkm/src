// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Particle.java

package org.miv.pherd;

import java.util.*;
import org.miv.pherd.geom.Point3;
import org.miv.pherd.ntree.Cell;
import org.miv.pherd.ntree.CellData;

// Referenced classes of package org.miv.pherd:
//            ParticleBoxListener, ParticleBox

public abstract class Particle
{

    public Particle(Object id, double x, double y, double z)
    {
        nextPos = new Point3();
        weight = 1.0D;
        box = null;
        this.id = id;
        initPos(x, y, z);
    }

    public Particle(Object id)
    {
        nextPos = new Point3();
        weight = 1.0D;
        box = null;
        this.id = id;
        initPos(0.0D, 0.0D, 0.0D);
    }

    protected void initPos(double x, double y, double z)
    {
        pos = new Point3(x, y, z);
        nextPos.copy(pos);
    }

    public Object getId()
    {
        return id;
    }

    public Point3 getPosition()
    {
        return pos;
    }

    public Cell getCell()
    {
        return cell;
    }

    public boolean closeTo(Particle other)
    {
        return closeTo(other, 0.0010000000474974513D);
    }

    public boolean closeTo(Particle other, double delta)
    {
        double d = pos.distance(other.pos);
        return d <= delta;
    }

    public double getWeight()
    {
        return weight;
    }

    public Object getAttribute(String attribute)
    {
        if(attributes != null)
            return attributes.get(attribute);
        else
            return null;
    }

    public Iterator getAttributeKeyIterator()
    {
        if(attributes != null)
            return attributes.keySet().iterator();
        else
            return null;
    }

    public void setCell(Cell responsible)
    {
        cell = responsible;
    }

    public void setWeight(double newWeight)
    {
        weight = newWeight;
        if(cell != null)
            cell.getData().recompute();
    }

    public transient void setAttribute(String attribute, Object values[])
    {
        Object v;
        if(values == null || values.length == 0)
            v = Boolean.valueOf(true);
        else
        if(values.length == 1)
            v = values[0];
        else
            v = ((Object) (values));
        if(attributes == null)
            attributes = new HashMap();
        attributes.put(attribute, v);
        if(box != null && box.listeners != null)
        {
            ParticleBoxListener listener;
            for(Iterator i$ = box.listeners.iterator(); i$.hasNext(); listener.particleAttributeChanged(id, attribute, v, false))
                listener = (ParticleBoxListener)i$.next();

        }
    }

    public void removeAttribute(String attribute)
    {
        if(attributes != null)
        {
            attributes.remove(attribute);
            if(box != null && box.listeners != null)
            {
                ParticleBoxListener listener;
                for(Iterator i$ = box.listeners.iterator(); i$.hasNext(); listener.particleAttributeChanged(id, attribute, null, true))
                    listener = (ParticleBoxListener)i$.next();

            }
        }
    }

    public abstract void move(int i);

    public abstract void inserted();

    public abstract void removed();

    public void nextStep(int time)
    {
        if(moved)
        {
            pos.copy(nextPos);
            if(!$assertionsDisabled && cell == null)
                throw new AssertionError("No responsible cell ?");
            cell.particleMoved(this);
            ParticleBoxListener listener;
            for(Iterator i$ = box.listeners.iterator(); i$.hasNext(); listener.particleMoved(id, pos.x, pos.y, pos.z))
                listener = (ParticleBoxListener)i$.next();

            moved = false;
        }
    }

    protected void setBox(ParticleBox box)
    {
        if(!$assertionsDisabled && (box != null || this.box == null) && (box == null || this.box != null))
        {
            throw new AssertionError("Particle in two boxes at a time ?");
        } else
        {
            this.box = box;
            return;
        }
    }

    public void suicide()
    {
        if(box != null)
            box.removeParticle(id);
    }

    protected Object id;
    protected Point3 pos;
    protected Point3 nextPos;
    protected double weight;
    protected Cell cell;
    protected ParticleBox box;
    protected HashMap attributes;
    protected boolean moved;
    static final boolean $assertionsDisabled = !org/miv/pherd/Particle.desiredAssertionStatus();

}

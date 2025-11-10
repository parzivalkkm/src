// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParticleBox.java

package org.miv.pherd;

import java.util.*;
import org.miv.pherd.geom.Point3;
import org.miv.pherd.ntree.Cell;
import org.miv.pherd.ntree.CellData;
import org.miv.pherd.ntree.CellSpace;
import org.miv.pherd.ntree.NTree;

// Referenced classes of package org.miv.pherd:
//            Particle, IdAlreadyInUseException, ParticleBoxListener

public class ParticleBox
{

    public ParticleBox(int pmax, CellSpace universe, CellData rootData)
    {
        particles = new HashMap();
        listeners = new ArrayList();
        time = 0;
        tree = new NTree(pmax, universe, rootData, this);
    }

    public Particle getParticle(Object id)
    {
        return (Particle)particles.get(id);
    }

    public NTree getNTree()
    {
        return tree;
    }

    public int getParticleCount()
    {
        return particles.size();
    }

    public Iterator getParticleIdIterator()
    {
        return particles.keySet().iterator();
    }

    public void addParticle(Particle particle)
        throws IdAlreadyInUseException
    {
        tree.addParticle(particle);
        Particle p = (Particle)particles.put(particle.getId(), particle);
        if(p != null && p != particle)
            throw new IdAlreadyInUseException((new StringBuilder()).append("a particle with the same identifier already exists (").append(particle.getId()).append(")").toString());
        particle.setBox(this);
        ParticleBoxListener listener;
        for(Iterator i$ = listeners.iterator(); i$.hasNext(); listener.particleAdded(particle.getId(), particle.pos.x, particle.pos.y, particle.pos.z))
            listener = (ParticleBoxListener)i$.next();

        particle.inserted();
    }

    public Particle removeParticle(Object id)
    {
        Particle particle = (Particle)particles.remove(id);
        if(particle != null)
        {
            particle.removed();
            ParticleBoxListener listener;
            for(Iterator i$ = listeners.iterator(); i$.hasNext(); listener.particleRemoved(particle.getId()))
                listener = (ParticleBoxListener)i$.next();

            tree.removeParticle(particle);
            particle.setBox(null);
        }
        return particle;
    }

    public void removeAllParticles()
    {
        Particle particle;
        for(Iterator i$ = particles.values().iterator(); i$.hasNext(); particle.setBox(null))
        {
            particle = (Particle)i$.next();
            ParticleBoxListener listener;
            for(Iterator i$ = listeners.iterator(); i$.hasNext(); listener.particleRemoved(particle.getId()))
                listener = (ParticleBoxListener)i$.next();

            Cell cell = particle.getCell();
            tree.removeParticle(particle);
            if(!$assertionsDisabled && cell == null)
                throw new AssertionError((new StringBuilder()).append("removing a particle (").append(particle.getId()).append(") that is not in the tree, it has no cell").toString());
            if(!$assertionsDisabled && cell.hasParticle(particle))
                throw new AssertionError("the cell from which the particle was removed still contains the particle");
        }

        particles.clear();
        if(!$assertionsDisabled && tree.getRootCell().getPopulation() != 0)
            throw new AssertionError((new StringBuilder()).append("after remove all particles, the mama cell strill contains ").append(tree.getRootCell().getPopulation()).append(" particles").toString());
        else
            return;
    }

    public void step()
    {
        Particle particle;
        for(Iterator i$ = particles.values().iterator(); i$.hasNext(); particle.move(time))
            particle = (Particle)i$.next();

        Particle particle;
        for(Iterator i$ = particles.values().iterator(); i$.hasNext(); particle.nextStep(time))
            particle = (Particle)i$.next();

        tree.checkDivisions();
        ParticleBoxListener listener;
        for(Iterator i$ = listeners.iterator(); i$.hasNext(); listener.stepFinished(time))
            listener = (ParticleBoxListener)i$.next();

        time++;
    }

    public void addParticleBoxListener(ParticleBoxListener listener)
    {
        listeners.add(listener);
    }

    public void removeParticleBoxListener(ParticleBoxListener listener)
    {
        int i = listeners.indexOf(listener);
        if(i >= 0)
            listeners.remove(i);
    }

    protected HashMap particles;
    protected NTree tree;
    protected ArrayList listeners;
    protected int time;
    static final boolean $assertionsDisabled = !org/miv/pherd/ParticleBox.desiredAssertionStatus();

}

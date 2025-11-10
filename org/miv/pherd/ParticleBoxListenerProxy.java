// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParticleBoxListenerProxy.java

package org.miv.pherd;

import java.util.ArrayList;
import java.util.Iterator;
import org.miv.mbox.MBoxListener;
import org.miv.mbox.MBoxStandalone;
import org.miv.pherd.geom.Point3;

// Referenced classes of package org.miv.pherd:
//            ParticleBoxListener, ParticleBox, Particle

public class ParticleBoxListenerProxy
    implements ParticleBoxListener, MBoxListener
{

    public ParticleBoxListenerProxy(ParticleBox box, boolean replay)
    {
        listeners = new ArrayList();
        events = new MBoxStandalone(this);
        connect(box, replay);
    }

    public void disconnect(ParticleBox box)
    {
        box.removeParticleBoxListener(this);
    }

    public void connect(ParticleBox box, boolean replay)
    {
        box.addParticleBoxListener(this);
        if(replay)
            replayBox(box);
    }

    protected void replayBox(ParticleBox box)
    {
        Iterator particles = box.getParticleIdIterator();
        do
        {
            if(!particles.hasNext())
                break;
            Particle p = box.getParticle(particles.next());
            Point3 P = p.getPosition();
            particleAdded(p.getId(), P.x, P.y, P.z);
            Iterator i = p.getAttributeKeyIterator();
            if(i != null)
                while(i.hasNext()) 
                {
                    String key = (String)i.next();
                    Object val = p.getAttribute(key);
                    particleAttributeChanged(p.getId(), key, val, false);
                }
        } while(true);
    }

    public void addParticleBoxListener(ParticleBoxListener listener)
    {
        listeners.add(listener);
    }

    public void removeParticleBoxListener(ParticleBoxListener listener)
    {
        int index = listeners.indexOf(listener);
        if(index >= 0)
            listeners.remove(index);
    }

    public void checkEvents()
    {
        events.processMessages();
    }

    public void processMessage(String from, Object data[])
    {
        if(data.length > 0)
            if(data[0].equals("PA"))
            {
                double x = ((Number)data[2]).doubleValue();
                double y = ((Number)data[3]).doubleValue();
                double z = ((Number)data[4]).doubleValue();
                ParticleBoxListener listener;
                for(Iterator i$ = listeners.iterator(); i$.hasNext(); listener.particleAdded(data[1], x, y, z))
                    listener = (ParticleBoxListener)i$.next();

            } else
            if(data[0].equals("PAC"))
            {
                String attribute = (String)data[2];
                boolean removed = ((Boolean)data[4]).booleanValue();
                ParticleBoxListener listener;
                for(Iterator i$ = listeners.iterator(); i$.hasNext(); listener.particleAttributeChanged(data[1], attribute, data[3], removed))
                    listener = (ParticleBoxListener)i$.next();

            } else
            if(data[0].equals("PM"))
            {
                double x = ((Number)data[2]).doubleValue();
                double y = ((Number)data[3]).doubleValue();
                double z = ((Number)data[4]).doubleValue();
                ParticleBoxListener listener;
                for(Iterator i$ = listeners.iterator(); i$.hasNext(); listener.particleMoved(data[1], x, y, z))
                    listener = (ParticleBoxListener)i$.next();

            } else
            if(data[0].equals("PR"))
            {
                ParticleBoxListener listener;
                for(Iterator i$ = listeners.iterator(); i$.hasNext(); listener.particleRemoved(data[1]))
                    listener = (ParticleBoxListener)i$.next();

            } else
            if(data[0].equals("SF"))
            {
                int time = ((Number)data[1]).intValue();
                ParticleBoxListener listener;
                for(Iterator i$ = listeners.iterator(); i$.hasNext(); listener.stepFinished(time))
                    listener = (ParticleBoxListener)i$.next();

            } else
            if(data.length > 0 && (data[0] instanceof String))
                throw new RuntimeException((new StringBuilder()).append("ParticleBoxListenerProxy: uncaught message from ").append(from).append(" : ").append(data[0]).append("[").append(data.length).append("]").toString());
            else
                throw new RuntimeException((new StringBuilder()).append("ParticleBoxListenerProxy: uncaught message from ").append(from).append(" : [").append(data.length).append("]").toString());
    }

    public void particleAdded(Object id, double x, double y, double z)
    {
        events.post("me", new Object[] {
            "PA", id, Double.valueOf(x), Double.valueOf(y), Double.valueOf(z)
        });
    }

    public void particleAttributeChanged(Object id, String attribute, Object newValue, boolean removed)
    {
        events.post("me", new Object[] {
            "PAC", id, attribute, newValue, Boolean.valueOf(removed)
        });
    }

    public void particleMoved(Object id, double x, double y, double z)
    {
        events.post("me", new Object[] {
            "PM", id, Double.valueOf(x), Double.valueOf(y), Double.valueOf(z)
        });
    }

    public void particleRemoved(Object id)
    {
        events.post("me", new Object[] {
            "PR", id
        });
    }

    public void stepFinished(int time)
    {
        events.post("me", new Object[] {
            "SF", Integer.valueOf(time)
        });
    }

    protected MBoxStandalone events;
    protected ArrayList listeners;
}

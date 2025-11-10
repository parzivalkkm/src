// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParticleBoxRunner.java

package org.miv.pherd;

import org.miv.mbox.*;
import org.miv.pherd.ntree.Anchor;
import org.miv.pherd.ntree.CellData;
import org.miv.pherd.ntree.CellSpace;
import org.miv.pherd.ntree.NTreeListener;

// Referenced classes of package org.miv.pherd:
//            ParticleBox, ParticleFactory, ParticleBoxListener

/**
 * @deprecated Class ParticleBoxRunner is deprecated
 */

public class ParticleBoxRunner
    implements Runnable, MBoxListener
{
    public static class ParticleBoxListenerAdaptater
        implements ParticleBoxListener, NTreeListener
    {

        public void particleAdded(Object id, double x, double y, double z)
        {
            try
            {
                outbox.post(from, new Object[] {
                    OutputProtocol.PARTICLE_ADDED, id, Double.valueOf(x), Double.valueOf(y), Double.valueOf(z)
                });
            }
            catch(CannotPostException e)
            {
                e.printStackTrace();
            }
        }

        public void particleMoved(Object id, double x, double y, double z)
        {
            try
            {
                outbox.post(from, new Object[] {
                    OutputProtocol.PARTICLE_MOVED, id, Double.valueOf(x), Double.valueOf(y), Double.valueOf(z)
                });
            }
            catch(CannotPostException e)
            {
                e.printStackTrace();
            }
        }

        public void particleRemoved(Object id)
        {
            try
            {
                outbox.post(from, new Object[] {
                    OutputProtocol.PARTICLE_REMOVED, id
                });
            }
            catch(CannotPostException e)
            {
                e.printStackTrace();
            }
        }

        public void particleAttributeChanged(Object id, String attribute, Object newValue, boolean removed)
        {
            try
            {
                outbox.post(from, new Object[] {
                    OutputProtocol.PARTICLE_ATTRIBUTE_CHANGED, id, attribute, newValue, Boolean.valueOf(removed)
                });
            }
            catch(CannotPostException e)
            {
                e.printStackTrace();
            }
        }

        public void stepFinished(int time)
        {
            try
            {
                outbox.post(from, new Object[] {
                    OutputProtocol.STEP_FINISHED, Integer.valueOf(time)
                });
            }
            catch(CannotPostException e)
            {
                e.printStackTrace();
            }
        }

        public void cellAdded(Object id, Object parentId, Anchor lo, Anchor hi, int depth, int index)
        {
            try
            {
                outbox.post(from, new Object[] {
                    OutputProtocol.CELL_ADDED, id, parentId, lo, hi, Integer.valueOf(depth), Integer.valueOf(index)
                });
            }
            catch(CannotPostException e)
            {
                e.printStackTrace();
            }
        }

        public void cellRemoved(Object id)
        {
            try
            {
                outbox.post(from, new Object[] {
                    OutputProtocol.CELL_REMOVED, id
                });
            }
            catch(CannotPostException e)
            {
                e.printStackTrace();
            }
        }

        public void cellData(Object id, String message, Object data)
        {
            try
            {
                outbox.post(from, new Object[] {
                    OutputProtocol.CELL_DATA, id, message, data
                });
            }
            catch(CannotPostException e)
            {
                e.printStackTrace();
            }
        }

        protected MBox outbox;
        protected String from;

        public ParticleBoxListenerAdaptater(MBox outbox, String from)
        {
            this.outbox = outbox;
            this.from = from;
        }
    }

    public static final class OutputProtocol extends Enum
    {

        public static OutputProtocol[] values()
        {
            return (OutputProtocol[])$VALUES.clone();
        }

        public static OutputProtocol valueOf(String name)
        {
            return (OutputProtocol)Enum.valueOf(org/miv/pherd/ParticleBoxRunner$OutputProtocol, name);
        }

        public static final OutputProtocol PARTICLE_ADDED;
        public static final OutputProtocol PARTICLE_REMOVED;
        public static final OutputProtocol PARTICLE_MOVED;
        public static final OutputProtocol PARTICLE_ATTRIBUTE_CHANGED;
        public static final OutputProtocol STEP_FINISHED;
        public static final OutputProtocol CELL_ADDED;
        public static final OutputProtocol CELL_REMOVED;
        public static final OutputProtocol CELL_DATA;
        private static final OutputProtocol $VALUES[];

        static 
        {
            PARTICLE_ADDED = new OutputProtocol("PARTICLE_ADDED", 0);
            PARTICLE_REMOVED = new OutputProtocol("PARTICLE_REMOVED", 1);
            PARTICLE_MOVED = new OutputProtocol("PARTICLE_MOVED", 2);
            PARTICLE_ATTRIBUTE_CHANGED = new OutputProtocol("PARTICLE_ATTRIBUTE_CHANGED", 3);
            STEP_FINISHED = new OutputProtocol("STEP_FINISHED", 4);
            CELL_ADDED = new OutputProtocol("CELL_ADDED", 5);
            CELL_REMOVED = new OutputProtocol("CELL_REMOVED", 6);
            CELL_DATA = new OutputProtocol("CELL_DATA", 7);
            $VALUES = (new OutputProtocol[] {
                PARTICLE_ADDED, PARTICLE_REMOVED, PARTICLE_MOVED, PARTICLE_ATTRIBUTE_CHANGED, STEP_FINISHED, CELL_ADDED, CELL_REMOVED, CELL_DATA
            });
        }

        private OutputProtocol(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class InputProtocol extends Enum
    {

        public static InputProtocol[] values()
        {
            return (InputProtocol[])$VALUES.clone();
        }

        public static InputProtocol valueOf(String name)
        {
            return (InputProtocol)Enum.valueOf(org/miv/pherd/ParticleBoxRunner$InputProtocol, name);
        }

        public static final InputProtocol ADD_PARTICLE;
        public static final InputProtocol DEL_PARTICLE;
        public static final InputProtocol EXIT;
        private static final InputProtocol $VALUES[];

        static 
        {
            ADD_PARTICLE = new InputProtocol("ADD_PARTICLE", 0);
            DEL_PARTICLE = new InputProtocol("DEL_PARTICLE", 1);
            EXIT = new InputProtocol("EXIT", 2);
            $VALUES = (new InputProtocol[] {
                ADD_PARTICLE, DEL_PARTICLE, EXIT
            });
        }

        private InputProtocol(String s, int i)
        {
            super(s, i);
        }
    }


    public ParticleBoxRunner(int pmax, CellSpace space, CellData rootData, ParticleFactory pfactory)
    {
        sleepMs = 1;
        loop = true;
        this.pfactory = pfactory;
        inbox = new MBoxStandalone(this);
        pbox = new ParticleBox(pmax, space, rootData);
    }

    public MBox getInbox()
    {
        return inbox;
    }

    public ParticleBox getParticleBox()
    {
        return pbox;
    }

    public void setPriority(int ms)
    {
        sleepMs = ms;
    }

    public void processMessage(String from, Object data[])
    {
        if(data.length > 0 && (data[0] instanceof InputProtocol))
        {
            if(data[0] == InputProtocol.ADD_PARTICLE && data.length == 5)
            {
                Object id = data[1];
                double x = ((Float)data[2]).floatValue();
                double y = ((Float)data[3]).floatValue();
                double z = ((Float)data[4]).floatValue();
                pbox.addParticle(pfactory.newParticle(id, x, y, z));
            } else
            if(data[0] == InputProtocol.DEL_PARTICLE && data.length == 2)
            {
                Object id = data[1];
                pbox.removeParticle(id);
            } else
            {
                throw new RuntimeException((new StringBuilder()).append("unknown input protocol ").append(data[0]).toString());
            }
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("unknown input protocol (len=").append(data.length).append(")").toString());
        }
    }

    public void start()
    {
        Thread t = new Thread(this);
        t.start();
    }

    public void run()
    {
        for(loop = true; loop;)
            step();

    }

    public void step()
    {
        inbox.processMessages();
        pbox.step();
        sleep(sleepMs);
    }

    protected void sleep(int ms)
    {
        try
        {
            Thread.sleep(ms);
        }
        catch(InterruptedException e) { }
    }

    protected ParticleBox pbox;
    protected MBoxStandalone inbox;
    protected int sleepMs;
    protected boolean loop;
    protected ParticleFactory pfactory;
}

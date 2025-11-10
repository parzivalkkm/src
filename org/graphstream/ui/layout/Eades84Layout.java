// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Eades84Layout.java

package org.graphstream.ui.layout;

import java.io.IOException;
import java.util.*;
import org.graphstream.algorithm.generator.BarabasiAlbertGenerator;
import org.graphstream.graph.implementations.DefaultGraph;
import org.graphstream.stream.PipeBase;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.geom.Vector3;

// Referenced classes of package org.graphstream.ui.layout:
//            Layout

public class Eades84Layout extends PipeBase
    implements Layout
{
    protected class EadesParticle
    {

        public void step()
        {
            Vector3 v = new Vector3();
            dir.fill(0.0D);
            sum.fill(0.0D);
            for(Iterator i$ = springs.values().iterator(); i$.hasNext(); sum.add(v))
            {
                Spring s = (Spring)i$.next();
                s.set(this, v);
            }

            Iterator it = particles.values().iterator();
            do
            {
                if(!it.hasNext())
                    break;
                EadesParticle p = (EadesParticle)it.next();
                if(!springs.containsKey(p) && p != this)
                {
                    double d = d(p);
                    double f = Double.isNaN(d) ? c3 : c3 / Math.sqrt(d);
                    v.set(Math.signum(getPosition().x - p.getPosition().x), Math.signum(getPosition().y - p.getPosition().y), Math.signum(getPosition().z - p.getPosition().z));
                    v.scalarMult(f);
                    sum.add(v);
                }
            } while(true);
            dir.add(sum);
            dir.scalarMult(c4);
            if(!$assertionsDisabled && (Double.isNaN(dir.data[0]) || Double.isNaN(dir.data[1])))
                throw new AssertionError();
            else
                return;
        }

        public double getEnergy()
        {
            return dir.length();
        }

        public void commit()
        {
            pos.x = pos.x + dir.data[0];
            pos.y = pos.y + dir.data[1];
            if(!$assertionsDisabled && (Double.isNaN(pos.x) || Double.isNaN(pos.y)))
                throw new AssertionError();
            if(is3D)
                pos.z = pos.z + dir.data[2];
            nodeMoved++;
        }

        protected double d(EadesParticle p)
        {
            return getPosition().distance(p.getPosition());
        }

        public Point3 getPosition()
        {
            return pos;
        }

        HashMap springs;
        Vector3 dir;
        Vector3 sum;
        Point3 pos;
        String id;
        static final boolean $assertionsDisabled = !org/graphstream/ui/layout/Eades84Layout.desiredAssertionStatus();
        final Eades84Layout this$0;


        public EadesParticle(String id)
        {
            this$0 = Eades84Layout.this;
            super();
            this.id = id;
            springs = new HashMap();
            dir = new Vector3();
            sum = new Vector3();
            pos = new Point3();
            pos.x = random.nextDouble() * (high.x - low.x) + low.x;
            pos.y = random.nextDouble() * (high.y - low.y) + low.y;
            if(is3D)
                pos.z = random.nextDouble() * (high.z - low.z) + low.z;
        }
    }

    protected class Spring
    {

        void computeForce()
        {
            double d = p1.d(p2);
            force = c1 * Math.log(d / c2);
        }

        void set(EadesParticle p, Vector3 v)
        {
            v.set(Math.signum(p2.getPosition().x - p1.getPosition().x), Math.signum(p2.getPosition().y - p1.getPosition().y), Math.signum(p2.getPosition().z - p1.getPosition().z));
            if(p == p2)
                v.scalarMult(-1D);
            v.scalarMult(force);
        }

        EadesParticle p1;
        EadesParticle p2;
        double force;
        final Eades84Layout this$0;

        Spring(EadesParticle p1, EadesParticle p2)
        {
            this$0 = Eades84Layout.this;
            super();
            this.p1 = p1;
            this.p2 = p2;
        }
    }


    public Eades84Layout()
    {
        nodeMoved = 0;
        stabilization = 0.0D;
        c1 = 2D;
        c2 = 1.0D;
        c3 = 2D;
        c4 = 0.5D;
        M = 100D;
        is3D = false;
        springs = new HashMap();
        particles = new HashMap();
        random = new Random();
        high = new Point3(1.0D, 1.0D, 1.0D);
        low = new Point3(-1D, -1D, -1D);
    }

    public String getLayoutAlgorithmName()
    {
        return "Eades1984";
    }

    public int getNodeMovedCount()
    {
        return nodeMoved;
    }

    public double getStabilization()
    {
        return stabilization;
    }

    public double getStabilizationLimit()
    {
        return M;
    }

    public void setStabilizationLimit(double l)
    {
        M = l;
    }

    public Point3 getLowPoint()
    {
        return low;
    }

    public Point3 getHiPoint()
    {
        return high;
    }

    public int getSteps()
    {
        return 0;
    }

    public long getLastStepTime()
    {
        return 0L;
    }

    public double getQuality()
    {
        return 0.0D;
    }

    public double getForce()
    {
        return 0.0D;
    }

    public void clear()
    {
    }

    public void setForce(double d)
    {
    }

    public void setQuality(double d)
    {
    }

    public void setSendNodeInfos(boolean flag)
    {
    }

    public void shake()
    {
    }

    public void moveNode(String s, double d, double d1, double d2)
    {
    }

    public void freezeNode(String s, boolean flag)
    {
    }

    public void compute()
    {
        nodeMoved = 0;
        Spring s;
        for(Iterator i$ = springs.values().iterator(); i$.hasNext(); s.computeForce())
            s = (Spring)i$.next();

        EadesParticle p;
        for(Iterator i$ = particles.values().iterator(); i$.hasNext(); p.step())
            p = (EadesParticle)i$.next();

        double miny;
        double minz;
        double minx = miny = minz = 1.7976931348623157E+308D;
        double maxy;
        double maxz;
        double maxx = maxy = maxz = 4.9406564584124654E-324D;
        for(Iterator i$ = particles.values().iterator(); i$.hasNext();)
        {
            EadesParticle p = (EadesParticle)i$.next();
            p.commit();
            if(p.getEnergy() > 0.0D)
                particleMoved(p.id, p.pos.x, p.pos.y, p.pos.z);
            minx = Math.min(minx, p.pos.x);
            miny = Math.min(miny, p.pos.y);
            minz = Math.min(minz, p.pos.z);
            maxx = Math.max(minx, p.pos.x);
            maxy = Math.max(miny, p.pos.y);
            maxz = Math.max(minz, p.pos.z);
        }

        high.x = maxx;
        high.y = maxy;
        high.z = maxz;
        low.x = minx;
        low.y = miny;
        low.z = minz;
        stabilization++;
    }

    public void nodeAdded(String sourceId, long timeId, String nodeId)
    {
        particles.put(nodeId, getNewParticle(nodeId));
        stabilization = 0.0D;
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        particles.remove(nodeId);
        stabilization = 0.0D;
    }

    public void edgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        EadesParticle p1 = (EadesParticle)particles.get(fromNodeId);
        EadesParticle p2 = (EadesParticle)particles.get(toNodeId);
        Spring spring = getNewSpring(p1, p2);
        springs.put(edgeId, spring);
        p1.springs.put(p2, spring);
        p2.springs.put(p1, spring);
        stabilization = 0.0D;
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
    {
        Spring s = (Spring)springs.remove(edgeId);
        if(s != null)
        {
            s.p1.springs.remove(s.p2);
            s.p2.springs.remove(s.p1);
            stabilization = 0.0D;
        }
    }

    public void inputPos(String filename)
        throws IOException
    {
        throw new RuntimeException("unhandle feature");
    }

    public void outputPos(String filename)
        throws IOException
    {
        throw new RuntimeException("unhandle feature");
    }

    public void particleMoved(Object id, double x, double y, double z)
    {
        Object xyz[] = new Object[3];
        xyz[0] = Double.valueOf(x);
        xyz[1] = Double.valueOf(y);
        xyz[2] = Double.valueOf(z);
        sendNodeAttributeChanged(getLayoutAlgorithmName(), (String)id, "xyz", ((Object) (xyz)), ((Object) (xyz)));
    }

    protected EadesParticle getNewParticle(String id)
    {
        return new EadesParticle(id);
    }

    protected Spring getNewSpring(EadesParticle p1, EadesParticle p2)
    {
        return new Spring(p1, p2);
    }

    public static transient void main(String args[])
    {
        DefaultGraph g = new DefaultGraph("g");
        BarabasiAlbertGenerator gen = new BarabasiAlbertGenerator();
        Eades84Layout layout = new Eades84Layout();
        int size = 30;
        gen.addSink(g);
        g.addSink(layout);
        layout.addAttributeSink(g);
        g.display(false);
        gen.begin();
        while(size-- > 0) 
            gen.nextEvents();
        gen.end();
        do
        {
            layout.compute();
            try
            {
                Thread.sleep(50L);
            }
            catch(Exception e) { }
        } while(true);
    }

    boolean is3D;
    double c1;
    double c2;
    double c3;
    double c4;
    double M;
    HashMap springs;
    HashMap particles;
    Random random;
    int nodeMoved;
    double stabilization;
    Point3 high;
    Point3 low;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NodeParticle.java

package org.graphstream.ui.layout.springbox;

import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.*;
import org.graphstream.ui.geom.Vector3;
import org.miv.pherd.Particle;
import org.miv.pherd.geom.Point3;

// Referenced classes of package org.graphstream.ui.layout.springbox:
//            EdgeSpring, BarnesHutLayout

public abstract class NodeParticle extends Particle
{

    public NodeParticle(BarnesHutLayout box, String id)
    {
        this(box, id, box.randomXInsideBounds(), box.randomYInsideBounds(), box.is3D ? box.randomZInsideBounds() : 0.0D);
        this.box = box;
    }

    public NodeParticle(BarnesHutLayout box, String id, double x, double y, double z)
    {
        super(id, x, y, box.is3D ? z : 0.0D);
        neighbours = new ArrayList();
        frozen = false;
        this.box = box;
        disp = new Vector3();
        createDebug();
    }

    protected void createDebug()
    {
        if(box.outputNodeStats)
            try
            {
                out = new PrintStream(new FileOutputStream((new StringBuilder()).append("out").append(getId()).append(".data").toString()));
            }
            catch(Exception e)
            {
                e.printStackTrace();
                System.exit(1);
            }
    }

    public Collection getEdges()
    {
        return neighbours;
    }

    public void move(int time)
    {
        if(!frozen)
        {
            disp.fill(0.0D);
            Vector3 delta = new Vector3();
            repE = 0.0D;
            attE = 0.0D;
            if(box.viewZone < 0.0D)
                repulsionN2(delta);
            else
                repulsionNLogN(delta);
            attraction(delta);
            if(box.gravity != 0.0D)
                gravity(delta);
            disp.scalarMult(box.force);
            len = disp.length();
            if(len > box.area / 2D)
            {
                disp.scalarMult(box.area / 2D / len);
                len = box.area / 2D;
            }
            box.avgLength += len;
            if(len > box.maxMoveLength)
                box.maxMoveLength = len;
        }
    }

    public void nextStep(int time)
    {
        if(!frozen)
        {
            nextPos.x = pos.x + disp.data[0];
            nextPos.y = pos.y + disp.data[1];
            if(box.is3D)
                nextPos.z = pos.z + disp.data[2];
            box.nodeMoveCount++;
            moved = true;
        } else
        {
            nextPos.x = pos.x;
            nextPos.y = pos.y;
            if(box.is3D)
                nextPos.z = pos.z;
        }
        if(out != null)
        {
            out.printf(Locale.US, "%s %f %f %f%n", new Object[] {
                getId(), Double.valueOf(len), Double.valueOf(attE), Double.valueOf(repE)
            });
            out.flush();
        }
        super.nextStep(time);
    }

    public void moveOf(double dx, double dy, double dz)
    {
        pos.set(pos.x + dx, pos.y + dy, pos.z + dz);
    }

    public void moveTo(double x, double y, double z)
    {
        pos.set(x, y, z);
        moved = true;
    }

    protected abstract void repulsionN2(Vector3 vector3);

    protected abstract void repulsionNLogN(Vector3 vector3);

    protected abstract void attraction(Vector3 vector3);

    protected abstract void gravity(Vector3 vector3);

    public void registerEdge(EdgeSpring e)
    {
        neighbours.add(e);
    }

    public void unregisterEdge(EdgeSpring e)
    {
        int i = neighbours.indexOf(e);
        if(i >= 0)
            neighbours.remove(i);
    }

    public void removeNeighborEdges()
    {
        ArrayList edges = new ArrayList(neighbours);
        EdgeSpring edge;
        for(Iterator i$ = edges.iterator(); i$.hasNext(); box.removeEdge(box.getLayoutAlgorithmName(), edge.id))
            edge = (EdgeSpring)i$.next();

        neighbours.clear();
    }

    public void inserted()
    {
    }

    public void removed()
    {
    }

    public ArrayList neighbours;
    public boolean frozen;
    public Vector3 disp;
    public double len;
    public double attE;
    public double repE;
    public PrintStream out;
    protected BarnesHutLayout box;
}

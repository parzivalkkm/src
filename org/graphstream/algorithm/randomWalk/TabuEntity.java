// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TabuEntity.java

package org.graphstream.algorithm.randomWalk;

import java.util.*;
import org.graphstream.algorithm.Toolkit;
import org.graphstream.graph.Edge;
import org.graphstream.graph.Node;

// Referenced classes of package org.graphstream.algorithm.randomWalk:
//            Entity, RandomWalk

public class TabuEntity extends Entity
{

    public TabuEntity()
    {
    }

    public void init(RandomWalk.Context context, Node start)
    {
        super.init(context, start);
        if(memory != null)
            memory.clear();
    }

    public void step()
    {
        tabuStep();
    }

    protected void tabuStep()
    {
        int n = current.getOutDegree();
        Iterator to = current.getLeavingEdgeIterator();
        ArrayList edges = new ArrayList();
        do
        {
            if(!to.hasNext())
                break;
            Edge e = (Edge)to.next();
            if(!tabu(e.getOpposite(current)))
                edges.add(e);
        } while(true);
        n = edges.size();
        if(n == 0)
            jump();
        else
        if(context.weightAttribute != null)
        {
            if(weights == null || n > weights.length)
                weights = new double[n];
            double sum = 0.0D;
            for(int i = 0; i < n; i++)
            {
                weights[i] = weight((Edge)edges.get(i));
                sum += weights[i];
            }

            for(int i = 0; i < n; i++)
                weights[i] /= sum;

            double r = context.random.nextDouble();
            double s = 0.0D;
            for(int i = 0; i < n; i++)
            {
                s += weights[i];
                if(r < s)
                {
                    cross((Edge)edges.get(i));
                    i = n;
                }
            }

        } else
        {
            cross((Edge)edges.get(context.random.nextInt(n)));
        }
    }

    protected void jump()
    {
        current = Toolkit.randomNode(context.graph, context.random);
        context.jumpCount++;
    }

    protected void cross(Edge e)
    {
        current = e.getOpposite(current);
        addPass(e, current);
        addToTabu(current);
    }

    protected void addPass(Edge e, Node n)
    {
        e.setAttribute(context.passesAttribute, new Object[] {
            Double.valueOf(e.getNumber(context.passesAttribute) + 1.0D)
        });
        n.setAttribute(context.passesAttribute, new Object[] {
            Double.valueOf(n.getNumber(context.passesAttribute) + 1.0D)
        });
    }

    protected void addToTabu(Node node)
    {
        if(context.entityMemory > 0)
        {
            memory.addFirst(node);
            if(memory.size() > context.entityMemory)
                memory.removeLast();
        }
    }

    protected boolean tabu(Node node)
    {
        if(node.hasAttribute("tabu"))
            return true;
        if(context.entityMemory > 0)
        {
            if(memory == null)
                memory = new LinkedList();
            int n = memory.size();
            for(int i = 0; i < n; i++)
                if(node == memory.get(i))
                    return true;

        }
        return false;
    }

    protected LinkedList memory;
    protected double weights[];
}

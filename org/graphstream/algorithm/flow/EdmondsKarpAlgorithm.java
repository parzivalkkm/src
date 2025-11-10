// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EdmondsKarpAlgorithm.java

package org.graphstream.algorithm.flow;

import java.util.Arrays;
import java.util.LinkedList;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.algorithm.flow:
//            FordFulkersonAlgorithm

public class EdmondsKarpAlgorithm extends FordFulkersonAlgorithm
{

    public EdmondsKarpAlgorithm()
    {
    }

    protected double findPath(LinkedList path, Node source, Node target)
    {
        LinkedList Q = new LinkedList();
        int P[] = new int[source.getGraph().getNodeCount()];
        double M[] = new double[source.getGraph().getNodeCount()];
        Arrays.fill(P, -1);
        P[source.getIndex()] = -2;
        M[source.getIndex()] = 1.7976931348623157E+308D;
        Q.add(source);
        while(Q.size() > 0) 
        {
            Node u = (Node)Q.pop();
            int i = 0;
            while(i < u.getDegree()) 
            {
                Edge e = u.getEdge(i);
                Node v = e.getOpposite(u);
                double r = getCapacity(u, v) - getFlow(u, v);
                if(r > 0.0D && P[v.getIndex()] == -1)
                {
                    P[v.getIndex()] = u.getIndex();
                    M[v.getIndex()] = Math.min(M[u.getIndex()], r);
                    if(v != target)
                    {
                        Q.push(v);
                    } else
                    {
                        u = target;
                        do
                        {
                            path.addFirst(u);
                            u = flowGraph.getNode(P[u.getIndex()]);
                        } while(u != source);
                        path.addFirst(u);
                        return M[target.getIndex()];
                    }
                }
                i++;
            }
        }
        return 0.0D;
    }
}

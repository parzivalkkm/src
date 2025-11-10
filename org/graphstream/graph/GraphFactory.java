// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraphFactory.java

package org.graphstream.graph;

import java.lang.reflect.Constructor;
import java.util.logging.Level;
import java.util.logging.Logger;

// Referenced classes of package org.graphstream.graph:
//            Graph

public class GraphFactory
{

    public GraphFactory()
    {
    }

    public Graph newInstance(String id, String graphClass)
    {
        try
        {
            String completeGraphClass;
            if(graphClass.split("[.]").length < 2)
                completeGraphClass = (new StringBuilder()).append("org.graphstream.graph.implementations.").append(graphClass).toString();
            else
                completeGraphClass = graphClass;
            Class clazz = Class.forName(completeGraphClass);
            Graph res = (Graph)clazz.getConstructor(new Class[] {
                java/lang/String
            }).newInstance(new Object[] {
                id
            });
            return res;
        }
        catch(Exception e)
        {
            logger.log(Level.SEVERE, "Error executing GraphFactory#newInstance.", e);
        }
        return null;
    }

    private static final Logger logger = Logger.getLogger(org/graphstream/graph/GraphFactory.getSimpleName());

}

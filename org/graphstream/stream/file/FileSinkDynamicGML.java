// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSinkDynamicGML.java

package org.graphstream.stream.file;

import java.io.PrintWriter;

// Referenced classes of package org.graphstream.stream.file:
//            FileSinkGML

public class FileSinkDynamicGML extends FileSinkGML
{

    public FileSinkDynamicGML()
    {
    }

    public void graphAttributeAdded(String sourceId, long timeId, String attribute, Object value)
    {
        ensureToFinish();
        String val = valueToString(value);
        if(val != null)
            out.printf("\t%s %s%n", new Object[] {
                attribute, val
            });
    }

    public void graphAttributeChanged(String sourceId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        ensureToFinish();
        graphAttributeAdded(sourceId, timeId, attribute, newValue);
    }

    public void graphAttributeRemoved(String sourceId, long timeId, String attribute)
    {
        ensureToFinish();
        out.printf("\t-%s%n", new Object[] {
            attribute
        });
    }

    public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
    {
        nodeAttributeChanged(sourceId, timeId, nodeId, attribute, null, value);
    }

    public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        if(nodeToFinish == null || !nodeToFinish.equals(nodeId))
        {
            ensureToFinish();
            out.printf("\t+node [%n", new Object[0]);
            out.printf("\t\tid \"%s\"%n", new Object[] {
                nodeId
            });
            nodeToFinish = nodeId;
        }
        if(newValue != null)
        {
            String val = valueToString(newValue);
            if(val != null)
                out.printf("\t\t%s %s%n", new Object[] {
                    attribute, val
                });
        } else
        {
            out.printf("\t\t-%s%n", new Object[] {
                attribute
            });
        }
    }

    public void nodeAttributeRemoved(String sourceId, long timeId, String nodeId, String attribute)
    {
        nodeAttributeChanged(sourceId, timeId, nodeId, attribute, null, null);
    }

    public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
    {
        edgeAttributeChanged(sourceId, timeId, edgeId, attribute, null, value);
    }

    public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        if(edgeToFinish == null || !edgeToFinish.equals(edgeId))
        {
            ensureToFinish();
            out.printf("\t+edge [%n", new Object[0]);
            out.printf("\t\tid \"%s\"%n", new Object[] {
                edgeId
            });
            edgeToFinish = edgeId;
        }
        if(newValue != null)
        {
            String val = valueToString(newValue);
            if(val != null)
                out.printf("\t\t%s %s%n", new Object[] {
                    attribute, val
                });
        } else
        {
            out.printf("\t\t-%s%n", new Object[] {
                attribute
            });
        }
    }

    public void edgeAttributeRemoved(String sourceId, long timeId, String edgeId, String attribute)
    {
        edgeAttributeChanged(sourceId, timeId, edgeId, attribute, null, null);
    }

    public void nodeAdded(String sourceId, long timeId, String nodeId)
    {
        ensureToFinish();
        out.printf("\tnode [%n", new Object[0]);
        out.printf("\t\tid \"%s\"%n", new Object[] {
            nodeId
        });
        nodeToFinish = nodeId;
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        ensureToFinish();
        out.printf("\t-node \"%s\"%n", new Object[] {
            nodeId
        });
    }

    public void edgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        ensureToFinish();
        out.printf("\tedge [%n", new Object[0]);
        out.printf("\t\tid \"%s\"%n", new Object[] {
            edgeId
        });
        out.printf("\t\tsource \"%s\"%n", new Object[] {
            fromNodeId
        });
        out.printf("\t\ttarget \"%s\"%n", new Object[] {
            toNodeId
        });
        out.printf("\t\tdirected %s%n", new Object[] {
            directed ? "1" : "0"
        });
        edgeToFinish = edgeId;
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
    {
        ensureToFinish();
        out.printf("\t-edge \"%s\"%n", new Object[] {
            edgeId
        });
    }

    public void graphCleared(String s, long l)
    {
    }

    public void stepBegins(String sourceId, long timeId, double step)
    {
        ensureToFinish();
        if(step - (double)(int)step == 0.0D)
            out.printf("\tstep %d%n", new Object[] {
                Integer.valueOf((int)step)
            });
        else
            out.printf("\tstep %f%n", new Object[] {
                Double.valueOf(step)
            });
    }
}

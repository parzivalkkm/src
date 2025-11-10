// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSinkDGSFiltered.java

package org.graphstream.stream.file;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Locale;

// Referenced classes of package org.graphstream.stream.file:
//            FileSinkBaseFiltered, FileSinkDGSUtility

public class FileSinkDGSFiltered extends FileSinkBaseFiltered
{

    public FileSinkDGSFiltered()
    {
        graphName = "";
    }

    protected void outputHeader()
        throws IOException
    {
        out = (PrintWriter)output;
        out.printf("DGS004%n", new Object[0]);
        if(graphName.length() <= 0)
            out.printf("null 0 0%n", new Object[0]);
        else
            out.printf("\"%s\" 0 0%n", new Object[] {
                FileSinkDGSUtility.formatStringForQuoting(graphName)
            });
    }

    protected void outputEndOfFile()
        throws IOException
    {
    }

    public void edgeAttributeAdded(String graphId, long timeId, String edgeId, String attribute, Object value)
    {
        if(noFilterEdgeAttributeAdded && !edgeAttributesFiltered.contains(attribute))
            edgeAttributeChanged(graphId, timeId, edgeId, attribute, null, value);
    }

    public void edgeAttributeChanged(String graphId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        if(noFilterEdgeAttributeChanged && !edgeAttributesFiltered.contains(attribute))
            out.printf("ce \"%s\" %s%n", new Object[] {
                FileSinkDGSUtility.formatStringForQuoting(edgeId), FileSinkDGSUtility.attributeString(attribute, newValue, false)
            });
    }

    public void edgeAttributeRemoved(String graphId, long timeId, String edgeId, String attribute)
    {
        if(noFilterEdgeAttributeRemoved && !edgeAttributesFiltered.contains(attribute))
            out.printf("ce \"%s\" %s%n", new Object[] {
                FileSinkDGSUtility.formatStringForQuoting(edgeId), FileSinkDGSUtility.attributeString(attribute, null, true)
            });
    }

    public void graphAttributeAdded(String graphId, long timeId, String attribute, Object value)
    {
        if(noFilterGraphAttributeAdded && !graphAttributesFiltered.contains(attribute))
            graphAttributeChanged(graphId, timeId, attribute, null, value);
    }

    public void graphAttributeChanged(String graphId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        if(noFilterGraphAttributeChanged && !graphAttributesFiltered.contains(attribute))
            out.printf("cg %s%n", new Object[] {
                FileSinkDGSUtility.attributeString(attribute, newValue, false)
            });
    }

    public void graphAttributeRemoved(String graphId, long timeId, String attribute)
    {
        if(noFilterGraphAttributeRemoved && !graphAttributesFiltered.contains(attribute))
            out.printf("cg %s%n", new Object[] {
                FileSinkDGSUtility.attributeString(attribute, null, true)
            });
    }

    public void nodeAttributeAdded(String graphId, long timeId, String nodeId, String attribute, Object value)
    {
        if(noFilterNodeAttributeAdded && !nodeAttributesFiltered.contains(attribute))
            nodeAttributeChanged(graphId, timeId, nodeId, attribute, null, value);
    }

    public void nodeAttributeChanged(String graphId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        if(noFilterNodeAttributeChanged && !nodeAttributesFiltered.contains(attribute))
            out.printf("cn \"%s\" %s%n", new Object[] {
                FileSinkDGSUtility.formatStringForQuoting(nodeId), FileSinkDGSUtility.attributeString(attribute, newValue, false)
            });
    }

    public void nodeAttributeRemoved(String graphId, long timeId, String nodeId, String attribute)
    {
        if(noFilterNodeAttributeRemoved && !nodeAttributesFiltered.contains(attribute))
            out.printf("cn \"%s\" %s%n", new Object[] {
                FileSinkDGSUtility.formatStringForQuoting(nodeId), FileSinkDGSUtility.attributeString(attribute, null, true)
            });
    }

    public void edgeAdded(String graphId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        if(noFilterEdgeAdded)
        {
            edgeId = FileSinkDGSUtility.formatStringForQuoting(edgeId);
            fromNodeId = FileSinkDGSUtility.formatStringForQuoting(fromNodeId);
            toNodeId = FileSinkDGSUtility.formatStringForQuoting(toNodeId);
            out.printf("ae \"%s\" \"%s\" %s \"%s\"%n", new Object[] {
                edgeId, fromNodeId, directed ? ">" : "", toNodeId
            });
        }
    }

    public void edgeRemoved(String graphId, long timeId, String edgeId)
    {
        if(noFilterEdgeRemoved)
            out.printf("de \"%s\"%n", new Object[] {
                FileSinkDGSUtility.formatStringForQuoting(edgeId)
            });
    }

    public void graphCleared(String graphId, long timeId)
    {
        if(noFilterGraphCleared)
            out.printf("cl%n", new Object[0]);
    }

    public void nodeAdded(String graphId, long timeId, String nodeId)
    {
        if(noFilterNodeAdded)
            out.printf("an \"%s\"%n", new Object[] {
                FileSinkDGSUtility.formatStringForQuoting(nodeId)
            });
    }

    public void nodeRemoved(String graphId, long timeId, String nodeId)
    {
        if(noFilterNodeRemoved)
            out.printf("dn \"%s\"%n", new Object[] {
                FileSinkDGSUtility.formatStringForQuoting(nodeId)
            });
    }

    public void stepBegins(String graphId, long timeId, double step)
    {
        if(noFilterStepBegins)
            out.printf(Locale.US, "st %f%n", new Object[] {
                Double.valueOf(step)
            });
    }

    protected PrintWriter out;
    protected String graphName;
}

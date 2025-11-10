// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSinkDGS.java

package org.graphstream.stream.file;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;

// Referenced classes of package org.graphstream.stream.file:
//            FileSinkBase, FileSinkDGSUtility

public class FileSinkDGS extends FileSinkBase
{

    public FileSinkDGS()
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
        edgeAttributeChanged(graphId, timeId, edgeId, attribute, null, value);
    }

    public void edgeAttributeChanged(String graphId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        out.printf("ce \"%s\" %s%n", new Object[] {
            FileSinkDGSUtility.formatStringForQuoting(edgeId), FileSinkDGSUtility.attributeString(attribute, newValue, false)
        });
    }

    public void edgeAttributeRemoved(String graphId, long timeId, String edgeId, String attribute)
    {
        out.printf("ce \"%s\" %s%n", new Object[] {
            FileSinkDGSUtility.formatStringForQuoting(edgeId), FileSinkDGSUtility.attributeString(attribute, null, true)
        });
    }

    public void graphAttributeAdded(String graphId, long timeId, String attribute, Object value)
    {
        graphAttributeChanged(graphId, timeId, attribute, null, value);
    }

    public void graphAttributeChanged(String graphId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        out.printf("cg %s%n", new Object[] {
            FileSinkDGSUtility.attributeString(attribute, newValue, false)
        });
    }

    public void graphAttributeRemoved(String graphId, long timeId, String attribute)
    {
        out.printf("cg %s%n", new Object[] {
            FileSinkDGSUtility.attributeString(attribute, null, true)
        });
    }

    public void nodeAttributeAdded(String graphId, long timeId, String nodeId, String attribute, Object value)
    {
        nodeAttributeChanged(graphId, timeId, nodeId, attribute, null, value);
    }

    public void nodeAttributeChanged(String graphId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        out.printf("cn \"%s\" %s%n", new Object[] {
            FileSinkDGSUtility.formatStringForQuoting(nodeId), FileSinkDGSUtility.attributeString(attribute, newValue, false)
        });
    }

    public void nodeAttributeRemoved(String graphId, long timeId, String nodeId, String attribute)
    {
        out.printf("cn \"%s\" %s%n", new Object[] {
            FileSinkDGSUtility.formatStringForQuoting(nodeId), FileSinkDGSUtility.attributeString(attribute, null, true)
        });
    }

    public void edgeAdded(String graphId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        edgeId = FileSinkDGSUtility.formatStringForQuoting(edgeId);
        fromNodeId = FileSinkDGSUtility.formatStringForQuoting(fromNodeId);
        toNodeId = FileSinkDGSUtility.formatStringForQuoting(toNodeId);
        out.printf("ae \"%s\" \"%s\" %s \"%s\"%n", new Object[] {
            edgeId, fromNodeId, directed ? ">" : "", toNodeId
        });
    }

    public void edgeRemoved(String graphId, long timeId, String edgeId)
    {
        out.printf("de \"%s\"%n", new Object[] {
            FileSinkDGSUtility.formatStringForQuoting(edgeId)
        });
    }

    public void graphCleared(String graphId, long timeId)
    {
        out.printf("cl%n", new Object[0]);
    }

    public void nodeAdded(String graphId, long timeId, String nodeId)
    {
        out.printf("an \"%s\"%n", new Object[] {
            FileSinkDGSUtility.formatStringForQuoting(nodeId)
        });
    }

    public void nodeRemoved(String graphId, long timeId, String nodeId)
    {
        out.printf("dn \"%s\"%n", new Object[] {
            FileSinkDGSUtility.formatStringForQuoting(nodeId)
        });
    }

    public void stepBegins(String graphId, long timeId, double step)
    {
        out.printf(Locale.US, "st %f%n", new Object[] {
            Double.valueOf(step)
        });
    }

    protected PrintWriter out;
    protected String graphName;
}

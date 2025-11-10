// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSinkGML.java

package org.graphstream.stream.file;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Referenced classes of package org.graphstream.stream.file:
//            FileSinkBase

public class FileSinkGML extends FileSinkBase
{

    public FileSinkGML()
    {
        nodeToFinish = null;
        edgeToFinish = null;
        forbiddenKeyChars = Pattern.compile(".*[^a-zA-Z0-9-_.].*");
    }

    protected void outputHeader()
        throws IOException
    {
        out = (PrintWriter)output;
        out.printf("graph [%n", new Object[0]);
    }

    protected void outputEndOfFile()
        throws IOException
    {
        ensureToFinish();
        out.printf("]%n", new Object[0]);
    }

    public void graphAttributeAdded(String sourceId, long timeId, String attribute, Object value)
    {
        ensureToFinish();
        String val = valueToString(value);
        attribute = keyToString(attribute);
        if(val != null)
            out.printf("\t%s %s%n", new Object[] {
                attribute, val
            });
    }

    public void graphAttributeChanged(String sourceId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        ensureToFinish();
    }

    public void graphAttributeRemoved(String sourceId, long timeId, String attribute)
    {
        ensureToFinish();
    }

    public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
    {
        if(nodeToFinish != null && nodeToFinish.equals(nodeId))
        {
            String val = valueToString(value);
            attribute = keyToString(attribute);
            if(val != null)
                out.printf("\t\t%s %s%n", new Object[] {
                    attribute, val
                });
        } else
        {
            ensureToFinish();
        }
    }

    public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        if(edgeToFinish != null)
            ensureToFinish();
    }

    public void nodeAttributeRemoved(String sourceId, long timeId, String nodeId, String attribute)
    {
        if(edgeToFinish != null)
            ensureToFinish();
    }

    public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
    {
        if(edgeToFinish != null && edgeToFinish.equals(edgeId))
        {
            String val = valueToString(value);
            attribute = keyToString(attribute);
            if(val != null)
                out.printf("\t\t%s %s%n", new Object[] {
                    attribute, val
                });
        } else
        {
            ensureToFinish();
        }
    }

    public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        if(nodeToFinish != null)
            ensureToFinish();
    }

    public void edgeAttributeRemoved(String sourceId, long timeId, String edgeId, String attribute)
    {
        if(nodeToFinish != null)
            ensureToFinish();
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
        edgeToFinish = edgeId;
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
    {
        ensureToFinish();
    }

    public void graphCleared(String s, long l)
    {
    }

    public void stepBegins(String s, long l, double d)
    {
    }

    protected String keyToString(String key)
    {
        if(forbiddenKeyChars.matcher(key).matches())
            return (new StringBuilder()).append("\"").append(key.replace("\"", "\\\"")).append("\"").toString();
        else
            return key;
    }

    protected String valueToString(Object value)
    {
        if(value == null)
            return null;
        if(value instanceof Number)
        {
            double val = ((Number)value).doubleValue();
            if(val - (double)(int)val == 0.0D)
                return String.format(Locale.US, "%d", new Object[] {
                    Integer.valueOf((int)val)
                });
            else
                return String.format(Locale.US, "%f", new Object[] {
                    Double.valueOf(val)
                });
        } else
        {
            return String.format("\"%s\"", new Object[] {
                value.toString().replaceAll("\n|\r|\"", " ")
            });
        }
    }

    protected void ensureToFinish()
    {
        if(!$assertionsDisabled && (nodeToFinish == null || edgeToFinish != null) && (nodeToFinish != null || edgeToFinish == null) && (nodeToFinish != null || edgeToFinish != null))
            throw new AssertionError();
        if(nodeToFinish != null || edgeToFinish != null)
        {
            out.printf("\t]%n", new Object[0]);
            nodeToFinish = null;
            edgeToFinish = null;
        }
    }

    protected PrintWriter out;
    protected String nodeToFinish;
    protected String edgeToFinish;
    Pattern forbiddenKeyChars;
    static final boolean $assertionsDisabled = !org/graphstream/stream/file/FileSinkGML.desiredAssertionStatus();

}

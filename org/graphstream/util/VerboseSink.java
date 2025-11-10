// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VerboseSink.java

package org.graphstream.util;

import java.io.PrintStream;
import java.lang.reflect.Array;
import java.util.*;
import org.graphstream.stream.Sink;

public class VerboseSink
    implements Sink
{
    public static final class EventType extends Enum
    {

        public static EventType[] values()
        {
            return (EventType[])$VALUES.clone();
        }

        public static EventType valueOf(String name)
        {
            return (EventType)Enum.valueOf(org/graphstream/util/VerboseSink$EventType, name);
        }

        public static final EventType ADD_NODE;
        public static final EventType ADD_NODE_ATTRIBUTE;
        public static final EventType SET_NODE_ATTRIBUTE;
        public static final EventType DEL_NODE_ATTRIBUTE;
        public static final EventType DEL_NODE;
        public static final EventType ADD_EDGE;
        public static final EventType ADD_EDGE_ATTRIBUTE;
        public static final EventType SET_EDGE_ATTRIBUTE;
        public static final EventType DEL_EDGE_ATTRIBUTE;
        public static final EventType DEL_EDGE;
        public static final EventType ADD_GRAPH_ATTRIBUTE;
        public static final EventType SET_GRAPH_ATTRIBUTE;
        public static final EventType DEL_GRAPH_ATTRIBUTE;
        public static final EventType CLEAR;
        public static final EventType STEP_BEGINS;
        private static final EventType $VALUES[];

        static 
        {
            ADD_NODE = new EventType("ADD_NODE", 0);
            ADD_NODE_ATTRIBUTE = new EventType("ADD_NODE_ATTRIBUTE", 1);
            SET_NODE_ATTRIBUTE = new EventType("SET_NODE_ATTRIBUTE", 2);
            DEL_NODE_ATTRIBUTE = new EventType("DEL_NODE_ATTRIBUTE", 3);
            DEL_NODE = new EventType("DEL_NODE", 4);
            ADD_EDGE = new EventType("ADD_EDGE", 5);
            ADD_EDGE_ATTRIBUTE = new EventType("ADD_EDGE_ATTRIBUTE", 6);
            SET_EDGE_ATTRIBUTE = new EventType("SET_EDGE_ATTRIBUTE", 7);
            DEL_EDGE_ATTRIBUTE = new EventType("DEL_EDGE_ATTRIBUTE", 8);
            DEL_EDGE = new EventType("DEL_EDGE", 9);
            ADD_GRAPH_ATTRIBUTE = new EventType("ADD_GRAPH_ATTRIBUTE", 10);
            SET_GRAPH_ATTRIBUTE = new EventType("SET_GRAPH_ATTRIBUTE", 11);
            DEL_GRAPH_ATTRIBUTE = new EventType("DEL_GRAPH_ATTRIBUTE", 12);
            CLEAR = new EventType("CLEAR", 13);
            STEP_BEGINS = new EventType("STEP_BEGINS", 14);
            $VALUES = (new EventType[] {
                ADD_NODE, ADD_NODE_ATTRIBUTE, SET_NODE_ATTRIBUTE, DEL_NODE_ATTRIBUTE, DEL_NODE, ADD_EDGE, ADD_EDGE_ATTRIBUTE, SET_EDGE_ATTRIBUTE, DEL_EDGE_ATTRIBUTE, DEL_EDGE, 
                ADD_GRAPH_ATTRIBUTE, SET_GRAPH_ATTRIBUTE, DEL_GRAPH_ATTRIBUTE, CLEAR, STEP_BEGINS
            });
        }

        private EventType(String s, int i)
        {
            super(s, i);
        }
    }

    private static class Args extends HashMap
    {

        private static final long serialVersionUID = 0x2a8619bd7fd9c44dL;

        private Args()
        {
        }

    }


    public VerboseSink()
    {
        this(System.out);
    }

    public VerboseSink(PrintStream out)
    {
        this.out = out;
        argsStack = new Stack();
        enable = new EnumMap(org/graphstream/util/VerboseSink$EventType);
        formats = new EnumMap(org/graphstream/util/VerboseSink$EventType);
        formats.put(EventType.ADD_NODE, "%prefix%[%sourceId%:%timeId%] add node \"%nodeId%\"%suffix%");
        formats.put(EventType.ADD_NODE_ATTRIBUTE, "%prefix%[%sourceId%:%timeId%] set node \"%nodeId%\" +\"%attributeId%\"=%value%%suffix%");
        formats.put(EventType.SET_NODE_ATTRIBUTE, "%prefix%[%sourceId%:%timeId%] set node \"%nodeId%\" \"%attributeId%\"=%value%%suffix%");
        formats.put(EventType.DEL_NODE_ATTRIBUTE, "%prefix%[%sourceId%:%timeId%] set node \"%nodeId%\" -\"%attributeId%\"%suffix%");
        formats.put(EventType.DEL_NODE, "%prefix%[%sourceId%:%timeId%] remove node \"%nodeId%\"%suffix%");
        formats.put(EventType.ADD_EDGE, "%prefix%[%sourceId%:%timeId%] add edge \"%edgeId%\" : \"%source%\" -- \"%target%\"%suffix%");
        formats.put(EventType.ADD_EDGE_ATTRIBUTE, "%prefix%[%sourceId%:%timeId%] set edge \"%edgeId%\" +\"%attributeId%\"=%value%%suffix%");
        formats.put(EventType.SET_EDGE_ATTRIBUTE, "%prefix%[%sourceId%:%timeId%] set edge \"%edgeId%\" \"%attributeId%\"=%value%%suffix%");
        formats.put(EventType.DEL_EDGE_ATTRIBUTE, "%prefix%[%sourceId%:%timeId%] set edge \"%edgeId%\" -\"%attributeId%\"%suffix%");
        formats.put(EventType.DEL_EDGE, "%prefix%[%sourceId%:%timeId%] remove edge \"%edgeId%\"%suffix%");
        formats.put(EventType.ADD_GRAPH_ATTRIBUTE, "%prefix%[%sourceId%:%timeId%] set +\"%attributeId%\"=%value%%suffix%");
        formats.put(EventType.SET_GRAPH_ATTRIBUTE, "%prefix%[%sourceId%:%timeId%] set \"%attributeId%\"=%value%%suffix%");
        formats.put(EventType.DEL_GRAPH_ATTRIBUTE, "%prefix%[%sourceId%:%timeId%] set -\"%attributeId%\"%suffix%");
        formats.put(EventType.CLEAR, "%prefix%[%sourceId%:%timeId%] clear%suffix%");
        formats.put(EventType.STEP_BEGINS, "%prefix%[%sourceId%:%timeId%] step %step% begins%suffix%");
        EventType arr$[] = EventType.values();
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            EventType t = arr$[i$];
            enable.put(t, Boolean.TRUE);
        }

        suffix = "";
        prefix = "";
    }

    public void setAutoFlush(boolean on)
    {
        autoflush = on;
    }

    public void setEventFormat(EventType type, String format)
    {
        formats.put(type, format);
    }

    public void setEventEnabled(EventType type, boolean on)
    {
        enable.put(type, Boolean.valueOf(on));
    }

    public void setElementEventEnabled(boolean on)
    {
        enable.put(EventType.ADD_EDGE_ATTRIBUTE, Boolean.valueOf(on));
        enable.put(EventType.SET_EDGE_ATTRIBUTE, Boolean.valueOf(on));
        enable.put(EventType.DEL_EDGE_ATTRIBUTE, Boolean.valueOf(on));
        enable.put(EventType.ADD_NODE_ATTRIBUTE, Boolean.valueOf(on));
        enable.put(EventType.SET_NODE_ATTRIBUTE, Boolean.valueOf(on));
        enable.put(EventType.DEL_NODE_ATTRIBUTE, Boolean.valueOf(on));
        enable.put(EventType.ADD_GRAPH_ATTRIBUTE, Boolean.valueOf(on));
        enable.put(EventType.SET_GRAPH_ATTRIBUTE, Boolean.valueOf(on));
        enable.put(EventType.DEL_GRAPH_ATTRIBUTE, Boolean.valueOf(on));
    }

    public void setAttributeEventEnabled(boolean on)
    {
        enable.put(EventType.ADD_EDGE, Boolean.valueOf(on));
        enable.put(EventType.DEL_EDGE, Boolean.valueOf(on));
        enable.put(EventType.ADD_NODE, Boolean.valueOf(on));
        enable.put(EventType.DEL_NODE, Boolean.valueOf(on));
        enable.put(EventType.CLEAR, Boolean.valueOf(on));
    }

    public void setPrefix(String prefix)
    {
        this.prefix = prefix;
    }

    public void setSuffix(String suffix)
    {
        this.suffix = suffix;
    }

    private void print(EventType type, Args args)
    {
        if(!((Boolean)enable.get(type)).booleanValue())
            return;
        String out = (String)formats.get(type);
        for(Iterator i$ = args.keySet().iterator(); i$.hasNext();)
        {
            String k = (String)i$.next();
            Object o = args.get(k);
            out = out.replace(String.format("%%%s%%", new Object[] {
                k
            }), ((CharSequence) (o != null ? ((CharSequence) (o.toString())) : "null")));
        }

        this.out.print(out);
        this.out.printf("\n", new Object[0]);
        if(autoflush)
            this.out.flush();
        argsPnP(args);
    }

    private Args argsPnP(Args args)
    {
        if(args == null)
        {
            if(argsStack.size() > 0)
                args = (Args)argsStack.pop();
            else
                args = new Args();
            args.put("prefix", prefix);
            args.put("suffix", suffix);
            return args;
        } else
        {
            args.clear();
            argsStack.push(args);
            return null;
        }
    }

    private String toStringValue(Object o)
    {
        if(o == null)
            return "<null>";
        if(o instanceof String)
            return (new StringBuilder()).append("\"").append(((String)o).replace("\"", "\\\"")).toString();
        if(o.getClass().isArray())
        {
            StringBuilder buffer = new StringBuilder();
            buffer.append("{");
            for(int i = 0; i < Array.getLength(o); i++)
            {
                if(i > 0)
                    buffer.append(", ");
                buffer.append(toStringValue(Array.get(o, i)));
            }

            buffer.append("}");
            return buffer.toString();
        } else
        {
            return o.toString();
        }
    }

    public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
    {
        Args args = argsPnP(null);
        args.put("sourceId", sourceId);
        args.put("timeId", Long.valueOf(timeId));
        args.put("edgeId", edgeId);
        args.put("attributeId", attribute);
        args.put("value", toStringValue(value));
        print(EventType.ADD_EDGE_ATTRIBUTE, args);
    }

    public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        Args args = argsPnP(null);
        args.put("sourceId", sourceId);
        args.put("timeId", Long.valueOf(timeId));
        args.put("edgeId", edgeId);
        args.put("attributeId", attribute);
        args.put("value", toStringValue(newValue));
        print(EventType.SET_EDGE_ATTRIBUTE, args);
    }

    public void edgeAttributeRemoved(String sourceId, long timeId, String edgeId, String attribute)
    {
        Args args = argsPnP(null);
        args.put("sourceId", sourceId);
        args.put("timeId", Long.valueOf(timeId));
        args.put("edgeId", edgeId);
        args.put("attributeId", attribute);
        print(EventType.DEL_EDGE_ATTRIBUTE, args);
    }

    public void graphAttributeAdded(String sourceId, long timeId, String attribute, Object value)
    {
        Args args = argsPnP(null);
        args.put("sourceId", sourceId);
        args.put("timeId", Long.valueOf(timeId));
        args.put("attributeId", attribute);
        args.put("value", toStringValue(value));
        print(EventType.ADD_GRAPH_ATTRIBUTE, args);
    }

    public void graphAttributeChanged(String sourceId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        Args args = argsPnP(null);
        args.put("sourceId", sourceId);
        args.put("timeId", Long.valueOf(timeId));
        args.put("attributeId", attribute);
        args.put("value", toStringValue(newValue));
        print(EventType.SET_GRAPH_ATTRIBUTE, args);
    }

    public void graphAttributeRemoved(String sourceId, long timeId, String attribute)
    {
        Args args = argsPnP(null);
        args.put("sourceId", sourceId);
        args.put("timeId", Long.valueOf(timeId));
        args.put("attributeId", attribute);
        print(EventType.DEL_GRAPH_ATTRIBUTE, args);
    }

    public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
    {
        Args args = argsPnP(null);
        args.put("sourceId", sourceId);
        args.put("timeId", Long.valueOf(timeId));
        args.put("nodeId", nodeId);
        args.put("attributeId", attribute);
        args.put("value", toStringValue(value));
        print(EventType.ADD_NODE_ATTRIBUTE, args);
    }

    public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        Args args = argsPnP(null);
        args.put("sourceId", sourceId);
        args.put("timeId", Long.valueOf(timeId));
        args.put("nodeId", nodeId);
        args.put("attributeId", attribute);
        args.put("value", toStringValue(newValue));
        print(EventType.SET_NODE_ATTRIBUTE, args);
    }

    public void nodeAttributeRemoved(String sourceId, long timeId, String nodeId, String attribute)
    {
        Args args = argsPnP(null);
        args.put("sourceId", sourceId);
        args.put("timeId", Long.valueOf(timeId));
        args.put("nodeId", nodeId);
        args.put("attributeId", attribute);
        print(EventType.DEL_NODE_ATTRIBUTE, args);
    }

    public void edgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        Args args = argsPnP(null);
        args.put("sourceId", sourceId);
        args.put("timeId", Long.valueOf(timeId));
        args.put("edgeId", edgeId);
        args.put("source", fromNodeId);
        args.put("target", toNodeId);
        print(EventType.ADD_EDGE, args);
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
    {
        Args args = argsPnP(null);
        args.put("sourceId", sourceId);
        args.put("timeId", Long.valueOf(timeId));
        args.put("edgeId", edgeId);
        print(EventType.DEL_EDGE, args);
    }

    public void graphCleared(String sourceId, long timeId)
    {
        Args args = argsPnP(null);
        args.put("sourceId", sourceId);
        args.put("timeId", Long.valueOf(timeId));
        print(EventType.CLEAR, args);
    }

    public void nodeAdded(String sourceId, long timeId, String nodeId)
    {
        Args args = argsPnP(null);
        args.put("sourceId", sourceId);
        args.put("timeId", Long.valueOf(timeId));
        args.put("nodeId", nodeId);
        print(EventType.ADD_NODE, args);
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        Args args = argsPnP(null);
        args.put("sourceId", sourceId);
        args.put("timeId", Long.valueOf(timeId));
        args.put("nodeId", nodeId);
        print(EventType.DEL_NODE, args);
    }

    public void stepBegins(String sourceId, long timeId, double step)
    {
        Args args = argsPnP(null);
        args.put("sourceId", sourceId);
        args.put("timeId", Long.valueOf(timeId));
        args.put("step", Double.valueOf(step));
        print(EventType.STEP_BEGINS, args);
    }

    public static final String DEFAULT_AN_FORMAT = "%prefix%[%sourceId%:%timeId%] add node \"%nodeId%\"%suffix%";
    public static final String DEFAULT_CNA_FORMAT = "%prefix%[%sourceId%:%timeId%] set node \"%nodeId%\" +\"%attributeId%\"=%value%%suffix%";
    public static final String DEFAULT_CNC_FORMAT = "%prefix%[%sourceId%:%timeId%] set node \"%nodeId%\" \"%attributeId%\"=%value%%suffix%";
    public static final String DEFAULT_CNR_FORMAT = "%prefix%[%sourceId%:%timeId%] set node \"%nodeId%\" -\"%attributeId%\"%suffix%";
    public static final String DEFAULT_DN_FORMAT = "%prefix%[%sourceId%:%timeId%] remove node \"%nodeId%\"%suffix%";
    public static final String DEFAULT_AE_FORMAT = "%prefix%[%sourceId%:%timeId%] add edge \"%edgeId%\" : \"%source%\" -- \"%target%\"%suffix%";
    public static final String DEFAULT_CEA_FORMAT = "%prefix%[%sourceId%:%timeId%] set edge \"%edgeId%\" +\"%attributeId%\"=%value%%suffix%";
    public static final String DEFAULT_CEC_FORMAT = "%prefix%[%sourceId%:%timeId%] set edge \"%edgeId%\" \"%attributeId%\"=%value%%suffix%";
    public static final String DEFAULT_CER_FORMAT = "%prefix%[%sourceId%:%timeId%] set edge \"%edgeId%\" -\"%attributeId%\"%suffix%";
    public static final String DEFAULT_DE_FORMAT = "%prefix%[%sourceId%:%timeId%] remove edge \"%edgeId%\"%suffix%";
    public static final String DEFAULT_CGA_FORMAT = "%prefix%[%sourceId%:%timeId%] set +\"%attributeId%\"=%value%%suffix%";
    public static final String DEFAULT_CGC_FORMAT = "%prefix%[%sourceId%:%timeId%] set \"%attributeId%\"=%value%%suffix%";
    public static final String DEFAULT_CGR_FORMAT = "%prefix%[%sourceId%:%timeId%] set -\"%attributeId%\"%suffix%";
    public static final String DEFAULT_CL_FORMAT = "%prefix%[%sourceId%:%timeId%] clear%suffix%";
    public static final String DEFAULT_ST_FORMAT = "%prefix%[%sourceId%:%timeId%] step %step% begins%suffix%";
    protected boolean autoflush;
    protected final PrintStream out;
    protected final EnumMap formats;
    protected final EnumMap enable;
    private final Stack argsStack;
    protected String prefix;
    protected String suffix;
}

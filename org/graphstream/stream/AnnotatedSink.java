// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotatedSink.java

package org.graphstream.stream;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.EnumMap;
import java.util.HashMap;

// Referenced classes of package org.graphstream.stream:
//            Sink, SourceBase

public abstract class AnnotatedSink
    implements Sink
{
    private static class MethodMap extends HashMap
    {

        private static final long serialVersionUID = 0x171ac086f37556f1L;

        private MethodMap()
        {
        }

    }

    public static interface Bind
        extends Annotation
    {

        public abstract String value();

        public abstract SourceBase.ElementType type();
    }


    protected AnnotatedSink()
    {
        methods.put(SourceBase.ElementType.GRAPH, new MethodMap());
        methods.put(SourceBase.ElementType.EDGE, new MethodMap());
        methods.put(SourceBase.ElementType.NODE, new MethodMap());
        Method ms[] = getClass().getMethods();
        if(ms != null)
        {
            for(int i = 0; i < ms.length; i++)
            {
                Method m = ms[i];
                Bind b = (Bind)m.getAnnotation(org/graphstream/stream/AnnotatedSink$Bind);
                if(b != null)
                    ((MethodMap)methods.get(b.type())).put(b.value(), m);
            }

        }
    }

    private transient void invoke(Method m, Object args[])
    {
        try
        {
            m.invoke(this, args);
        }
        catch(IllegalArgumentException e)
        {
            e.printStackTrace();
        }
        catch(IllegalAccessException e)
        {
            e.printStackTrace();
        }
        catch(InvocationTargetException e)
        {
            e.printStackTrace();
        }
    }

    public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
    {
        Method m = (Method)((MethodMap)methods.get(SourceBase.ElementType.EDGE)).get(attribute);
        if(m != null)
            invoke(m, new Object[] {
                edgeId, attribute, value
            });
    }

    public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        Method m = (Method)((MethodMap)methods.get(SourceBase.ElementType.EDGE)).get(attribute);
        if(m != null)
            invoke(m, new Object[] {
                edgeId, attribute, newValue
            });
    }

    public void edgeAttributeRemoved(String sourceId, long timeId, String edgeId, String attribute)
    {
        Method m = (Method)((MethodMap)methods.get(SourceBase.ElementType.EDGE)).get(attribute);
        if(m != null)
            invoke(m, new Object[] {
                edgeId, attribute, null
            });
    }

    public void graphAttributeAdded(String sourceId, long timeId, String attribute, Object value)
    {
        Method m = (Method)((MethodMap)methods.get(SourceBase.ElementType.GRAPH)).get(attribute);
        if(m != null)
            invoke(m, new Object[] {
                attribute, value
            });
    }

    public void graphAttributeChanged(String sourceId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        Method m = (Method)((MethodMap)methods.get(SourceBase.ElementType.GRAPH)).get(attribute);
        if(m != null)
            invoke(m, new Object[] {
                attribute, newValue
            });
    }

    public void graphAttributeRemoved(String sourceId, long timeId, String attribute)
    {
        Method m = (Method)((MethodMap)methods.get(SourceBase.ElementType.GRAPH)).get(attribute);
        if(m != null)
            invoke(m, new Object[] {
                attribute, null
            });
    }

    public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
    {
        Method m = (Method)((MethodMap)methods.get(SourceBase.ElementType.NODE)).get(attribute);
        if(m != null)
            invoke(m, new Object[] {
                nodeId, attribute, value
            });
    }

    public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        Method m = (Method)((MethodMap)methods.get(SourceBase.ElementType.NODE)).get(attribute);
        if(m != null)
            invoke(m, new Object[] {
                nodeId, attribute, newValue
            });
    }

    public void nodeAttributeRemoved(String sourceId, long timeId, String nodeId, String attribute)
    {
        Method m = (Method)((MethodMap)methods.get(SourceBase.ElementType.NODE)).get(attribute);
        if(m != null)
            invoke(m, new Object[] {
                nodeId, attribute, null
            });
    }

    public void edgeAdded(String s, long l, String s1, String s2, String s3, boolean flag)
    {
    }

    public void edgeRemoved(String s, long l, String s1)
    {
    }

    public void graphCleared(String s, long l)
    {
    }

    public void nodeAdded(String s, long l, String s1)
    {
    }

    public void nodeRemoved(String s, long l, String s1)
    {
    }

    public void stepBegins(String s, long l, double d)
    {
    }

    private final EnumMap methods = new EnumMap(org/graphstream/stream/SourceBase$ElementType);
}

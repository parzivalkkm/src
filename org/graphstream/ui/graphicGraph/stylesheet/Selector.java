// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Selector.java

package org.graphstream.ui.graphicGraph.stylesheet;


public class Selector
{
    public static final class Type extends Enum
    {

        public static Type[] values()
        {
            return (Type[])$VALUES.clone();
        }

        public static Type valueOf(String name)
        {
            return (Type)Enum.valueOf(org/graphstream/ui/graphicGraph/stylesheet/Selector$Type, name);
        }

        public static final Type ANY;
        public static final Type GRAPH;
        public static final Type NODE;
        public static final Type EDGE;
        public static final Type SPRITE;
        private static final Type $VALUES[];

        static 
        {
            ANY = new Type("ANY", 0);
            GRAPH = new Type("GRAPH", 1);
            NODE = new Type("NODE", 2);
            EDGE = new Type("EDGE", 3);
            SPRITE = new Type("SPRITE", 4);
            $VALUES = (new Type[] {
                ANY, GRAPH, NODE, EDGE, SPRITE
            });
        }

        private Type(String s, int i)
        {
            super(s, i);
        }
    }


    public Selector(Type type)
    {
        this.type = type;
    }

    public Selector(Type type, String identifier, String clazz)
    {
        this.type = type;
        setId(identifier);
        setClass(clazz);
    }

    public Selector(String type)
    {
        if(type.equals("node"))
            this.type = Type.NODE;
        else
        if(type.equals("edge"))
            this.type = Type.EDGE;
        else
        if(type.equals("graph"))
            this.type = Type.GRAPH;
        else
        if(type.equals("sprite"))
            this.type = Type.SPRITE;
        else
            throw new RuntimeException((new StringBuilder()).append("invalid matcher type '").append(type).append("'").toString());
    }

    public Selector(Selector other)
    {
        type = other.type;
        setId(other.id);
        setClass(other.clazz);
    }

    public void setId(String id)
    {
        this.id = id;
    }

    public void setClass(String clazz)
    {
        this.clazz = clazz;
    }

    public void setPseudoClass(String pseudoClass)
    {
        this.pseudoClass = pseudoClass;
    }

    public Type getType()
    {
        return type;
    }

    public String getId()
    {
        return id;
    }

    public String getClazz()
    {
        return clazz;
    }

    public String getPseudoClass()
    {
        return pseudoClass;
    }

    public String toString()
    {
        return String.format("%s%s%s%s", new Object[] {
            type.toString(), id == null ? "" : String.format("#%s", new Object[] {
                id
            }), clazz == null ? "" : String.format(".%s", new Object[] {
                clazz
            }), pseudoClass == null ? "" : String.format(":%s", new Object[] {
                pseudoClass
            })
        });
    }

    public Type type;
    public String id;
    public String clazz;
    public String pseudoClass;
}

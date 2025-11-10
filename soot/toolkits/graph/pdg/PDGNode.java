// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PDGNode.java

package soot.toolkits.graph.pdg;

import java.util.ArrayList;
import java.util.List;
import soot.toolkits.graph.Block;

// Referenced classes of package soot.toolkits.graph.pdg:
//            IRegion

public class PDGNode
{
    public static final class Attribute extends Enum
    {

        public static Attribute[] values()
        {
            return (Attribute[])$VALUES.clone();
        }

        public static Attribute valueOf(String name)
        {
            return (Attribute)Enum.valueOf(soot/toolkits/graph/pdg/PDGNode$Attribute, name);
        }

        public static final Attribute NORMAL;
        public static final Attribute ENTRY;
        public static final Attribute CONDHEADER;
        public static final Attribute LOOPHEADER;
        private static final Attribute $VALUES[];

        static 
        {
            NORMAL = new Attribute("NORMAL", 0);
            ENTRY = new Attribute("ENTRY", 1);
            CONDHEADER = new Attribute("CONDHEADER", 2);
            LOOPHEADER = new Attribute("LOOPHEADER", 3);
            $VALUES = (new Attribute[] {
                NORMAL, ENTRY, CONDHEADER, LOOPHEADER
            });
        }

        private Attribute(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class Type extends Enum
    {

        public static Type[] values()
        {
            return (Type[])$VALUES.clone();
        }

        public static Type valueOf(String name)
        {
            return (Type)Enum.valueOf(soot/toolkits/graph/pdg/PDGNode$Type, name);
        }

        public static final Type REGION;
        public static final Type CFGNODE;
        private static final Type $VALUES[];

        static 
        {
            REGION = new Type("REGION", 0);
            CFGNODE = new Type("CFGNODE", 1);
            $VALUES = (new Type[] {
                REGION, CFGNODE
            });
        }

        private Type(String s, int i)
        {
            super(s, i);
        }
    }


    public PDGNode(Object obj, Type t)
    {
        m_node = null;
        m_dependents = new ArrayList();
        m_backDependents = new ArrayList();
        m_next = null;
        m_prev = null;
        m_attrib = Attribute.NORMAL;
        m_visited = false;
        m_node = obj;
        m_type = t;
    }

    public Type getType()
    {
        return m_type;
    }

    public void setType(Type t)
    {
        m_type = t;
    }

    public Object getNode()
    {
        return m_node;
    }

    public void setNext(PDGNode n)
    {
        m_next = n;
    }

    public PDGNode getNext()
    {
        return m_next;
    }

    public void setPrev(PDGNode n)
    {
        m_prev = n;
    }

    public PDGNode getPrev()
    {
        return m_prev;
    }

    public void setVisited(boolean v)
    {
        m_visited = v;
    }

    public boolean getVisited()
    {
        return m_visited;
    }

    public void setNode(Object obj)
    {
        m_node = obj;
    }

    public Attribute getAttrib()
    {
        return m_attrib;
    }

    public void setAttrib(Attribute a)
    {
        m_attrib = a;
    }

    public void addDependent(PDGNode node)
    {
        if(!m_dependents.contains(node))
            m_dependents.add(node);
    }

    public void addBackDependent(PDGNode node)
    {
        m_backDependents.add(node);
    }

    public void removeDependent(PDGNode node)
    {
        m_dependents.remove(node);
    }

    public List getDependents()
    {
        return m_dependents;
    }

    public List getBackDependets()
    {
        return m_backDependents;
    }

    public String toString()
    {
        String s = new String();
        s = (new StringBuilder()).append("Type: ").append(m_type != Type.REGION ? "CFGNODE: " : "REGION: ").toString();
        s = (new StringBuilder()).append(s).append(m_node).toString();
        return s;
    }

    public String toShortString()
    {
        String s = new String();
        s = (new StringBuilder()).append("Type: ").append(m_type != Type.REGION ? "CFGNODE: " : "REGION: ").toString();
        if(m_type == Type.REGION)
            s = (new StringBuilder()).append(s).append(((IRegion)m_node).getID()).toString();
        else
            s = (new StringBuilder()).append(s).append(((Block)m_node).toShortString()).toString();
        return s;
    }

    protected Type m_type;
    protected Object m_node;
    protected List m_dependents;
    protected List m_backDependents;
    protected PDGNode m_next;
    protected PDGNode m_prev;
    protected Attribute m_attrib;
    protected boolean m_visited;
}

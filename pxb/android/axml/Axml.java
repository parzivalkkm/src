// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Axml.java

package pxb.android.axml;

import java.util.*;

// Referenced classes of package pxb.android.axml:
//            AxmlVisitor, NodeVisitor

public class Axml extends AxmlVisitor
{
    public static class Ns
    {

        public void accept(AxmlVisitor visitor)
        {
            visitor.ns(prefix, uri, ln);
        }

        public int ln;
        public String prefix;
        public String uri;

        public Ns()
        {
        }
    }

    public static class Node extends NodeVisitor
    {
        public static class Text
        {

            public void accept(NodeVisitor nodeVisitor)
            {
                nodeVisitor.text(ln, text);
            }

            public int ln;
            public String text;

            public Text()
            {
            }
        }

        public static class Attr
        {

            public void accept(NodeVisitor nodeVisitor)
            {
                nodeVisitor.attr(ns, name, resourceId, type, value);
            }

            public String ns;
            public String name;
            public int resourceId;
            public int type;
            public Object value;

            public Attr()
            {
            }
        }


        public void accept(NodeVisitor nodeVisitor)
        {
            NodeVisitor nodeVisitor2 = nodeVisitor.child(ns, name);
            acceptB(nodeVisitor2);
            nodeVisitor2.end();
        }

        public void acceptB(NodeVisitor nodeVisitor)
        {
            if(text != null)
                text.accept(nodeVisitor);
            Attr a;
            for(Iterator iterator = attrs.iterator(); iterator.hasNext(); a.accept(nodeVisitor))
                a = (Attr)iterator.next();

            if(ln != null)
                nodeVisitor.line(ln.intValue());
            Node c;
            for(Iterator iterator1 = children.iterator(); iterator1.hasNext(); c.accept(nodeVisitor))
                c = (Node)iterator1.next();

        }

        public void attr(String ns, String name, int resourceId, int type, Object obj)
        {
            Attr attr = new Attr();
            attr.name = name;
            attr.ns = ns;
            attr.resourceId = resourceId;
            attr.type = type;
            attr.value = obj;
            attrs.add(attr);
        }

        public NodeVisitor child(String ns, String name)
        {
            Node node = new Node();
            node.name = name;
            node.ns = ns;
            children.add(node);
            return node;
        }

        public void line(int ln)
        {
            this.ln = Integer.valueOf(ln);
        }

        public void text(int lineNumber, String value)
        {
            Text text = new Text();
            text.ln = lineNumber;
            text.text = value;
            this.text = text;
        }

        public List attrs;
        public List children;
        public Integer ln;
        public String ns;
        public String name;
        public Text text;

        public Node()
        {
            attrs = new ArrayList();
            children = new ArrayList();
        }
    }


    public Axml()
    {
        firsts = new ArrayList();
        nses = new ArrayList();
    }

    public void accept(AxmlVisitor visitor)
    {
        Ns ns;
        for(Iterator iterator = nses.iterator(); iterator.hasNext(); ns.accept(visitor))
            ns = (Ns)iterator.next();

        Node first;
        for(Iterator iterator1 = firsts.iterator(); iterator1.hasNext(); first.accept(visitor))
            first = (Node)iterator1.next();

    }

    public NodeVisitor child(String ns, String name)
    {
        Node node = new Node();
        node.name = name;
        node.ns = ns;
        firsts.add(node);
        return node;
    }

    public void ns(String prefix, String uri, int ln)
    {
        Ns ns = new Ns();
        ns.prefix = prefix;
        ns.uri = uri;
        ns.ln = ln;
        nses.add(ns);
    }

    public List firsts;
    public List nses;
}

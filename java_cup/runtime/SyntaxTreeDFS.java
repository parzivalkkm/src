// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SyntaxTreeDFS.java

package java_cup.runtime;

import java.util.*;

// Referenced classes of package java_cup.runtime:
//            XMLElement

public class SyntaxTreeDFS
{
    public static abstract class AbstractVisitor
        implements Visitor
    {

        public abstract void defaultPre(XMLElement xmlelement, List list);

        public abstract void defaultPost(XMLElement xmlelement, List list);

        public void preVisit(XMLElement element)
        {
            ElementHandler handler = (ElementHandler)preMap.get(element.tagname);
            if(handler == null)
                defaultPre(element, element.getChildren());
            else
                handler.handle(element, element.getChildren());
        }

        public void postVisit(XMLElement element)
        {
            ElementHandler handler = (ElementHandler)postMap.get(element.tagname);
            if(handler == null)
                defaultPost(element, element.getChildren());
            else
                handler.handle(element, element.getChildren());
        }

        public void registerPreVisit(String s, ElementHandler h)
        {
            preMap.put(s, h);
        }

        public void registerPostVisit(String s, ElementHandler h)
        {
            postMap.put(s, h);
        }

        private HashMap preMap;
        private HashMap postMap;

        public AbstractVisitor()
        {
            preMap = new HashMap();
            postMap = new HashMap();
        }
    }

    public static interface ElementHandler
    {

        public abstract void handle(XMLElement xmlelement, List list);
    }

    public static interface Visitor
    {

        public abstract void preVisit(XMLElement xmlelement);

        public abstract void postVisit(XMLElement xmlelement);
    }


    public SyntaxTreeDFS()
    {
    }

    public static void dfs(XMLElement element, Visitor visitor)
    {
        visitor.preVisit(element);
        XMLElement el;
        for(Iterator iterator = element.getChildren().iterator(); iterator.hasNext(); dfs(el, visitor))
            el = (XMLElement)iterator.next();

        visitor.postVisit(element);
    }
}

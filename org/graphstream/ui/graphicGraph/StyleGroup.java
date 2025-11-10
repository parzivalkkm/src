// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StyleGroup.java

package org.graphstream.ui.graphicGraph;

import java.util.*;
import org.graphstream.graph.Element;
import org.graphstream.ui.graphicGraph.stylesheet.Rule;
import org.graphstream.ui.graphicGraph.stylesheet.Selector;
import org.graphstream.ui.graphicGraph.stylesheet.Style;

// Referenced classes of package org.graphstream.ui.graphicGraph:
//            GraphicElement, StyleGroupSet

public class StyleGroup extends Style
    implements Iterable
{
    protected class BulkIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return next != null;
        }

        public Element next()
        {
            Element e = next;
            boolean loop = true;
            next = null;
            while(loop && iterator.hasNext()) 
            {
                next = (Element)iterator.next();
                if(!elementIsDynamic(next) && !elementHasEvents(next))
                    loop = false;
                else
                    next = null;
            }
            return e;
        }

        public void remove()
        {
            throw new UnsupportedOperationException("this iterator does not allows removing elements");
        }

        public volatile Object next()
        {
            return next();
        }

        protected Iterator iterator;
        Element next;
        final StyleGroup this$0;

        public BulkIterator(Iterator iterator)
        {
            this$0 = StyleGroup.this;
            super();
            this.iterator = iterator;
            for(boolean loop = true; loop && iterator.hasNext();)
            {
                next = (Element)iterator.next();
                if(!elementHasEvents(next) && !elementIsDynamic(next))
                    loop = false;
                else
                    next = null;
            }

        }
    }

    protected class BulkElements
        implements Iterable
    {

        public Iterator iterator()
        {
            return new BulkIterator(elements.values().iterator());
        }

        final StyleGroup this$0;

        protected BulkElements()
        {
            this$0 = StyleGroup.this;
            super();
        }
    }

    public static class ElementEvents
    {

        public Element getElement()
        {
            return element;
        }

        public int eventCount()
        {
            if(events == null)
                return 0;
            else
                return events.length;
        }

        public String[] events()
        {
            return events;
        }

        public void activate()
        {
            group.activateEventsFor(element);
        }

        public void deactivate()
        {
            group.deactivateEvents();
        }

        protected void pushEvent(String event)
        {
            int n = events.length + 1;
            String e[] = new String[n];
            boolean found = false;
            for(int i = 0; i < events.length; i++)
                if(!events[i].equals(event))
                    e[i] = events[i];
                else
                    found = true;

            e[events.length] = event;
            if(!found)
                events = e;
        }

        protected void popEvent(String event)
        {
            if(events.length > 1)
            {
                String e[] = new String[events.length - 1];
                boolean found = false;
                int i = 0;
                int j = 0;
                for(; i < events.length; i++)
                    if(!events[i].equals(event))
                    {
                        if(j < e.length)
                            e[j++] = events[i];
                    } else
                    {
                        found = true;
                    }

                if(found)
                    events = e;
            } else
            if(events[0].equals(event))
                events = null;
        }

        public String toString()
        {
            StringBuilder builder = new StringBuilder();
            builder.append(String.format("%s events {", new Object[] {
                element.getId()
            }));
            String arr$[] = events;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                String event = arr$[i$];
                builder.append(String.format(" %s", new Object[] {
                    event
                }));
            }

            builder.append(" }");
            return builder.toString();
        }

        protected String events[];
        protected Element element;
        protected StyleGroup group;

        protected ElementEvents(Element element, StyleGroup group, String event)
        {
            this.element = element;
            this.group = group;
            events = new String[1];
            events[0] = event;
        }
    }


    public StyleGroup(String identifier, Collection rules, Element firstElement, StyleGroupSet.EventSet eventSet)
    {
        this.rules = new ArrayList();
        elements = new HashMap();
        bulkElements = new BulkElements();
        id = identifier;
        this.rules.addAll(rules);
        elements.put(firstElement.getId(), firstElement);
        values = null;
        this.eventSet = eventSet;
        Rule rule;
        for(Iterator i$ = rules.iterator(); i$.hasNext(); rule.addGroup(identifier))
            rule = (Rule)i$.next();

    }

    public String getId()
    {
        return id;
    }

    public org.graphstream.ui.graphicGraph.stylesheet.Selector.Type getType()
    {
        return ((Rule)rules.get(0)).selector.type;
    }

    public boolean hasDynamicElements()
    {
        return dynamicOnes != null && dynamicOnes.size() > 0;
    }

    public boolean hasEventElements()
    {
        return eventsFor != null && eventsFor.size() > 0;
    }

    public boolean elementHasEvents(Element element)
    {
        return eventsFor != null && eventsFor.containsKey(element);
    }

    public boolean elementIsDynamic(Element element)
    {
        return dynamicOnes != null && dynamicOnes.contains(element);
    }

    public transient Object getValue(String property, String events[])
    {
        int n = rules.size();
        if(events == null || events.length == 0)
            if(curEvents != null && curEvents.length > 0)
                events = curEvents;
            else
            if(eventSet.events != null && eventSet.events.length > 0)
                events = eventSet.events;
        for(int i = 1; i < n; i++)
        {
            Style style = ((Rule)rules.get(i)).getStyle();
            if(style.hasValue(property, events))
                return style.getValue(property, events);
        }

        return ((Rule)rules.get(0)).getStyle().getValue(property, events);
    }

    public boolean isEmpty()
    {
        return elements.isEmpty();
    }

    public boolean contains(String elementId)
    {
        return elements.containsKey(elementId);
    }

    public boolean contains(Element element)
    {
        return elements.containsKey(element.getId());
    }

    public Element getElement(String id)
    {
        return (Element)elements.get(id);
    }

    public int getElementCount()
    {
        return elements.size();
    }

    public Iterator getElementIterator()
    {
        return elements.values().iterator();
    }

    public Iterable elements()
    {
        return elements.values();
    }

    public Iterable bulkElements()
    {
        return bulkElements;
    }

    public Iterable elementsEvents()
    {
        return eventsFor.values();
    }

    public Iterable dynamicElements()
    {
        return dynamicOnes;
    }

    public Iterator iterator()
    {
        return elements.values().iterator();
    }

    public GraphicElement.SwingElementRenderer getRenderer(String id)
    {
        if(renderers != null)
            return (GraphicElement.SwingElementRenderer)renderers.get(id);
        else
            return null;
    }

    public ElementEvents getEventsFor(Element element)
    {
        if(eventsFor != null)
            return (ElementEvents)eventsFor.get(element);
        else
            return null;
    }

    public boolean isElementDynamic(Element element)
    {
        if(dynamicOnes != null)
            return dynamicOnes.contains(element);
        else
            return false;
    }

    public void addElement(Element element)
    {
        elements.put(element.getId(), element);
    }

    public Element removeElement(Element element)
    {
        if(eventsFor != null && eventsFor.containsKey(element))
            eventsFor.remove(element);
        if(dynamicOnes != null && dynamicOnes.contains(element))
            dynamicOnes.remove(element);
        return (Element)elements.remove(element.getId());
    }

    protected void pushEventFor(Element element, String event)
    {
        if(elements.containsKey(element.getId()))
        {
            if(eventsFor == null)
                eventsFor = new HashMap();
            ElementEvents evs = (ElementEvents)eventsFor.get(element);
            if(evs == null)
            {
                evs = new ElementEvents(element, this, event);
                eventsFor.put(element, evs);
            } else
            {
                evs.pushEvent(event);
            }
        }
    }

    protected void popEventFor(Element element, String event)
    {
        if(elements.containsKey(element.getId()))
        {
            ElementEvents evs = (ElementEvents)eventsFor.get(element);
            if(evs != null)
            {
                evs.popEvent(event);
                if(evs.eventCount() == 0)
                    eventsFor.remove(element);
            }
            if(eventsFor.isEmpty())
                eventsFor = null;
        }
    }

    public void activateEventsFor(Element element)
    {
        ElementEvents evs = (ElementEvents)eventsFor.get(element);
        if(evs != null && curEvents == null)
            curEvents = evs.events();
    }

    public void deactivateEvents()
    {
        curEvents = null;
    }

    protected void pushElementAsDynamic(Element element)
    {
        if(dynamicOnes == null)
            dynamicOnes = new HashSet();
        dynamicOnes.add(element);
    }

    protected void popElementAsDynamic(Element element)
    {
        dynamicOnes.remove(element);
        if(dynamicOnes.isEmpty())
            dynamicOnes = null;
    }

    public void release()
    {
        Rule rule;
        for(Iterator i$ = rules.iterator(); i$.hasNext(); rule.removeGroup(id))
            rule = (Rule)i$.next();

        elements.clear();
    }

    public void setValue(String property, Object value)
    {
        throw new RuntimeException("you cannot change the values of a style group.");
    }

    public void addRenderer(String id, GraphicElement.SwingElementRenderer renderer)
    {
        if(renderers == null)
            renderers = new HashMap();
        renderers.put(id, renderer);
    }

    public GraphicElement.SwingElementRenderer removeRenderer(String id)
    {
        return (GraphicElement.SwingElementRenderer)renderers.remove(id);
    }

    public String toString()
    {
        return toString(-1);
    }

    public String toString(int level)
    {
        StringBuilder builder = new StringBuilder();
        String prefix = "";
        String sprefix = "    ";
        for(int i = 0; i < level; i++)
            prefix = (new StringBuilder()).append(prefix).append(sprefix).toString();

        builder.append(String.format("%s%s%n", new Object[] {
            prefix, id
        }));
        builder.append(String.format("%s%sContains : ", new Object[] {
            prefix, sprefix
        }));
        Element element;
        for(Iterator i$ = elements.values().iterator(); i$.hasNext(); builder.append(String.format("%s ", new Object[] {
    element.getId()
})))
            element = (Element)i$.next();

        builder.append(String.format("%n%s%sStyle : ", new Object[] {
            prefix, sprefix
        }));
        Rule rule;
        for(Iterator i$ = rules.iterator(); i$.hasNext(); builder.append(String.format("%s ", new Object[] {
    rule.selector.toString()
})))
            rule = (Rule)i$.next();

        builder.append(String.format("%n", new Object[0]));
        return builder.toString();
    }

    protected String id;
    protected ArrayList rules;
    protected HashMap elements;
    protected StyleGroupSet.EventSet eventSet;
    protected HashMap eventsFor;
    protected HashSet dynamicOnes;
    protected String curEvents[];
    protected BulkElements bulkElements;
    public HashMap renderers;
}

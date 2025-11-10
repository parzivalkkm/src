// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StyleGroupSet.java

package org.graphstream.ui.graphicGraph;

import java.util.*;
import org.graphstream.graph.*;
import org.graphstream.ui.graphicGraph.stylesheet.Rule;
import org.graphstream.ui.graphicGraph.stylesheet.Selector;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.graphicGraph.stylesheet.StyleSheet;
import org.graphstream.ui.graphicGraph.stylesheet.StyleSheetListener;

// Referenced classes of package org.graphstream.ui.graphicGraph:
//            StyleGroup, GraphicSprite, StyleGroupListener

public class StyleGroupSet
    implements StyleSheetListener
{
    protected class GraphSet
        implements Iterable
    {

        public Iterator iterator()
        {
            return getGraphIterator();
        }

        final StyleGroupSet this$0;

        protected GraphSet()
        {
            this$0 = StyleGroupSet.this;
            super();
        }
    }

    protected class SpriteSet
        implements Iterable
    {

        public Iterator iterator()
        {
            return getSpriteIterator();
        }

        final StyleGroupSet this$0;

        protected SpriteSet()
        {
            this$0 = StyleGroupSet.this;
            super();
        }
    }

    protected class EdgeSet
        implements Iterable
    {

        public Iterator iterator()
        {
            return getEdgeIterator();
        }

        final StyleGroupSet this$0;

        protected EdgeSet()
        {
            this$0 = StyleGroupSet.this;
            super();
        }
    }

    protected class NodeSet
        implements Iterable
    {

        public Iterator iterator()
        {
            return getNodeIterator();
        }

        final StyleGroupSet this$0;

        protected NodeSet()
        {
            this$0 = StyleGroupSet.this;
            super();
        }
    }

    protected class ElementIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return elts.hasNext();
        }

        public Element next()
        {
            String eid = (String)elts.next();
            String gid = (String)elt2grp.get(eid);
            StyleGroup grp = (StyleGroup)groups.get(gid);
            return grp.getElement(eid);
        }

        public void remove()
        {
            throw new RuntimeException("remove not implemented in this iterator");
        }

        public volatile Object next()
        {
            return next();
        }

        protected Map elt2grp;
        protected Iterator elts;
        final StyleGroupSet this$0;

        public ElementIterator(Map elements2groups)
        {
            this$0 = StyleGroupSet.this;
            super();
            elt2grp = elements2groups;
            elts = elements2groups.keySet().iterator();
        }
    }

    public class ShadowSet
        implements Iterable
    {

        protected Iterator getIterator()
        {
            return shadowSet.iterator();
        }

        public Iterator iterator()
        {
            return getIterator();
        }

        protected void groupAdded(StyleGroup group)
        {
            if(group.getShadowMode() != org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.NONE)
                shadowSet.add(group);
        }

        protected void groupChanged(StyleGroup group)
        {
            if(group.getShadowMode() == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.NONE)
                shadowSet.remove(group);
            else
                shadowSet.add(group);
        }

        protected void groupRemoved(StyleGroup group)
        {
            shadowSet.remove(group);
        }

        protected void clear()
        {
            shadowSet.clear();
        }

        protected HashSet shadowSet;
        final StyleGroupSet this$0;

        public ShadowSet()
        {
            this$0 = StyleGroupSet.this;
            super();
            shadowSet = new HashSet();
        }
    }

    public class ZIndex
        implements Iterable
    {
        public class ZIndexIterator
            implements Iterator
        {

            protected void zapUntilACell()
            {
                for(; index < 256 && zIndex.get(index) == null; index++);
            }

            public boolean hasNext()
            {
                return index < 256;
            }

            public HashSet next()
            {
                if(hasNext())
                {
                    HashSet cell = (HashSet)zIndex.get(index);
                    index++;
                    zapUntilACell();
                    return cell;
                } else
                {
                    return null;
                }
            }

            public void remove()
            {
                throw new RuntimeException("This iterator does not support removal.");
            }

            public volatile Object next()
            {
                return next();
            }

            public int index;
            final ZIndex this$1;

            public ZIndexIterator()
            {
                this$1 = ZIndex.this;
                super();
                index = 0;
                zapUntilACell();
            }
        }


        protected void initZIndex()
        {
            zIndex.ensureCapacity(256);
            for(int i = 0; i < 256; i++)
                zIndex.add(null);

        }

        protected Iterator getIterator()
        {
            return new ZIndexIterator();
        }

        public Iterator iterator()
        {
            return getIterator();
        }

        protected void groupAdded(StyleGroup group)
        {
            int z = convertZ(group.getZIndex().intValue());
            if(zIndex.get(z) == null)
                zIndex.set(z, new HashSet());
            ((HashSet)zIndex.get(z)).add(group);
            reverseZIndex.put(group.getId(), Integer.valueOf(z));
        }

        protected void groupChanged(StyleGroup group)
        {
            int oldZ = ((Integer)reverseZIndex.get(group.getId())).intValue();
            int newZ = convertZ(group.getZIndex().intValue());
            if(oldZ != newZ)
            {
                HashSet map = (HashSet)zIndex.get(oldZ);
                if(map != null)
                {
                    map.remove(group);
                    reverseZIndex.remove(group.getId());
                    if(map.isEmpty())
                        zIndex.set(oldZ, null);
                }
                groupAdded(group);
            }
        }

        protected void groupRemoved(StyleGroup group)
        {
            int z = convertZ(group.getZIndex().intValue());
            HashSet map = (HashSet)zIndex.get(z);
            if(map != null)
            {
                map.remove(group);
                reverseZIndex.remove(group.getId());
                if(map.isEmpty())
                    zIndex.set(z, null);
            } else
            {
                throw new RuntimeException("Inconsistency in Z-index");
            }
        }

        public void clear()
        {
            zIndex.clear();
            reverseZIndex.clear();
            initZIndex();
        }

        protected int convertZ(int z)
        {
            if((z += 127) < 0)
                z = 0;
            else
            if(z > 255)
                z = 255;
            return z;
        }

        public String toString()
        {
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("Z index :%n", new Object[0]));
            for(int i = 0; i < 256; i++)
            {
                if(zIndex.get(i) == null)
                    continue;
                sb.append(String.format("    * %d -> ", new Object[] {
                    Integer.valueOf(i - 127)
                }));
                HashSet map = (HashSet)zIndex.get(i);
                StyleGroup g;
                for(Iterator i$ = map.iterator(); i$.hasNext(); sb.append(String.format("%s ", new Object[] {
        g.getId()
    })))
                    g = (StyleGroup)i$.next();

                sb.append(String.format("%n", new Object[0]));
            }

            return sb.toString();
        }

        public ArrayList zIndex;
        public HashMap reverseZIndex;
        final StyleGroupSet this$0;

        public ZIndex()
        {
            this$0 = StyleGroupSet.this;
            super();
            zIndex = new ArrayList();
            reverseZIndex = new HashMap();
            initZIndex();
        }
    }

    public class EventSet
    {

        public void pushEvent(String event)
        {
            eventSet.add(event);
            events = (String[])eventSet.toArray(events);
        }

        public void popEvent(String event)
        {
            int index = eventSet.lastIndexOf(event);
            if(index >= 0)
                eventSet.remove(index);
            events = (String[])eventSet.toArray(events);
        }

        public String[] getEvents()
        {
            return events;
        }

        public ArrayList eventSet;
        public String events[];
        final StyleGroupSet this$0;

        public EventSet()
        {
            this$0 = StyleGroupSet.this;
            super();
            eventSet = new ArrayList();
            events = new String[0];
        }
    }


    public StyleGroupSet(StyleSheet stylesheet)
    {
        nodeSet = new NodeSet();
        edgeSet = new EdgeSet();
        spriteSet = new SpriteSet();
        graphSet = new GraphSet();
        eventSet = new EventSet();
        zIndex = new ZIndex();
        shadow = new ShadowSet();
        removeEmptyGroups = true;
        listeners = new ArrayList();
        this.stylesheet = stylesheet;
        stylesheet.addListener(this);
    }

    public int getGroupCount()
    {
        return groups.size();
    }

    public StyleGroup getGroup(String groupId)
    {
        return (StyleGroup)groups.get(groupId);
    }

    public Iterator getGroupIterator()
    {
        return groups.values().iterator();
    }

    public Iterable groups()
    {
        return groups.values();
    }

    public Iterator getZIterator()
    {
        return zIndex.getIterator();
    }

    public Iterable zIndex()
    {
        return zIndex;
    }

    public Iterator getShadowIterator()
    {
        return shadow.getIterator();
    }

    public Iterable shadows()
    {
        return shadow;
    }

    public boolean containsNode(String id)
    {
        return byNodeIdGroups.containsKey(id);
    }

    public boolean containsEdge(String id)
    {
        return byEdgeIdGroups.containsKey(id);
    }

    public boolean containsSprite(String id)
    {
        return bySpriteIdGroups.containsKey(id);
    }

    public boolean containsGraph(String id)
    {
        return byGraphIdGroups.containsKey(id);
    }

    protected Element getElement(String id, Map elt2grp)
    {
        String gid = (String)elt2grp.get(id);
        if(gid != null)
        {
            StyleGroup group = (StyleGroup)groups.get(gid);
            return group.getElement(id);
        } else
        {
            return null;
        }
    }

    public Node getNode(String id)
    {
        return (Node)getElement(id, byNodeIdGroups);
    }

    public Edge getEdge(String id)
    {
        return (Edge)getElement(id, byEdgeIdGroups);
    }

    public GraphicSprite getSprite(String id)
    {
        return (GraphicSprite)getElement(id, bySpriteIdGroups);
    }

    public Graph getGraph(String id)
    {
        return (Graph)getElement(id, byGraphIdGroups);
    }

    public int getNodeCount()
    {
        return byNodeIdGroups.size();
    }

    public int getEdgeCount()
    {
        return byEdgeIdGroups.size();
    }

    public int getSpriteCount()
    {
        return bySpriteIdGroups.size();
    }

    public Iterator getNodeIterator()
    {
        return new ElementIterator(byNodeIdGroups);
    }

    public Iterator getGraphIterator()
    {
        return new ElementIterator(byGraphIdGroups);
    }

    public Iterable nodes()
    {
        return nodeSet;
    }

    public Iterable graphs()
    {
        return graphSet;
    }

    public Iterator getEdgeIterator()
    {
        return new ElementIterator(byEdgeIdGroups);
    }

    public Iterable edges()
    {
        return edgeSet;
    }

    public Iterator getSpriteIterator()
    {
        return new ElementIterator(bySpriteIdGroups);
    }

    public Iterable sprites()
    {
        return spriteSet;
    }

    public String getElementGroup(Element element)
    {
        if(element instanceof Node)
            return (String)byNodeIdGroups.get(element.getId());
        if(element instanceof Edge)
            return (String)byEdgeIdGroups.get(element.getId());
        if(element instanceof GraphicSprite)
            return (String)bySpriteIdGroups.get(element.getId());
        if(element instanceof Graph)
            return (String)byGraphIdGroups.get(element.getId());
        else
            throw new RuntimeException("What ?");
    }

    public StyleGroup getStyleForElement(Element element)
    {
        String gid = getElementGroup(element);
        return (StyleGroup)groups.get(gid);
    }

    public StyleGroup getStyleFor(Node node)
    {
        String gid = (String)byNodeIdGroups.get(node.getId());
        return (StyleGroup)groups.get(gid);
    }

    public StyleGroup getStyleFor(Edge edge)
    {
        String gid = (String)byEdgeIdGroups.get(edge.getId());
        return (StyleGroup)groups.get(gid);
    }

    public StyleGroup getStyleFor(GraphicSprite sprite)
    {
        String gid = (String)bySpriteIdGroups.get(sprite.getId());
        return (StyleGroup)groups.get(gid);
    }

    public StyleGroup getStyleFor(Graph graph)
    {
        String gid = (String)byGraphIdGroups.get(graph.getId());
        return (StyleGroup)groups.get(gid);
    }

    public boolean areEmptyGroupRemoved()
    {
        return removeEmptyGroups;
    }

    public ZIndex getZIndex()
    {
        return zIndex;
    }

    public ShadowSet getShadowSet()
    {
        return shadow;
    }

    public void release()
    {
        stylesheet.removeListener(this);
    }

    public void clear()
    {
        byEdgeIdGroups.clear();
        byNodeIdGroups.clear();
        bySpriteIdGroups.clear();
        byGraphIdGroups.clear();
        groups.clear();
        zIndex.clear();
        shadow.clear();
    }

    public void setRemoveEmptyGroups(boolean on)
    {
        if(!removeEmptyGroups && on)
        {
            Iterator i = groups.values().iterator();
            do
            {
                if(!i.hasNext())
                    break;
                StyleGroup g = (StyleGroup)i.next();
                if(g.isEmpty())
                    i.remove();
            } while(true);
        }
        removeEmptyGroups = on;
    }

    protected StyleGroup addGroup(String id, ArrayList rules, Element firstElement)
    {
        StyleGroup group = new StyleGroup(id, rules, firstElement, eventSet);
        groups.put(id, group);
        zIndex.groupAdded(group);
        shadow.groupAdded(group);
        return group;
    }

    protected void removeGroup(StyleGroup group)
    {
        zIndex.groupRemoved(group);
        shadow.groupRemoved(group);
        groups.remove(group.getId());
        group.release();
    }

    public StyleGroup addElement(Element element)
    {
        StyleGroup group = addElement_(element);
        StyleGroupListener listener;
        for(Iterator i$ = listeners.iterator(); i$.hasNext(); listener.elementStyleChanged(element, null, group))
            listener = (StyleGroupListener)i$.next();

        return group;
    }

    protected StyleGroup addElement_(Element element)
    {
        ArrayList rules = stylesheet.getRulesFor(element);
        String gid = stylesheet.getStyleGroupIdFor(element, rules);
        StyleGroup group = (StyleGroup)groups.get(gid);
        if(group == null)
            group = addGroup(gid, rules, element);
        else
            group.addElement(element);
        addElementToReverseSearch(element, gid);
        return group;
    }

    public void removeElement(Element element)
    {
        String gid = getElementGroup(element);
        if(null == gid)
            return;
        StyleGroup group = (StyleGroup)groups.get(gid);
        if(group != null)
        {
            group.removeElement(element);
            removeElementFromReverseSearch(element);
            if(removeEmptyGroups && group.isEmpty())
                removeGroup(group);
        }
    }

    public void checkElementStyleGroup(Element element)
    {
        StyleGroup oldGroup = getGroup(getElementGroup(element));
        boolean isDyn = false;
        StyleGroup.ElementEvents events = null;
        if(oldGroup != null)
        {
            isDyn = oldGroup.isElementDynamic(element);
            events = oldGroup.getEventsFor(element);
        }
        removeElement(element);
        addElement_(element);
        StyleGroup newGroup = getGroup(getElementGroup(element));
        if(newGroup != null && events != null)
        {
            String arr$[] = events.events;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                String event = arr$[i$];
                pushEventFor(element, event);
            }

        }
        StyleGroupListener listener;
        for(Iterator i$ = listeners.iterator(); i$.hasNext(); listener.elementStyleChanged(element, oldGroup, newGroup))
            listener = (StyleGroupListener)i$.next();

        if(newGroup != null && isDyn)
            newGroup.pushElementAsDynamic(element);
    }

    protected void addElementToReverseSearch(Element element, String groupId)
    {
        if(element instanceof Node)
            byNodeIdGroups.put(element.getId(), groupId);
        else
        if(element instanceof Edge)
            byEdgeIdGroups.put(element.getId(), groupId);
        else
        if(element instanceof GraphicSprite)
            bySpriteIdGroups.put(element.getId(), groupId);
        else
        if(element instanceof Graph)
            byGraphIdGroups.put(element.getId(), groupId);
        else
            throw new RuntimeException("What ?");
    }

    protected void removeElementFromReverseSearch(Element element)
    {
        if(element instanceof Node)
            byNodeIdGroups.remove(element.getId());
        else
        if(element instanceof Edge)
            byEdgeIdGroups.remove(element.getId());
        else
        if(element instanceof GraphicSprite)
            bySpriteIdGroups.remove(element.getId());
        else
        if(element instanceof Graph)
            byGraphIdGroups.remove(element.getId());
        else
            throw new RuntimeException("What ?");
    }

    public void pushEvent(String event)
    {
        eventSet.pushEvent(event);
    }

    public void pushEventFor(Element element, String event)
    {
        StyleGroup group = getGroup(getElementGroup(element));
        if(group != null)
            group.pushEventFor(element, event);
    }

    public void popEvent(String event)
    {
        eventSet.popEvent(event);
    }

    public void popEventFor(Element element, String event)
    {
        StyleGroup group = getGroup(getElementGroup(element));
        if(group != null)
            group.popEventFor(element, event);
    }

    public void pushElementAsDynamic(Element element)
    {
        StyleGroup group = getGroup(getElementGroup(element));
        if(group != null)
            group.pushElementAsDynamic(element);
    }

    public void popElementAsDynamic(Element element)
    {
        StyleGroup group = getGroup(getElementGroup(element));
        if(group != null)
            group.popElementAsDynamic(element);
    }

    public void addListener(StyleGroupListener listener)
    {
        listeners.add(listener);
    }

    public void removeListener(StyleGroupListener listener)
    {
        int index = listeners.lastIndexOf(listener);
        if(index >= 0)
            listeners.remove(index);
    }

    public void styleAdded(Rule oldRule, Rule newRule)
    {
        if(oldRule == null)
            checkForNewStyle(newRule);
        else
            checkZIndexAndShadow(oldRule, newRule);
    }

    public void styleSheetCleared()
    {
        ArrayList elements = new ArrayList();
        Element element;
        for(Iterator i$ = graphs().iterator(); i$.hasNext(); elements.add(element))
            element = (Element)i$.next();

        Element element;
        for(Iterator i$ = nodes().iterator(); i$.hasNext(); elements.add(element))
            element = (Element)i$.next();

        Element element;
        for(Iterator i$ = edges().iterator(); i$.hasNext(); elements.add(element))
            element = (Element)i$.next();

        Element element;
        for(Iterator i$ = sprites().iterator(); i$.hasNext(); elements.add(element))
            element = (Element)i$.next();

        clear();
        Element element;
        for(Iterator i$ = elements.iterator(); i$.hasNext(); removeElement(element))
            element = (Element)i$.next();

        Element element;
        for(Iterator i$ = elements.iterator(); i$.hasNext(); addElement(element))
            element = (Element)i$.next();

    }

    protected void checkZIndexAndShadow(Rule oldRule, Rule newRule)
    {
        if(oldRule != null)
            if(oldRule.selector.getId() != null || oldRule.selector.getClazz() != null)
            {
                if(oldRule.getGroups() != null)
                {
                    Iterator i$ = oldRule.getGroups().iterator();
                    do
                    {
                        if(!i$.hasNext())
                            break;
                        String s = (String)i$.next();
                        StyleGroup group = (StyleGroup)groups.get(s);
                        if(group != null)
                        {
                            zIndex.groupChanged(group);
                            shadow.groupChanged(group);
                        }
                    } while(true);
                }
            } else
            {
                org.graphstream.ui.graphicGraph.stylesheet.Selector.Type type = oldRule.selector.type;
                Iterator i$ = groups.values().iterator();
                do
                {
                    if(!i$.hasNext())
                        break;
                    StyleGroup group = (StyleGroup)i$.next();
                    if(group.getType() == type)
                    {
                        zIndex.groupChanged(group);
                        shadow.groupChanged(group);
                    }
                } while(true);
            }
    }

    protected void checkForNewStyle(Rule newRule)
    {
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[];

            static 
            {
                $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type = new int[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.values().length];
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.GRAPH.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.NODE.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.EDGE.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.SPRITE.ordinal()] = 4;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.ANY.ordinal()] = 5;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.Selector.Type[newRule.selector.type.ordinal()])
        {
        case 1: // '\001'
            if(newRule.selector.getId() != null)
                checkForNewIdStyle(newRule, byGraphIdGroups);
            else
                checkForNewStyle(newRule, byGraphIdGroups);
            break;

        case 2: // '\002'
            if(newRule.selector.getId() != null)
                checkForNewIdStyle(newRule, byNodeIdGroups);
            else
                checkForNewStyle(newRule, byNodeIdGroups);
            break;

        case 3: // '\003'
            if(newRule.selector.getId() != null)
                checkForNewIdStyle(newRule, byEdgeIdGroups);
            else
                checkForNewStyle(newRule, byEdgeIdGroups);
            break;

        case 4: // '\004'
            if(newRule.selector.getId() != null)
                checkForNewIdStyle(newRule, bySpriteIdGroups);
            else
                checkForNewStyle(newRule, bySpriteIdGroups);
            break;

        case 5: // '\005'
        default:
            throw new RuntimeException("What ?");
        }
    }

    protected void checkForNewIdStyle(Rule newRule, Map elt2grp)
    {
        Element element = getElement(newRule.selector.getId(), elt2grp);
        if(element != null)
            checkElementStyleGroup(element);
    }

    protected void checkForNewStyle(Rule newRule, Map elt2grp)
    {
        Collection elementsToCheck = new ArrayList();
        String eltId;
        for(Iterator i$ = elt2grp.keySet().iterator(); i$.hasNext(); elementsToCheck.add(getElement(eltId, elt2grp)))
            eltId = (String)i$.next();

        Element element;
        for(Iterator i$ = elementsToCheck.iterator(); i$.hasNext(); checkElementStyleGroup(element))
            element = (Element)i$.next();

    }

    public String toString()
    {
        StringBuilder builder = new StringBuilder();
        builder.append(String.format("Style groups (%d) :%n", new Object[] {
            Integer.valueOf(groups.size())
        }));
        for(Iterator i$ = groups.values().iterator(); i$.hasNext(); builder.append(String.format("%n", new Object[0])))
        {
            StyleGroup group = (StyleGroup)i$.next();
            builder.append(group.toString(1));
        }

        return builder.toString();
    }

    protected StyleSheet stylesheet;
    protected final Map groups = new TreeMap();
    protected final Map byNodeIdGroups = new TreeMap();
    protected final Map byEdgeIdGroups = new TreeMap();
    protected final Map bySpriteIdGroups = new TreeMap();
    protected final Map byGraphIdGroups = new TreeMap();
    protected NodeSet nodeSet;
    protected EdgeSet edgeSet;
    protected SpriteSet spriteSet;
    protected GraphSet graphSet;
    protected EventSet eventSet;
    protected ZIndex zIndex;
    protected ShadowSet shadow;
    protected boolean removeEmptyGroups;
    protected ArrayList listeners;
}

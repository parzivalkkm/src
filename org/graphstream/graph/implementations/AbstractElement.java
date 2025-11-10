// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractElement.java

package org.graphstream.graph.implementations;

import java.util.*;
import org.graphstream.graph.*;

public abstract class AbstractElement
    implements Element
{
    public static final class AttributeChangeEvent extends Enum
    {

        public static AttributeChangeEvent[] values()
        {
            return (AttributeChangeEvent[])$VALUES.clone();
        }

        public static AttributeChangeEvent valueOf(String name)
        {
            return (AttributeChangeEvent)Enum.valueOf(org/graphstream/graph/implementations/AbstractElement$AttributeChangeEvent, name);
        }

        public static final AttributeChangeEvent ADD;
        public static final AttributeChangeEvent CHANGE;
        public static final AttributeChangeEvent REMOVE;
        private static final AttributeChangeEvent $VALUES[];

        static 
        {
            ADD = new AttributeChangeEvent("ADD", 0);
            CHANGE = new AttributeChangeEvent("CHANGE", 1);
            REMOVE = new AttributeChangeEvent("REMOVE", 2);
            $VALUES = (new AttributeChangeEvent[] {
                ADD, CHANGE, REMOVE
            });
        }

        private AttributeChangeEvent(String s, int i)
        {
            super(s, i);
        }
    }


    public AbstractElement(String id)
    {
        attributes = null;
        attributesBeingRemoved = null;
        if(!$assertionsDisabled && id == null)
        {
            throw new AssertionError("Graph elements cannot have a null identifier");
        } else
        {
            this.id = id;
            return;
        }
    }

    public String getId()
    {
        return id;
    }

    public int getIndex()
    {
        return index;
    }

    protected void setIndex(int index)
    {
        this.index = index;
    }

    protected abstract boolean nullAttributesAreErrors();

    protected abstract void attributeChanged(AttributeChangeEvent attributechangeevent, String s, Object obj, Object obj1);

    public Object getAttribute(String key)
    {
        if(attributes != null)
        {
            Object value = attributes.get(key);
            if(value != null)
                return value;
        }
        if(nullAttributesAreErrors())
            throw new NullAttributeException(key);
        else
            return null;
    }

    public transient Object getFirstAttributeOf(String keys[])
    {
        Object o = null;
        if(attributes != null)
        {
            String arr$[] = keys;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                String key = arr$[i$];
                o = attributes.get(key);
                if(o != null)
                    return o;
            }

        }
        if(o == null && nullAttributesAreErrors())
            throw new NullAttributeException();
        else
            return o;
    }

    public Object getAttribute(String key, Class clazz)
    {
        if(attributes != null)
        {
            Object o = attributes.get(key);
            if(o != null && clazz.isInstance(o))
                return o;
        }
        if(nullAttributesAreErrors())
            throw new NullAttributeException(key);
        else
            return null;
    }

    public transient Object getFirstAttributeOf(Class clazz, String keys[])
    {
        Object o = null;
        if(attributes == null)
            return null;
        String arr$[] = keys;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            String key = arr$[i$];
            o = attributes.get(key);
            if(o != null && clazz.isInstance(o))
                return o;
        }

        if(nullAttributesAreErrors())
            throw new NullAttributeException();
        else
            return null;
    }

    public String getLabel(String key)
    {
        if(attributes != null)
        {
            Object o = attributes.get(key);
            if(o != null && (o instanceof CharSequence))
                return o.toString();
        }
        if(nullAttributesAreErrors())
            throw new NullAttributeException(key);
        else
            return null;
    }

    public double getNumber(String key)
    {
        if(attributes != null)
        {
            Object o = attributes.get(key);
            if(o != null)
            {
                if(o instanceof Number)
                    return ((Number)o).doubleValue();
                if(o instanceof String)
                    try
                    {
                        return Double.parseDouble((String)o);
                    }
                    catch(NumberFormatException e) { }
                else
                if(o instanceof CharSequence)
                    try
                    {
                        return Double.parseDouble(((CharSequence)o).toString());
                    }
                    catch(NumberFormatException e) { }
            }
        }
        if(nullAttributesAreErrors())
            throw new NullAttributeException(key);
        else
            return (0.0D / 0.0D);
    }

    public ArrayList getVector(String key)
    {
        if(attributes != null)
        {
            Object o = attributes.get(key);
            if(o != null && (o instanceof ArrayList))
                return (ArrayList)o;
        }
        if(nullAttributesAreErrors())
            throw new NullAttributeException(key);
        else
            return null;
    }

    public Object[] getArray(String key)
    {
        if(attributes != null)
        {
            Object o = attributes.get(key);
            if(o != null && (o instanceof Object[]))
                return (Object[])(Object[])o;
        }
        if(nullAttributesAreErrors())
            throw new NullAttributeException(key);
        else
            return null;
    }

    public HashMap getHash(String key)
    {
        if(attributes != null)
        {
            Object o = attributes.get(key);
            if(o != null)
            {
                if(o instanceof HashMap)
                    return (HashMap)o;
                if(o instanceof CompoundAttribute)
                    return ((CompoundAttribute)o).toHashMap();
            }
        }
        if(nullAttributesAreErrors())
            throw new NullAttributeException(key);
        else
            return null;
    }

    public boolean hasAttribute(String key)
    {
        if(attributes != null)
            return attributes.containsKey(key);
        else
            return false;
    }

    public boolean hasAttribute(String key, Class clazz)
    {
        if(attributes != null)
        {
            Object o = attributes.get(key);
            if(o != null)
                return clazz.isInstance(o);
        }
        return false;
    }

    public boolean hasLabel(String key)
    {
        if(attributes != null)
        {
            Object o = attributes.get(key);
            if(o != null)
                return o instanceof CharSequence;
        }
        return false;
    }

    public boolean hasNumber(String key)
    {
        if(attributes != null)
        {
            Object o = attributes.get(key);
            if(o != null)
                return o instanceof Number;
        }
        return false;
    }

    public boolean hasVector(String key)
    {
        if(attributes != null)
        {
            Object o = attributes.get(key);
            if(o != null && (o instanceof ArrayList))
                return true;
        }
        return false;
    }

    public boolean hasArray(String key)
    {
        if(attributes != null)
        {
            Object o = attributes.get(key);
            if(o != null && (o instanceof Object[]))
                return true;
        }
        return false;
    }

    public boolean hasHash(String key)
    {
        if(attributes != null)
        {
            Object o = attributes.get(key);
            if(o != null && ((o instanceof HashMap) || (o instanceof CompoundAttribute)))
                return true;
        }
        return false;
    }

    public Iterator getAttributeKeyIterator()
    {
        if(attributes != null)
            return attributes.keySet().iterator();
        else
            return null;
    }

    public Iterable getEachAttributeKey()
    {
        return getAttributeKeySet();
    }

    public Collection getAttributeKeySet()
    {
        if(attributes != null)
            return Collections.unmodifiableCollection(attributes.keySet());
        else
            return Collections.emptySet();
    }

    public String toString()
    {
        return id;
    }

    public int getAttributeCount()
    {
        if(attributes != null)
            return attributes.size();
        else
            return 0;
    }

    public void clearAttributes()
    {
        if(attributes != null)
        {
            java.util.Map.Entry entry;
            for(Iterator i$ = attributes.entrySet().iterator(); i$.hasNext(); attributeChanged(AttributeChangeEvent.REMOVE, (String)entry.getKey(), entry.getValue(), null))
                entry = (java.util.Map.Entry)i$.next();

            attributes.clear();
        }
    }

    protected void clearAttributesWithNoEvent()
    {
        if(attributes != null)
            attributes.clear();
    }

    public transient void addAttribute(String attribute, Object values[])
    {
        if(attributes == null)
            attributes = new HashMap(1);
        Object value;
        if(values.length == 0)
            value = Boolean.valueOf(true);
        else
        if(values.length == 1)
            value = values[0];
        else
            value = ((Object) (values));
        AttributeChangeEvent event = AttributeChangeEvent.ADD;
        if(attributes.containsKey(attribute))
            event = AttributeChangeEvent.CHANGE;
        Object oldValue = attributes.put(attribute, value);
        attributeChanged(event, attribute, oldValue, value);
    }

    public transient void changeAttribute(String attribute, Object values[])
    {
        addAttribute(attribute, values);
    }

    public transient void setAttribute(String attribute, Object values[])
    {
        addAttribute(attribute, values);
    }

    public void addAttributes(Map attributes)
    {
        if(this.attributes == null)
            this.attributes = new HashMap(attributes.size());
        Iterator i = attributes.keySet().iterator();
        for(Iterator j = attributes.values().iterator(); i.hasNext() && j.hasNext(); addAttribute((String)i.next(), new Object[] {
    j.next()
}));
    }

    public void removeAttribute(String attribute)
    {
        if(attributes != null)
        {
            if(attributesBeingRemoved == null)
                attributesBeingRemoved = new ArrayList();
            if(attributes.containsKey(attribute) && !attributesBeingRemoved.contains(attribute))
            {
                attributesBeingRemoved.add(attribute);
                attributeChanged(AttributeChangeEvent.REMOVE, attribute, attributes.get(attribute), null);
                attributesBeingRemoved.remove(attributesBeingRemoved.size() - 1);
                attributes.remove(attribute);
            }
        }
    }

    public volatile CharSequence getLabel(String x0)
    {
        return getLabel(x0);
    }

    protected final String id;
    private int index;
    protected HashMap attributes;
    protected ArrayList attributesBeingRemoved;
    static final boolean $assertionsDisabled = !org/graphstream/graph/implementations/AbstractElement.desiredAssertionStatus();

}

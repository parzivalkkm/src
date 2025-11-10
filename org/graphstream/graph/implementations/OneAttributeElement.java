// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OneAttributeElement.java

package org.graphstream.graph.implementations;

import java.util.*;
import org.graphstream.graph.Element;

public abstract class OneAttributeElement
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
            return (AttributeChangeEvent)Enum.valueOf(org/graphstream/graph/implementations/OneAttributeElement$AttributeChangeEvent, name);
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


    public OneAttributeElement(String id)
    {
        attribute = null;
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

    public Object getAttribute(String key)
    {
        return attribute;
    }

    public transient Object getFirstAttributeOf(String keys[])
    {
        return attribute;
    }

    public Object getAttribute(String key, Class clazz)
    {
        return attribute;
    }

    public transient Object getFirstAttributeOf(Class clazz, String keys[])
    {
        return attribute;
    }

    public CharSequence getLabel(String key)
    {
        if(attribute != null && (attribute instanceof CharSequence))
            return (CharSequence)attribute;
        else
            return null;
    }

    public double getNumber(String key)
    {
        if(attribute != null && (attribute instanceof Number))
            return ((Number)attribute).doubleValue();
        else
            return (0.0D / 0.0D);
    }

    public ArrayList getVector(String key)
    {
        if(attribute != null && (attribute instanceof ArrayList))
            return (ArrayList)attribute;
        else
            return null;
    }

    public boolean hasAttribute(String key)
    {
        return true;
    }

    public boolean hasAttribute(String key, Class clazz)
    {
        if(attribute != null)
            return clazz.isInstance(attribute);
        else
            return false;
    }

    public boolean hasLabel(String key)
    {
        if(attribute != null)
            return attribute instanceof CharSequence;
        else
            return false;
    }

    public boolean hasNumber(String key)
    {
        if(attribute != null)
            return attribute instanceof Number;
        else
            return false;
    }

    public boolean hasVector(String key)
    {
        return attribute != null && (attribute instanceof ArrayList);
    }

    public Iterator getAttributeKeyIterator()
    {
        return null;
    }

    public Map getAttributeMap()
    {
        return null;
    }

    public String toString()
    {
        return id;
    }

    public void clearAttributes()
    {
        attribute = null;
    }

    public void addAttribute(String attribute, Object value)
    {
        this.attribute = value;
    }

    public void changeAttribute(String attribute, Object value)
    {
        addAttribute(attribute, value);
    }

    public void addAttributes(Map attributes)
    {
        if(attributes.size() >= 1)
            addAttribute("", attributes.get(attributes.keySet().toArray()[0]));
    }

    public void removeAttribute(String attribute)
    {
        this.attribute = null;
    }

    protected abstract void attributeChanged(String s, long l, String s1, AttributeChangeEvent attributechangeevent, Object obj, Object obj1);

    protected String id;
    Object attribute;
    static final boolean $assertionsDisabled = !org/graphstream/graph/implementations/OneAttributeElement.desiredAssertionStatus();

}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseRepresenter.java

package org.yaml.snakeyaml.representer;

import java.util.*;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.introspector.PropertyUtils;
import org.yaml.snakeyaml.nodes.*;

// Referenced classes of package org.yaml.snakeyaml.representer:
//            Represent

public abstract class BaseRepresenter
{

    public BaseRepresenter()
    {
        defaultScalarStyle = null;
        defaultFlowStyle = org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO;
        explicitPropertyUtils = false;
    }

    public Node represent(Object data)
    {
        Node node = representData(data);
        representedObjects.clear();
        objectToRepresent = null;
        return node;
    }

    protected final Node representData(Object data)
    {
        objectToRepresent = data;
        Node node;
        if(representedObjects.containsKey(objectToRepresent))
        {
            node = (Node)representedObjects.get(objectToRepresent);
            return node;
        }
        if(data == null)
        {
            node = nullRepresenter.representData(null);
            return node;
        }
        Class clazz = data.getClass();
        if(representers.containsKey(clazz))
        {
            Represent representer = (Represent)representers.get(clazz);
            node = representer.representData(data);
        } else
        {
            for(Iterator iterator = multiRepresenters.keySet().iterator(); iterator.hasNext();)
            {
                Class repr = (Class)iterator.next();
                if(repr != null && repr.isInstance(data))
                {
                    Represent representer = (Represent)multiRepresenters.get(repr);
                    node = representer.representData(data);
                    return node;
                }
            }

            if(multiRepresenters.containsKey(null))
            {
                Represent representer = (Represent)multiRepresenters.get(null);
                node = representer.representData(data);
            } else
            {
                Represent representer = (Represent)representers.get(null);
                node = representer.representData(data);
            }
        }
        return node;
    }

    protected Node representScalar(Tag tag, String value, org.yaml.snakeyaml.DumperOptions.ScalarStyle style)
    {
        if(style == null)
            style = defaultScalarStyle;
        Node node = new ScalarNode(tag, value, null, null, style);
        return node;
    }

    protected Node representScalar(Tag tag, String value)
    {
        return representScalar(tag, value, null);
    }

    protected Node representSequence(Tag tag, Iterable sequence, org.yaml.snakeyaml.DumperOptions.FlowStyle flowStyle)
    {
        int size = 10;
        if(sequence instanceof List)
            size = ((List)sequence).size();
        List value = new ArrayList(size);
        SequenceNode node = new SequenceNode(tag, value, flowStyle);
        representedObjects.put(objectToRepresent, node);
        org.yaml.snakeyaml.DumperOptions.FlowStyle bestStyle = org.yaml.snakeyaml.DumperOptions.FlowStyle.FLOW;
        Node nodeItem;
        for(Iterator iterator = sequence.iterator(); iterator.hasNext(); value.add(nodeItem))
        {
            Object item = iterator.next();
            nodeItem = representData(item);
            if(!(nodeItem instanceof ScalarNode) || !((ScalarNode)nodeItem).isPlain())
                bestStyle = org.yaml.snakeyaml.DumperOptions.FlowStyle.BLOCK;
        }

        if(flowStyle == org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO)
            if(defaultFlowStyle != org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO)
                node.setFlowStyle(defaultFlowStyle);
            else
                node.setFlowStyle(bestStyle);
        return node;
    }

    protected Node representMapping(Tag tag, Map mapping, org.yaml.snakeyaml.DumperOptions.FlowStyle flowStyle)
    {
        List value = new ArrayList(mapping.size());
        MappingNode node = new MappingNode(tag, value, flowStyle);
        representedObjects.put(objectToRepresent, node);
        org.yaml.snakeyaml.DumperOptions.FlowStyle bestStyle = org.yaml.snakeyaml.DumperOptions.FlowStyle.FLOW;
        Node nodeKey;
        Node nodeValue;
        for(Iterator iterator = mapping.entrySet().iterator(); iterator.hasNext(); value.add(new NodeTuple(nodeKey, nodeValue)))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            nodeKey = representData(entry.getKey());
            nodeValue = representData(entry.getValue());
            if(!(nodeKey instanceof ScalarNode) || !((ScalarNode)nodeKey).isPlain())
                bestStyle = org.yaml.snakeyaml.DumperOptions.FlowStyle.BLOCK;
            if(!(nodeValue instanceof ScalarNode) || !((ScalarNode)nodeValue).isPlain())
                bestStyle = org.yaml.snakeyaml.DumperOptions.FlowStyle.BLOCK;
        }

        if(flowStyle == org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO)
            if(defaultFlowStyle != org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO)
                node.setFlowStyle(defaultFlowStyle);
            else
                node.setFlowStyle(bestStyle);
        return node;
    }

    public void setDefaultScalarStyle(org.yaml.snakeyaml.DumperOptions.ScalarStyle defaultStyle)
    {
        defaultScalarStyle = defaultStyle;
    }

    public org.yaml.snakeyaml.DumperOptions.ScalarStyle getDefaultScalarStyle()
    {
        if(defaultScalarStyle == null)
            return org.yaml.snakeyaml.DumperOptions.ScalarStyle.PLAIN;
        else
            return defaultScalarStyle;
    }

    public void setDefaultFlowStyle(org.yaml.snakeyaml.DumperOptions.FlowStyle defaultFlowStyle)
    {
        this.defaultFlowStyle = defaultFlowStyle;
    }

    public org.yaml.snakeyaml.DumperOptions.FlowStyle getDefaultFlowStyle()
    {
        return defaultFlowStyle;
    }

    public void setPropertyUtils(PropertyUtils propertyUtils)
    {
        this.propertyUtils = propertyUtils;
        explicitPropertyUtils = true;
    }

    public final PropertyUtils getPropertyUtils()
    {
        if(propertyUtils == null)
            propertyUtils = new PropertyUtils();
        return propertyUtils;
    }

    public final boolean isExplicitPropertyUtils()
    {
        return explicitPropertyUtils;
    }

    protected final Map representers = new HashMap();
    protected Represent nullRepresenter;
    protected final Map multiRepresenters = new LinkedHashMap();
    protected org.yaml.snakeyaml.DumperOptions.ScalarStyle defaultScalarStyle;
    protected org.yaml.snakeyaml.DumperOptions.FlowStyle defaultFlowStyle;
    protected final Map representedObjects = new IdentityHashMap() {

        public Node put(Object key, Node value)
        {
            return (Node)super.put(key, new AnchorNode(value));
        }

        public volatile Object put(Object obj, Object obj1)
        {
            return put(obj, (Node)obj1);
        }

        private static final long serialVersionUID = 0xb29d80b16470b2f2L;
        final BaseRepresenter this$0;

            
            {
                this.this$0 = BaseRepresenter.this;
                super();
            }
    }
;
    protected Object objectToRepresent;
    private PropertyUtils propertyUtils;
    private boolean explicitPropertyUtils;
}

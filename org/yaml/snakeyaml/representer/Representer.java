// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Representer.java

package org.yaml.snakeyaml.representer;

import java.util.*;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.TypeDescription;
import org.yaml.snakeyaml.introspector.Property;
import org.yaml.snakeyaml.introspector.PropertyUtils;
import org.yaml.snakeyaml.nodes.*;

// Referenced classes of package org.yaml.snakeyaml.representer:
//            SafeRepresenter, Represent

public class Representer extends SafeRepresenter
{
    protected class RepresentJavaBean
        implements Represent
    {

        public Node representData(Object data)
        {
            return representJavaBean(getProperties(data.getClass()), data);
        }

        final Representer this$0;

        protected RepresentJavaBean()
        {
            this.this$0 = Representer.this;
            super();
        }
    }


    public Representer(DumperOptions options)
    {
        super(options);
        typeDefinitions = Collections.emptyMap();
        representers.put(null, new RepresentJavaBean());
    }

    public TypeDescription addTypeDescription(TypeDescription td)
    {
        if(Collections.EMPTY_MAP == typeDefinitions)
            typeDefinitions = new HashMap();
        if(td.getTag() != null)
            addClassTag(td.getType(), td.getTag());
        td.setPropertyUtils(getPropertyUtils());
        return (TypeDescription)typeDefinitions.put(td.getType(), td);
    }

    public void setPropertyUtils(PropertyUtils propertyUtils)
    {
        super.setPropertyUtils(propertyUtils);
        Collection tds = typeDefinitions.values();
        TypeDescription typeDescription;
        for(Iterator iterator = tds.iterator(); iterator.hasNext(); typeDescription.setPropertyUtils(propertyUtils))
            typeDescription = (TypeDescription)iterator.next();

    }

    protected MappingNode representJavaBean(Set properties, Object javaBean)
    {
        List value = new ArrayList(properties.size());
        Tag customTag = (Tag)classTags.get(javaBean.getClass());
        Tag tag = customTag == null ? new Tag(javaBean.getClass()) : customTag;
        MappingNode node = new MappingNode(tag, value, org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO);
        representedObjects.put(javaBean, node);
        org.yaml.snakeyaml.DumperOptions.FlowStyle bestStyle = org.yaml.snakeyaml.DumperOptions.FlowStyle.FLOW;
        Iterator iterator = properties.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Property property = (Property)iterator.next();
            Object memberValue = property.get(javaBean);
            Tag customPropertyTag = memberValue != null ? (Tag)classTags.get(memberValue.getClass()) : null;
            NodeTuple tuple = representJavaBeanProperty(javaBean, property, memberValue, customPropertyTag);
            if(tuple != null)
            {
                if(!((ScalarNode)tuple.getKeyNode()).isPlain())
                    bestStyle = org.yaml.snakeyaml.DumperOptions.FlowStyle.BLOCK;
                Node nodeValue = tuple.getValueNode();
                if(!(nodeValue instanceof ScalarNode) || !((ScalarNode)nodeValue).isPlain())
                    bestStyle = org.yaml.snakeyaml.DumperOptions.FlowStyle.BLOCK;
                value.add(tuple);
            }
        } while(true);
        if(defaultFlowStyle != org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO)
            node.setFlowStyle(defaultFlowStyle);
        else
            node.setFlowStyle(bestStyle);
        return node;
    }

    protected NodeTuple representJavaBeanProperty(Object javaBean, Property property, Object propertyValue, Tag customTag)
    {
        ScalarNode nodeKey = (ScalarNode)representData(property.getName());
        boolean hasAlias = representedObjects.containsKey(propertyValue);
        Node nodeValue = representData(propertyValue);
        if(propertyValue != null && !hasAlias)
        {
            NodeId nodeId = nodeValue.getNodeId();
            if(customTag == null)
                if(nodeId == NodeId.scalar)
                {
                    if(property.getType() != java/lang/Enum && (propertyValue instanceof Enum))
                        nodeValue.setTag(Tag.STR);
                } else
                {
                    if(nodeId == NodeId.mapping && property.getType() == propertyValue.getClass() && !(propertyValue instanceof Map) && !nodeValue.getTag().equals(Tag.SET))
                        nodeValue.setTag(Tag.MAP);
                    checkGlobalTag(property, nodeValue, propertyValue);
                }
        }
        return new NodeTuple(nodeKey, nodeValue);
    }

    protected void checkGlobalTag(Property property, Node node, Object object)
    {
        if(object.getClass().isArray() && object.getClass().getComponentType().isPrimitive())
            return;
        Class arguments[] = property.getActualTypeArguments();
        if(arguments != null)
            if(node.getNodeId() == NodeId.sequence)
            {
                Class t = arguments[0];
                SequenceNode snode = (SequenceNode)node;
                Iterable memberList = Collections.EMPTY_LIST;
                if(object.getClass().isArray())
                    memberList = Arrays.asList((Object[])object);
                else
                if(object instanceof Iterable)
                    memberList = (Iterable)object;
                Iterator iter = memberList.iterator();
                if(iter.hasNext())
                {
                    Iterator iterator1 = snode.getValue().iterator();
                    do
                    {
                        if(!iterator1.hasNext())
                            break;
                        Node childNode = (Node)iterator1.next();
                        Object member = iter.next();
                        if(member != null && t.equals(member.getClass()) && childNode.getNodeId() == NodeId.mapping)
                            childNode.setTag(Tag.MAP);
                    } while(true);
                }
            } else
            if(object instanceof Set)
            {
                Class t = arguments[0];
                MappingNode mnode = (MappingNode)node;
                Iterator iter = mnode.getValue().iterator();
                Set set = (Set)object;
                Iterator iterator2 = set.iterator();
                do
                {
                    if(!iterator2.hasNext())
                        break;
                    Object member = iterator2.next();
                    NodeTuple tuple = (NodeTuple)iter.next();
                    Node keyNode = tuple.getKeyNode();
                    if(t.equals(member.getClass()) && keyNode.getNodeId() == NodeId.mapping)
                        keyNode.setTag(Tag.MAP);
                } while(true);
            } else
            if(object instanceof Map)
            {
                Class keyType = arguments[0];
                Class valueType = arguments[1];
                MappingNode mnode = (MappingNode)node;
                NodeTuple tuple;
                for(Iterator iterator = mnode.getValue().iterator(); iterator.hasNext(); resetTag(valueType, tuple.getValueNode()))
                {
                    tuple = (NodeTuple)iterator.next();
                    resetTag(keyType, tuple.getKeyNode());
                }

            }
    }

    private void resetTag(Class type, Node node)
    {
        Tag tag = node.getTag();
        if(tag.matches(type))
            if(java/lang/Enum.isAssignableFrom(type))
                node.setTag(Tag.STR);
            else
                node.setTag(Tag.MAP);
    }

    protected Set getProperties(Class type)
    {
        if(typeDefinitions.containsKey(type))
            return ((TypeDescription)typeDefinitions.get(type)).getProperties();
        else
            return getPropertyUtils().getProperties(type);
    }

    public volatile void setTimeZone(TimeZone timezone)
    {
        super.setTimeZone(timezone);
    }

    public volatile TimeZone getTimeZone()
    {
        return super.getTimeZone();
    }

    public volatile Tag addClassTag(Class class1, Tag tag)
    {
        return super.addClassTag(class1, tag);
    }

    protected Map typeDefinitions;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompactConstructor.java

package org.yaml.snakeyaml.extensions.compactnotation;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.constructor.Construct;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.introspector.Property;
import org.yaml.snakeyaml.introspector.PropertyUtils;
import org.yaml.snakeyaml.nodes.MappingNode;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.NodeTuple;
import org.yaml.snakeyaml.nodes.ScalarNode;
import org.yaml.snakeyaml.nodes.SequenceNode;

// Referenced classes of package org.yaml.snakeyaml.extensions.compactnotation:
//            CompactData

public class CompactConstructor extends Constructor
{
    public class ConstructCompactObject extends org.yaml.snakeyaml.constructor.Constructor.ConstructMapping
    {

        public void construct2ndStep(Node node, Object object)
        {
            MappingNode mnode = (MappingNode)node;
            NodeTuple nodeTuple = (NodeTuple)mnode.getValue().iterator().next();
            Node valueNode = nodeTuple.getValueNode();
            if(valueNode instanceof MappingNode)
            {
                valueNode.setType(object.getClass());
                constructJavaBean2ndStep((MappingNode)valueNode, object);
            } else
            {
                applySequence(object, constructSequence((SequenceNode)valueNode));
            }
        }

        public Object construct(Node node)
        {
            ScalarNode tmpNode;
            if(node instanceof MappingNode)
            {
                MappingNode mnode = (MappingNode)node;
                NodeTuple nodeTuple = (NodeTuple)mnode.getValue().iterator().next();
                node.setTwoStepsConstruction(true);
                tmpNode = (ScalarNode)nodeTuple.getKeyNode();
            } else
            {
                tmpNode = (ScalarNode)node;
            }
            CompactData data = getCompactData(tmpNode.getValue());
            if(data == null)
                return constructScalar(tmpNode);
            else
                return constructCompactFormat(tmpNode, data);
        }

        final CompactConstructor this$0;

        public ConstructCompactObject()
        {
            this.this$0 = CompactConstructor.this;
            super(CompactConstructor.this);
        }
    }


    public CompactConstructor(LoaderOptions loadingConfig)
    {
        super(loadingConfig);
    }

    public CompactConstructor()
    {
        super(new LoaderOptions());
    }

    protected Object constructCompactFormat(ScalarNode node, CompactData data)
    {
        try
        {
            Object obj = createInstance(node, data);
            Map properties = new HashMap(data.getProperties());
            setProperties(obj, properties);
            return obj;
        }
        catch(Exception e)
        {
            throw new YAMLException(e);
        }
    }

    protected Object createInstance(ScalarNode node, CompactData data)
        throws Exception
    {
        Class clazz = getClassForName(data.getPrefix());
        Class args[] = new Class[data.getArguments().size()];
        for(int i = 0; i < args.length; i++)
            args[i] = java/lang/String;

        java.lang.reflect.Constructor c = clazz.getDeclaredConstructor(args);
        c.setAccessible(true);
        return c.newInstance(data.getArguments().toArray());
    }

    protected void setProperties(Object bean, Map data)
        throws Exception
    {
        if(data == null)
            throw new NullPointerException("Data for Compact Object Notation cannot be null.");
        for(Iterator iterator = data.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            String key = (String)entry.getKey();
            Property property = getPropertyUtils().getProperty(bean.getClass(), key);
            try
            {
                property.set(bean, entry.getValue());
            }
            catch(IllegalArgumentException e)
            {
                throw new YAMLException((new StringBuilder()).append("Cannot set property='").append(key).append("' with value='").append(data.get(key)).append("' (").append(data.get(key).getClass()).append(") in ").append(bean).toString());
            }
        }

    }

    public CompactData getCompactData(String scalar)
    {
        if(!scalar.endsWith(")"))
            return null;
        if(scalar.indexOf('(') < 0)
            return null;
        Matcher m = FIRST_PATTERN.matcher(scalar);
        if(m.matches())
        {
            String tag = m.group(1).trim();
            String content = m.group(3);
            CompactData data = new CompactData(tag);
            if(content.length() == 0)
                return data;
            String names[] = content.split("\\s*,\\s*");
            for(int i = 0; i < names.length; i++)
            {
                String section = names[i];
                if(section.indexOf('=') < 0)
                {
                    data.getArguments().add(section);
                    continue;
                }
                Matcher sm = PROPERTY_NAME_PATTERN.matcher(section);
                if(sm.matches())
                {
                    String name = sm.group(1);
                    String value = sm.group(2).trim();
                    data.getProperties().put(name, value);
                } else
                {
                    return null;
                }
            }

            return data;
        } else
        {
            return null;
        }
    }

    private Construct getCompactConstruct()
    {
        if(compactConstruct == null)
            compactConstruct = createCompactConstruct();
        return compactConstruct;
    }

    protected Construct createCompactConstruct()
    {
        return new ConstructCompactObject();
    }

    protected Construct getConstructor(Node node)
    {
        if(node instanceof MappingNode)
        {
            MappingNode mnode = (MappingNode)node;
            List list = mnode.getValue();
            if(list.size() == 1)
            {
                NodeTuple tuple = (NodeTuple)list.get(0);
                Node key = tuple.getKeyNode();
                if(key instanceof ScalarNode)
                {
                    ScalarNode scalar = (ScalarNode)key;
                    if(GUESS_COMPACT.matcher(scalar.getValue()).matches())
                        return getCompactConstruct();
                }
            }
        } else
        if(node instanceof ScalarNode)
        {
            ScalarNode scalar = (ScalarNode)node;
            if(GUESS_COMPACT.matcher(scalar.getValue()).matches())
                return getCompactConstruct();
        }
        return super.getConstructor(node);
    }

    protected void applySequence(Object bean, List value)
    {
        try
        {
            Property property = getPropertyUtils().getProperty(bean.getClass(), getSequencePropertyName(bean.getClass()));
            property.set(bean, value);
        }
        catch(Exception e)
        {
            throw new YAMLException(e);
        }
    }

    protected String getSequencePropertyName(Class bean)
    {
        Set properties = getPropertyUtils().getProperties(bean);
        Iterator iterator = properties.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Property property = (Property)iterator.next();
            if(!java/util/List.isAssignableFrom(property.getType()))
                iterator.remove();
        } while(true);
        if(properties.size() == 0)
            throw new YAMLException((new StringBuilder()).append("No list property found in ").append(bean).toString());
        if(properties.size() > 1)
            throw new YAMLException((new StringBuilder()).append("Many list properties found in ").append(bean).append("; Please override getSequencePropertyName() to specify which property to use.").toString());
        else
            return ((Property)properties.iterator().next()).getName();
    }

    private static final Pattern GUESS_COMPACT = Pattern.compile("\\p{Alpha}.*\\s*\\((?:,?\\s*(?:(?:\\w*)|(?:\\p{Alpha}\\w*\\s*=.+))\\s*)+\\)");
    private static final Pattern FIRST_PATTERN = Pattern.compile("(\\p{Alpha}.*)(\\s*)\\((.*?)\\)");
    private static final Pattern PROPERTY_NAME_PATTERN = Pattern.compile("\\s*(\\p{Alpha}\\w*)\\s*=(.+)");
    private Construct compactConstruct;



}

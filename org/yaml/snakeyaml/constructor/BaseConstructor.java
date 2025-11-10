// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseConstructor.java

package org.yaml.snakeyaml.constructor;

import java.lang.reflect.*;
import java.util.*;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.TypeDescription;
import org.yaml.snakeyaml.composer.Composer;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.introspector.PropertyUtils;
import org.yaml.snakeyaml.nodes.*;

// Referenced classes of package org.yaml.snakeyaml.constructor:
//            Construct, ConstructorException

public abstract class BaseConstructor
{
    private static class RecursiveTuple
    {

        public Object _2()
        {
            return _2;
        }

        public Object _1()
        {
            return _1;
        }

        private final Object _1;
        private final Object _2;

        public RecursiveTuple(Object _1, Object _2)
        {
            this._1 = _1;
            this._2 = _2;
        }
    }


    public BaseConstructor(LoaderOptions loadingConfig)
    {
        allowDuplicateKeys = true;
        wrappedToRootException = false;
        enumCaseSensitive = false;
        if(loadingConfig == null)
        {
            throw new NullPointerException("LoaderOptions must be provided.");
        } else
        {
            constructedObjects = new HashMap();
            recursiveObjects = new HashSet();
            maps2fill = new ArrayList();
            sets2fill = new ArrayList();
            typeDefinitions = new HashMap();
            typeTags = new HashMap();
            rootTag = null;
            explicitPropertyUtils = false;
            typeDefinitions.put(java/util/SortedMap, new TypeDescription(java/util/SortedMap, Tag.OMAP, java/util/TreeMap));
            typeDefinitions.put(java/util/SortedSet, new TypeDescription(java/util/SortedSet, Tag.SET, java/util/TreeSet));
            this.loadingConfig = loadingConfig;
            return;
        }
    }

    public void setComposer(Composer composer)
    {
        this.composer = composer;
    }

    public boolean checkData()
    {
        return composer.checkNode();
    }

    public Object getData()
        throws NoSuchElementException
    {
        if(!composer.checkNode())
            throw new NoSuchElementException("No document is available.");
        Node node = composer.getNode();
        if(rootTag != null)
            node.setTag(rootTag);
        return constructDocument(node);
    }

    public Object getSingleData(Class type)
    {
        Node node = composer.getSingleNode();
        if(node != null && !Tag.NULL.equals(node.getTag()))
        {
            if(java/lang/Object != type)
                node.setTag(new Tag(type));
            else
            if(rootTag != null)
                node.setTag(rootTag);
            return constructDocument(node);
        } else
        {
            Construct construct = (Construct)yamlConstructors.get(Tag.NULL);
            return construct.construct(node);
        }
    }

    protected final Object constructDocument(Node node)
    {
        Object obj;
        try
        {
            Object data = constructObject(node);
            fillRecursive();
            obj = data;
        }
        catch(RuntimeException e)
        {
            if(wrappedToRootException && !(e instanceof YAMLException))
                throw new YAMLException(e);
            else
                throw e;
        }
        constructedObjects.clear();
        recursiveObjects.clear();
        return obj;
        Exception exception;
        exception;
        constructedObjects.clear();
        recursiveObjects.clear();
        throw exception;
    }

    private void fillRecursive()
    {
        if(!maps2fill.isEmpty())
        {
            RecursiveTuple entry;
            RecursiveTuple key_value;
            for(Iterator iterator = maps2fill.iterator(); iterator.hasNext(); ((Map)entry._1()).put(key_value._1(), key_value._2()))
            {
                entry = (RecursiveTuple)iterator.next();
                key_value = (RecursiveTuple)entry._2();
            }

            maps2fill.clear();
        }
        if(!sets2fill.isEmpty())
        {
            RecursiveTuple value;
            for(Iterator iterator1 = sets2fill.iterator(); iterator1.hasNext(); ((Set)value._1()).add(value._2()))
                value = (RecursiveTuple)iterator1.next();

            sets2fill.clear();
        }
    }

    protected Object constructObject(Node node)
    {
        if(constructedObjects.containsKey(node))
            return constructedObjects.get(node);
        else
            return constructObjectNoCheck(node);
    }

    protected Object constructObjectNoCheck(Node node)
    {
        if(recursiveObjects.contains(node))
            throw new ConstructorException(null, null, "found unconstructable recursive node", node.getStartMark());
        recursiveObjects.add(node);
        Construct constructor = getConstructor(node);
        Object data = constructedObjects.containsKey(node) ? constructedObjects.get(node) : constructor.construct(node);
        finalizeConstruction(node, data);
        constructedObjects.put(node, data);
        recursiveObjects.remove(node);
        if(node.isTwoStepsConstruction())
            constructor.construct2ndStep(node, data);
        return data;
    }

    protected Construct getConstructor(Node node)
    {
        if(node.useClassConstructor())
            return (Construct)yamlClassConstructors.get(node.getNodeId());
        Tag tag = node.getTag();
        Construct constructor = (Construct)yamlConstructors.get(tag);
        if(constructor == null)
        {
            for(Iterator iterator = yamlMultiConstructors.keySet().iterator(); iterator.hasNext();)
            {
                String prefix = (String)iterator.next();
                if(tag.startsWith(prefix))
                    return (Construct)yamlMultiConstructors.get(prefix);
            }

            return (Construct)yamlConstructors.get(null);
        } else
        {
            return constructor;
        }
    }

    protected String constructScalar(ScalarNode node)
    {
        return node.getValue();
    }

    protected List createDefaultList(int initSize)
    {
        return new ArrayList(initSize);
    }

    protected Set createDefaultSet(int initSize)
    {
        return new LinkedHashSet(initSize);
    }

    protected Map createDefaultMap(int initSize)
    {
        return new LinkedHashMap(initSize);
    }

    protected Object createArray(Class type, int size)
    {
        return Array.newInstance(type.getComponentType(), size);
    }

    protected Object finalizeConstruction(Node node, Object data)
    {
        Class type = node.getType();
        if(typeDefinitions.containsKey(type))
            return ((TypeDescription)typeDefinitions.get(type)).finalizeConstruction(data);
        else
            return data;
    }

    protected Object newInstance(Node node)
    {
        return newInstance(java/lang/Object, node);
    }

    protected final Object newInstance(Class ancestor, Node node)
    {
        return newInstance(ancestor, node, true);
    }

    protected Object newInstance(Class ancestor, Node node, boolean tryDefault)
    {
        Class type;
        try
        {
            type = node.getType();
            if(typeDefinitions.containsKey(type))
            {
                TypeDescription td = (TypeDescription)typeDefinitions.get(type);
                Object instance = td.newInstance(node);
                if(instance != null)
                    return instance;
            }
        }
        catch(Exception e)
        {
            throw new YAMLException(e);
        }
        if(tryDefault && ancestor.isAssignableFrom(type) && !Modifier.isAbstract(type.getModifiers()))
        {
            Constructor c = type.getDeclaredConstructor(new Class[0]);
            c.setAccessible(true);
            return c.newInstance(new Object[0]);
        }
        return NOT_INSTANTIATED_OBJECT;
    }

    protected Set newSet(CollectionNode node)
    {
        Object instance = newInstance(java/util/Set, node);
        if(instance != NOT_INSTANTIATED_OBJECT)
            return (Set)instance;
        else
            return createDefaultSet(node.getValue().size());
    }

    protected List newList(SequenceNode node)
    {
        Object instance = newInstance(java/util/List, node);
        if(instance != NOT_INSTANTIATED_OBJECT)
            return (List)instance;
        else
            return createDefaultList(node.getValue().size());
    }

    protected Map newMap(MappingNode node)
    {
        Object instance = newInstance(java/util/Map, node);
        if(instance != NOT_INSTANTIATED_OBJECT)
            return (Map)instance;
        else
            return createDefaultMap(node.getValue().size());
    }

    protected List constructSequence(SequenceNode node)
    {
        List result = newList(node);
        constructSequenceStep2(node, result);
        return result;
    }

    protected Set constructSet(SequenceNode node)
    {
        Set result = newSet(node);
        constructSequenceStep2(node, result);
        return result;
    }

    protected Object constructArray(SequenceNode node)
    {
        return constructArrayStep2(node, createArray(node.getType(), node.getValue().size()));
    }

    protected void constructSequenceStep2(SequenceNode node, Collection collection)
    {
        Node child;
        for(Iterator iterator = node.getValue().iterator(); iterator.hasNext(); collection.add(constructObject(child)))
            child = (Node)iterator.next();

    }

    protected Object constructArrayStep2(SequenceNode node, Object array)
    {
        Class componentType = node.getType().getComponentType();
        int index = 0;
        for(Iterator iterator = node.getValue().iterator(); iterator.hasNext(); index++)
        {
            Node child = (Node)iterator.next();
            if(child.getType() == java/lang/Object)
                child.setType(componentType);
            Object value = constructObject(child);
            if(componentType.isPrimitive())
            {
                if(value == null)
                    throw new NullPointerException((new StringBuilder()).append("Unable to construct element value for ").append(child).toString());
                if(Byte.TYPE.equals(componentType))
                {
                    Array.setByte(array, index, ((Number)value).byteValue());
                    continue;
                }
                if(Short.TYPE.equals(componentType))
                {
                    Array.setShort(array, index, ((Number)value).shortValue());
                    continue;
                }
                if(Integer.TYPE.equals(componentType))
                {
                    Array.setInt(array, index, ((Number)value).intValue());
                    continue;
                }
                if(Long.TYPE.equals(componentType))
                {
                    Array.setLong(array, index, ((Number)value).longValue());
                    continue;
                }
                if(Float.TYPE.equals(componentType))
                {
                    Array.setFloat(array, index, ((Number)value).floatValue());
                    continue;
                }
                if(Double.TYPE.equals(componentType))
                {
                    Array.setDouble(array, index, ((Number)value).doubleValue());
                    continue;
                }
                if(Character.TYPE.equals(componentType))
                {
                    Array.setChar(array, index, ((Character)value).charValue());
                    continue;
                }
                if(Boolean.TYPE.equals(componentType))
                    Array.setBoolean(array, index, ((Boolean)value).booleanValue());
                else
                    throw new YAMLException("unexpected primitive type");
            } else
            {
                Array.set(array, index, value);
            }
        }

        return array;
    }

    protected Set constructSet(MappingNode node)
    {
        Set set = newSet(node);
        constructSet2ndStep(node, set);
        return set;
    }

    protected Map constructMapping(MappingNode node)
    {
        Map mapping = newMap(node);
        constructMapping2ndStep(node, mapping);
        return mapping;
    }

    protected void constructMapping2ndStep(MappingNode node, Map mapping)
    {
        List nodeValue = node.getValue();
        for(Iterator iterator = nodeValue.iterator(); iterator.hasNext();)
        {
            NodeTuple tuple = (NodeTuple)iterator.next();
            Node keyNode = tuple.getKeyNode();
            Node valueNode = tuple.getValueNode();
            Object key = constructObject(keyNode);
            if(key != null)
                try
                {
                    key.hashCode();
                }
                catch(Exception e)
                {
                    throw new ConstructorException("while constructing a mapping", node.getStartMark(), (new StringBuilder()).append("found unacceptable key ").append(key).toString(), tuple.getKeyNode().getStartMark(), e);
                }
            Object value = constructObject(valueNode);
            if(keyNode.isTwoStepsConstruction())
            {
                if(loadingConfig.getAllowRecursiveKeys())
                    postponeMapFilling(mapping, key, value);
                else
                    throw new YAMLException("Recursive key for mapping is detected but it is not configured to be allowed.");
            } else
            {
                mapping.put(key, value);
            }
        }

    }

    protected void postponeMapFilling(Map mapping, Object key, Object value)
    {
        maps2fill.add(0, new RecursiveTuple(mapping, new RecursiveTuple(key, value)));
    }

    protected void constructSet2ndStep(MappingNode node, Set set)
    {
        List nodeValue = node.getValue();
        for(Iterator iterator = nodeValue.iterator(); iterator.hasNext();)
        {
            NodeTuple tuple = (NodeTuple)iterator.next();
            Node keyNode = tuple.getKeyNode();
            Object key = constructObject(keyNode);
            if(key != null)
                try
                {
                    key.hashCode();
                }
                catch(Exception e)
                {
                    throw new ConstructorException("while constructing a Set", node.getStartMark(), (new StringBuilder()).append("found unacceptable key ").append(key).toString(), tuple.getKeyNode().getStartMark(), e);
                }
            if(keyNode.isTwoStepsConstruction())
                postponeSetFilling(set, key);
            else
                set.add(key);
        }

    }

    protected void postponeSetFilling(Set set, Object key)
    {
        sets2fill.add(0, new RecursiveTuple(set, key));
    }

    public void setPropertyUtils(PropertyUtils propertyUtils)
    {
        this.propertyUtils = propertyUtils;
        explicitPropertyUtils = true;
        Collection tds = typeDefinitions.values();
        TypeDescription typeDescription;
        for(Iterator iterator = tds.iterator(); iterator.hasNext(); typeDescription.setPropertyUtils(propertyUtils))
            typeDescription = (TypeDescription)iterator.next();

    }

    public final PropertyUtils getPropertyUtils()
    {
        if(propertyUtils == null)
            propertyUtils = new PropertyUtils();
        return propertyUtils;
    }

    public TypeDescription addTypeDescription(TypeDescription definition)
    {
        if(definition == null)
        {
            throw new NullPointerException("TypeDescription is required.");
        } else
        {
            Tag tag = definition.getTag();
            typeTags.put(tag, definition.getType());
            definition.setPropertyUtils(getPropertyUtils());
            return (TypeDescription)typeDefinitions.put(definition.getType(), definition);
        }
    }

    public final boolean isExplicitPropertyUtils()
    {
        return explicitPropertyUtils;
    }

    public boolean isAllowDuplicateKeys()
    {
        return allowDuplicateKeys;
    }

    public void setAllowDuplicateKeys(boolean allowDuplicateKeys)
    {
        this.allowDuplicateKeys = allowDuplicateKeys;
    }

    public boolean isWrappedToRootException()
    {
        return wrappedToRootException;
    }

    public void setWrappedToRootException(boolean wrappedToRootException)
    {
        this.wrappedToRootException = wrappedToRootException;
    }

    public boolean isEnumCaseSensitive()
    {
        return enumCaseSensitive;
    }

    public void setEnumCaseSensitive(boolean enumCaseSensitive)
    {
        this.enumCaseSensitive = enumCaseSensitive;
    }

    public LoaderOptions getLoadingConfig()
    {
        return loadingConfig;
    }

    protected static final Object NOT_INSTANTIATED_OBJECT = new Object();
    protected final Map yamlClassConstructors = new EnumMap(org/yaml/snakeyaml/nodes/NodeId);
    protected final Map yamlConstructors = new HashMap();
    protected final Map yamlMultiConstructors = new HashMap();
    protected Composer composer;
    final Map constructedObjects;
    private final Set recursiveObjects;
    private final ArrayList maps2fill;
    private final ArrayList sets2fill;
    protected Tag rootTag;
    private PropertyUtils propertyUtils;
    private boolean explicitPropertyUtils;
    private boolean allowDuplicateKeys;
    private boolean wrappedToRootException;
    private boolean enumCaseSensitive;
    protected final Map typeDefinitions;
    protected final Map typeTags;
    protected LoaderOptions loadingConfig;

}

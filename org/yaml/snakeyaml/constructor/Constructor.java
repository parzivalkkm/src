// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Constructor.java

package org.yaml.snakeyaml.constructor;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.TypeDescription;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.introspector.Property;
import org.yaml.snakeyaml.introspector.PropertyUtils;
import org.yaml.snakeyaml.nodes.MappingNode;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.NodeId;
import org.yaml.snakeyaml.nodes.NodeTuple;
import org.yaml.snakeyaml.nodes.ScalarNode;
import org.yaml.snakeyaml.nodes.SequenceNode;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.util.EnumUtils;

// Referenced classes of package org.yaml.snakeyaml.constructor:
//            SafeConstructor, Construct, AbstractConstruct, ConstructorException, 
//            BaseConstructor, DuplicateKeyException

public class Constructor extends SafeConstructor
{
    protected class ConstructSequence
        implements Construct
    {

        public Object construct(Node node)
        {
            SequenceNode snode;
label0:
            {
                snode = (SequenceNode)node;
                if(java/util/Set.isAssignableFrom(node.getType()))
                    if(node.isTwoStepsConstruction())
                        throw new YAMLException("Set cannot be recursive.");
                    else
                        return constructSet(snode);
                if(java/util/Collection.isAssignableFrom(node.getType()))
                    if(node.isTwoStepsConstruction())
                        return newList(snode);
                    else
                        return constructSequence(snode);
                if(node.getType().isArray())
                    if(node.isTwoStepsConstruction())
                        return createArray(node.getType(), snode.getValue().size());
                    else
                        return constructArray(snode);
                List possibleConstructors = new ArrayList(snode.getValue().size());
                java.lang.reflect.Constructor aconstructor[] = node.getType().getDeclaredConstructors();
                int j = aconstructor.length;
                for(int k = 0; k < j; k++)
                {
                    java.lang.reflect.Constructor constructor = aconstructor[k];
                    if(snode.getValue().size() == constructor.getParameterTypes().length)
                        possibleConstructors.add(constructor);
                }

                if(possibleConstructors.isEmpty())
                    break label0;
                int index;
                if(possibleConstructors.size() == 1)
                {
                    Object argumentList[] = new Object[snode.getValue().size()];
                    java.lang.reflect.Constructor c = (java.lang.reflect.Constructor)possibleConstructors.get(0);
                    index = 0;
                    for(Iterator iterator = snode.getValue().iterator(); iterator.hasNext();)
                    {
                        Node argumentNode = (Node)iterator.next();
                        Class type = c.getParameterTypes()[index];
                        argumentNode.setType(type);
                        argumentList[index++] = constructObject(argumentNode);
                    }

                    try
                    {
                        c.setAccessible(true);
                        return c.newInstance(argumentList);
                    }
                    catch(Exception e)
                    {
                        throw new YAMLException(e);
                    }
                }
                List argumentList = constructSequence(snode);
                Class parameterTypes[] = new Class[argumentList.size()];
                index = 0;
                for(Iterator iterator1 = argumentList.iterator(); iterator1.hasNext();)
                {
                    Object parameter = iterator1.next();
                    parameterTypes[index] = parameter.getClass();
                    index++;
                }

                Iterator iterator2 = possibleConstructors.iterator();
                java.lang.reflect.Constructor c;
                boolean foundConstructor;
                do
                {
                    if(!iterator2.hasNext())
                        break label0;
                    c = (java.lang.reflect.Constructor)iterator2.next();
                    Class argTypes[] = c.getParameterTypes();
                    foundConstructor = true;
                    int i = 0;
                    do
                    {
                        if(i >= argTypes.length)
                            break;
                        if(!wrapIfPrimitive(argTypes[i]).isAssignableFrom(parameterTypes[i]))
                        {
                            foundConstructor = false;
                            break;
                        }
                        i++;
                    } while(true);
                } while(!foundConstructor);
                try
                {
                    c.setAccessible(true);
                    return c.newInstance(argumentList.toArray());
                }
                catch(Exception e)
                {
                    throw new YAMLException(e);
                }
            }
            throw new YAMLException((new StringBuilder()).append("No suitable constructor with ").append(snode.getValue().size()).append(" arguments found for ").append(node.getType()).toString());
        }

        private Class wrapIfPrimitive(Class clazz)
        {
            if(!clazz.isPrimitive())
                return clazz;
            if(clazz == Integer.TYPE)
                return java/lang/Integer;
            if(clazz == Float.TYPE)
                return java/lang/Float;
            if(clazz == Double.TYPE)
                return java/lang/Double;
            if(clazz == Boolean.TYPE)
                return java/lang/Boolean;
            if(clazz == Long.TYPE)
                return java/lang/Long;
            if(clazz == Character.TYPE)
                return java/lang/Character;
            if(clazz == Short.TYPE)
                return java/lang/Short;
            if(clazz == Byte.TYPE)
                return java/lang/Byte;
            else
                throw new YAMLException((new StringBuilder()).append("Unexpected primitive ").append(clazz).toString());
        }

        public void construct2ndStep(Node node, Object object)
        {
            SequenceNode snode = (SequenceNode)node;
            if(java/util/List.isAssignableFrom(node.getType()))
            {
                List list = (List)object;
                constructSequenceStep2(snode, list);
            } else
            if(node.getType().isArray())
                constructArrayStep2(snode, object);
            else
                throw new YAMLException("Immutable objects cannot be recursive.");
        }

        final Constructor this$0;

        protected ConstructSequence()
        {
            this.this$0 = Constructor.this;
            super();
        }
    }

    protected class ConstructScalar extends AbstractConstruct
    {

        public Object construct(Node nnode)
        {
            ScalarNode node = (ScalarNode)nnode;
            Class type = node.getType();
            Object instance = newInstance(type, node, false);
            if(instance != BaseConstructor.NOT_INSTANTIATED_OBJECT)
                return instance;
            Object result;
            if(type.isPrimitive() || type == java/lang/String || java/lang/Number.isAssignableFrom(type) || type == java/lang/Boolean || java/util/Date.isAssignableFrom(type) || type == java/lang/Character || type == java/math/BigInteger || type == java/math/BigDecimal || java/lang/Enum.isAssignableFrom(type) || Tag.BINARY.equals(node.getTag()) || java/util/Calendar.isAssignableFrom(type) || type == java/util/UUID)
            {
                result = constructStandardJavaInstance(type, node);
            } else
            {
                java.lang.reflect.Constructor javaConstructors[] = type.getDeclaredConstructors();
                int oneArgCount = 0;
                java.lang.reflect.Constructor javaConstructor = null;
                java.lang.reflect.Constructor aconstructor[] = javaConstructors;
                int i = aconstructor.length;
                for(int j = 0; j < i; j++)
                {
                    java.lang.reflect.Constructor c = aconstructor[j];
                    if(c.getParameterTypes().length == 1)
                    {
                        oneArgCount++;
                        javaConstructor = c;
                    }
                }

                if(javaConstructor == null)
                    throw new YAMLException((new StringBuilder()).append("No single argument constructor found for ").append(type).toString());
                Object argument;
                if(oneArgCount == 1)
                {
                    argument = constructStandardJavaInstance(javaConstructor.getParameterTypes()[0], node);
                } else
                {
                    argument = constructScalar(node);
                    try
                    {
                        javaConstructor = type.getDeclaredConstructor(new Class[] {
                            java/lang/String
                        });
                    }
                    catch(Exception e)
                    {
                        throw new YAMLException((new StringBuilder()).append("Can't construct a java object for scalar ").append(node.getTag()).append("; No String constructor found. Exception=").append(e.getMessage()).toString(), e);
                    }
                }
                try
                {
                    javaConstructor.setAccessible(true);
                    result = javaConstructor.newInstance(new Object[] {
                        argument
                    });
                }
                catch(Exception e)
                {
                    throw new ConstructorException(null, null, (new StringBuilder()).append("Can't construct a java object for scalar ").append(node.getTag()).append("; exception=").append(e.getMessage()).toString(), node.getStartMark(), e);
                }
            }
            return result;
        }

        private Object constructStandardJavaInstance(Class type, ScalarNode node)
        {
            Object result;
            if(type == java/lang/String)
            {
                Construct stringConstructor = (Construct)yamlConstructors.get(Tag.STR);
                result = stringConstructor.construct(node);
            } else
            if(type == java/lang/Boolean || type == Boolean.TYPE)
            {
                Construct boolConstructor = (Construct)yamlConstructors.get(Tag.BOOL);
                result = boolConstructor.construct(node);
            } else
            if(type == java/lang/Character || type == Character.TYPE)
            {
                Construct charConstructor = (Construct)yamlConstructors.get(Tag.STR);
                String ch = (String)charConstructor.construct(node);
                if(ch.length() == 0)
                {
                    result = null;
                } else
                {
                    if(ch.length() != 1)
                        throw new YAMLException((new StringBuilder()).append("Invalid node Character: '").append(ch).append("'; length: ").append(ch.length()).toString());
                    result = Character.valueOf(ch.charAt(0));
                }
            } else
            if(java/util/Date.isAssignableFrom(type))
            {
                Construct dateConstructor = (Construct)yamlConstructors.get(Tag.TIMESTAMP);
                Date date = (Date)dateConstructor.construct(node);
                if(type == java/util/Date)
                    result = date;
                else
                    try
                    {
                        java.lang.reflect.Constructor constr = type.getConstructor(new Class[] {
                            Long.TYPE
                        });
                        result = constr.newInstance(new Object[] {
                            Long.valueOf(date.getTime())
                        });
                    }
                    catch(RuntimeException e)
                    {
                        throw e;
                    }
                    catch(Exception e)
                    {
                        throw new YAMLException((new StringBuilder()).append("Cannot construct: '").append(type).append("'").toString());
                    }
            } else
            if(type == java/lang/Float || type == java/lang/Double || type == Float.TYPE || type == Double.TYPE || type == java/math/BigDecimal)
            {
                if(type == java/math/BigDecimal)
                {
                    result = new BigDecimal(node.getValue());
                } else
                {
                    Construct doubleConstructor = (Construct)yamlConstructors.get(Tag.FLOAT);
                    result = doubleConstructor.construct(node);
                    if(type == java/lang/Float || type == Float.TYPE)
                        result = Float.valueOf(((Double)result).floatValue());
                }
            } else
            if(type == java/lang/Byte || type == java/lang/Short || type == java/lang/Integer || type == java/lang/Long || type == java/math/BigInteger || type == Byte.TYPE || type == Short.TYPE || type == Integer.TYPE || type == Long.TYPE)
            {
                Construct intConstructor = (Construct)yamlConstructors.get(Tag.INT);
                result = intConstructor.construct(node);
                if(type == java/lang/Byte || type == Byte.TYPE)
                    result = Byte.valueOf(Integer.valueOf(result.toString()).byteValue());
                else
                if(type == java/lang/Short || type == Short.TYPE)
                    result = Short.valueOf(Integer.valueOf(result.toString()).shortValue());
                else
                if(type == java/lang/Integer || type == Integer.TYPE)
                    result = Integer.valueOf(Integer.parseInt(result.toString()));
                else
                if(type == java/lang/Long || type == Long.TYPE)
                    result = Long.valueOf(result.toString());
                else
                    result = new BigInteger(result.toString());
            } else
            if(java/lang/Enum.isAssignableFrom(type))
            {
                String enumValueName = node.getValue();
                try
                {
                    if(loadingConfig.isEnumCaseSensitive())
                        result = Enum.valueOf(type, enumValueName);
                    else
                        result = EnumUtils.findEnumInsensitiveCase(type, enumValueName);
                }
                catch(Exception ex)
                {
                    throw new YAMLException((new StringBuilder()).append("Unable to find enum value '").append(enumValueName).append("' for enum class: ").append(type.getName()).toString());
                }
            } else
            if(java/util/Calendar.isAssignableFrom(type))
            {
                SafeConstructor.ConstructYamlTimestamp contr = new SafeConstructor.ConstructYamlTimestamp();
                contr.construct(node);
                result = contr.getCalendar();
            } else
            if(java/lang/Number.isAssignableFrom(type))
            {
                SafeConstructor.ConstructYamlFloat contr = new SafeConstructor.ConstructYamlFloat(Constructor.this);
                result = contr.construct(node);
            } else
            if(java/util/UUID == type)
                result = UUID.fromString(node.getValue());
            else
            if(yamlConstructors.containsKey(node.getTag()))
                result = ((Construct)yamlConstructors.get(node.getTag())).construct(node);
            else
                throw new YAMLException((new StringBuilder()).append("Unsupported class: ").append(type).toString());
            return result;
        }

        final Constructor this$0;

        protected ConstructScalar()
        {
            this.this$0 = Constructor.this;
            super();
        }
    }

    protected class ConstructYamlObject
        implements Construct
    {

        private Construct getConstructor(Node node)
        {
            Class cl = getClassForNode(node);
            node.setType(cl);
            Construct constructor = (Construct)yamlClassConstructors.get(node.getNodeId());
            return constructor;
        }

        public Object construct(Node node)
        {
            try
            {
                return getConstructor(node).construct(node);
            }
            catch(ConstructorException e)
            {
                throw e;
            }
            catch(Exception e)
            {
                throw new ConstructorException(null, null, (new StringBuilder()).append("Can't construct a java object for ").append(node.getTag()).append("; exception=").append(e.getMessage()).toString(), node.getStartMark(), e);
            }
        }

        public void construct2ndStep(Node node, Object object)
        {
            try
            {
                getConstructor(node).construct2ndStep(node, object);
            }
            catch(Exception e)
            {
                throw new ConstructorException(null, null, (new StringBuilder()).append("Can't construct a second step for a java object for ").append(node.getTag()).append("; exception=").append(e.getMessage()).toString(), node.getStartMark(), e);
            }
        }

        final Constructor this$0;

        protected ConstructYamlObject()
        {
            this.this$0 = Constructor.this;
            super();
        }
    }

    protected class ConstructMapping
        implements Construct
    {

        public Object construct(Node node)
        {
            MappingNode mnode = (MappingNode)node;
            if(java/util/Map.isAssignableFrom(node.getType()))
                if(node.isTwoStepsConstruction())
                    return newMap(mnode);
                else
                    return constructMapping(mnode);
            if(java/util/Collection.isAssignableFrom(node.getType()))
                if(node.isTwoStepsConstruction())
                    return newSet(mnode);
                else
                    return constructSet(mnode);
            Object obj = Constructor.this.newInstance(mnode);
            if(obj != BaseConstructor.NOT_INSTANTIATED_OBJECT)
            {
                if(node.isTwoStepsConstruction())
                    return obj;
                else
                    return constructJavaBean2ndStep(mnode, obj);
            } else
            {
                throw new ConstructorException(null, null, (new StringBuilder()).append("Can't create an instance for ").append(mnode.getTag()).toString(), node.getStartMark());
            }
        }

        public void construct2ndStep(Node node, Object object)
        {
            if(java/util/Map.isAssignableFrom(node.getType()))
                constructMapping2ndStep((MappingNode)node, (Map)object);
            else
            if(java/util/Set.isAssignableFrom(node.getType()))
                constructSet2ndStep((MappingNode)node, (Set)object);
            else
                constructJavaBean2ndStep((MappingNode)node, object);
        }

        protected Object constructJavaBean2ndStep(MappingNode node, Object object)
        {
            flattenMapping(node, true);
            Class beanType = node.getType();
            List nodeValue = node.getValue();
            for(Iterator iterator = nodeValue.iterator(); iterator.hasNext();)
            {
                NodeTuple tuple = (NodeTuple)iterator.next();
                Node valueNode = tuple.getValueNode();
                String key = (String)constructObject(tuple.getKeyNode());
                try
                {
                    TypeDescription memberDescription = (TypeDescription)typeDefinitions.get(beanType);
                    Property property = memberDescription != null ? memberDescription.getProperty(key) : getProperty(beanType, key);
                    if(!property.isWritable())
                        throw new YAMLException((new StringBuilder()).append("No writable property '").append(key).append("' on class: ").append(beanType.getName()).toString());
                    valueNode.setType(property.getType());
                    boolean typeDetected = memberDescription != null && memberDescription.setupPropertyType(key, valueNode);
                    if(!typeDetected && valueNode.getNodeId() != NodeId.scalar)
                    {
                        Class arguments[] = property.getActualTypeArguments();
                        if(arguments != null && arguments.length > 0)
                            if(valueNode.getNodeId() == NodeId.sequence)
                            {
                                Class t = arguments[0];
                                SequenceNode snode = (SequenceNode)valueNode;
                                snode.setListType(t);
                            } else
                            if(java/util/Map.isAssignableFrom(valueNode.getType()))
                            {
                                Class keyType = arguments[0];
                                Class valueType = arguments[1];
                                MappingNode mnode = (MappingNode)valueNode;
                                mnode.setTypes(keyType, valueType);
                                mnode.setUseClassConstructor(Boolean.valueOf(true));
                            } else
                            if(java/util/Collection.isAssignableFrom(valueNode.getType()))
                            {
                                Class t = arguments[0];
                                MappingNode mnode = (MappingNode)valueNode;
                                mnode.setOnlyKeyType(t);
                                mnode.setUseClassConstructor(Boolean.valueOf(true));
                            }
                    }
                    Object value = memberDescription == null ? constructObject(valueNode) : newInstance(memberDescription, key, valueNode);
                    if((property.getType() == Float.TYPE || property.getType() == java/lang/Float) && (value instanceof Double))
                        value = Float.valueOf(((Double)value).floatValue());
                    if(property.getType() == java/lang/String && Tag.BINARY.equals(valueNode.getTag()) && (value instanceof byte[]))
                        value = new String((byte[])value);
                    if(memberDescription == null || !memberDescription.setProperty(object, key, value))
                        property.set(object, value);
                }
                catch(DuplicateKeyException e)
                {
                    throw e;
                }
                catch(Exception e)
                {
                    throw new ConstructorException((new StringBuilder()).append("Cannot create property=").append(key).append(" for JavaBean=").append(object).toString(), node.getStartMark(), e.getMessage(), valueNode.getStartMark(), e);
                }
            }

            return object;
        }

        private Object newInstance(TypeDescription memberDescription, String propertyName, Node node)
        {
            Object newInstance = memberDescription.newInstance(propertyName, node);
            if(newInstance != null)
            {
                constructedObjects.put(node, newInstance);
                return constructObjectNoCheck(node);
            } else
            {
                return constructObject(node);
            }
        }

        protected Property getProperty(Class type, String name)
        {
            return getPropertyUtils().getProperty(type, name);
        }

        final Constructor this$0;

        protected ConstructMapping()
        {
            this.this$0 = Constructor.this;
            super();
        }
    }


    public Constructor(LoaderOptions loadingConfig)
    {
        this(java/lang/Object, loadingConfig);
    }

    public Constructor(Class theRoot, LoaderOptions loadingConfig)
    {
        this(new TypeDescription(checkRoot(theRoot)), null, loadingConfig);
    }

    private static Class checkRoot(Class theRoot)
    {
        if(theRoot == null)
            throw new NullPointerException("Root class must be provided.");
        else
            return theRoot;
    }

    public Constructor(TypeDescription theRoot, LoaderOptions loadingConfig)
    {
        this(theRoot, null, loadingConfig);
    }

    public Constructor(TypeDescription theRoot, Collection moreTDs, LoaderOptions loadingConfig)
    {
        super(loadingConfig);
        if(theRoot == null)
            throw new NullPointerException("Root type must be provided.");
        yamlConstructors.put(null, new ConstructYamlObject());
        if(!java/lang/Object.equals(theRoot.getType()))
            rootTag = new Tag(theRoot.getType());
        yamlClassConstructors.put(NodeId.scalar, new ConstructScalar());
        yamlClassConstructors.put(NodeId.mapping, new ConstructMapping());
        yamlClassConstructors.put(NodeId.sequence, new ConstructSequence());
        addTypeDescription(theRoot);
        if(moreTDs != null)
        {
            TypeDescription td;
            for(Iterator iterator = moreTDs.iterator(); iterator.hasNext(); addTypeDescription(td))
                td = (TypeDescription)iterator.next();

        }
    }

    public Constructor(String theRoot, LoaderOptions loadingConfig)
        throws ClassNotFoundException
    {
        this(Class.forName(check(theRoot)), loadingConfig);
    }

    private static String check(String s)
    {
        if(s == null)
            throw new NullPointerException("Root type must be provided.");
        if(s.trim().length() == 0)
            throw new YAMLException("Root type must be provided.");
        else
            return s;
    }

    protected Class getClassForNode(Node node)
    {
        Class classForTag = (Class)typeTags.get(node.getTag());
        if(classForTag == null)
        {
            String name = node.getTag().getClassName();
            Class cl;
            try
            {
                cl = getClassForName(name);
            }
            catch(ClassNotFoundException e)
            {
                throw new YAMLException((new StringBuilder()).append("Class not found: ").append(name).toString());
            }
            typeTags.put(node.getTag(), cl);
            return cl;
        } else
        {
            return classForTag;
        }
    }

    protected Class getClassForName(String name)
        throws ClassNotFoundException
    {
        try
        {
            return Class.forName(name, true, Thread.currentThread().getContextClassLoader());
        }
        catch(ClassNotFoundException e)
        {
            return Class.forName(name);
        }
    }
}

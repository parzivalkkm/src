// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.istack.FinalArrayList;
import com.sun.xml.bind.annotation.OverrideAnnotationOf;
import com.sun.xml.bind.v2.model.annotation.*;
import com.sun.xml.bind.v2.model.core.*;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.runtime.IllegalAnnotationException;
import com.sun.xml.bind.v2.runtime.Location;
import com.sun.xml.bind.v2.util.EditDistance;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.*;
import javax.xml.bind.annotation.*;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            TypeInfoImpl, PropertyInfoImpl, DummyPropertyInfo, ReferencePropertyInfoImpl, 
//            AttributePropertyInfoImpl, ValuePropertyInfoImpl, ElementPropertyInfoImpl, MapPropertyInfoImpl, 
//            FieldPropertySeed, GetterSetterPropertySeed, ModelBuilder, PropertySeed, 
//            Messages

public class ClassInfoImpl extends TypeInfoImpl
    implements ClassInfo, Element
{
    private static final class PropertyGroup extends Enum
    {

        public static PropertyGroup[] values()
        {
            return (PropertyGroup[])$VALUES.clone();
        }

        public static PropertyGroup valueOf(String name)
        {
            return (PropertyGroup)Enum.valueOf(com/sun/xml/bind/v2/model/impl/ClassInfoImpl$PropertyGroup, name);
        }

        boolean allows(SecondaryAnnotation a)
        {
            return (allowedsecondaryAnnotations & a.bitMask) == 0;
        }

        public static final PropertyGroup TRANSIENT;
        public static final PropertyGroup ANY_ATTRIBUTE;
        public static final PropertyGroup ATTRIBUTE;
        public static final PropertyGroup VALUE;
        public static final PropertyGroup ELEMENT;
        public static final PropertyGroup ELEMENT_REF;
        public static final PropertyGroup MAP;
        final int allowedsecondaryAnnotations;
        private static final PropertyGroup $VALUES[];
        static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/model/impl/ClassInfoImpl.desiredAssertionStatus();

        static 
        {
            TRANSIENT = new PropertyGroup("TRANSIENT", 0, new boolean[] {
                false, false, false, false, false, false
            });
            ANY_ATTRIBUTE = new PropertyGroup("ANY_ATTRIBUTE", 1, new boolean[] {
                true, false, false, false, false, false
            });
            ATTRIBUTE = new PropertyGroup("ATTRIBUTE", 2, new boolean[] {
                true, true, true, false, true, true
            });
            VALUE = new PropertyGroup("VALUE", 3, new boolean[] {
                true, true, true, false, true, true
            });
            ELEMENT = new PropertyGroup("ELEMENT", 4, new boolean[] {
                true, true, true, true, true, true
            });
            ELEMENT_REF = new PropertyGroup("ELEMENT_REF", 5, new boolean[] {
                true, false, false, true, false, false
            });
            MAP = new PropertyGroup("MAP", 6, new boolean[] {
                false, false, false, true, false, false
            });
            $VALUES = (new PropertyGroup[] {
                TRANSIENT, ANY_ATTRIBUTE, ATTRIBUTE, VALUE, ELEMENT, ELEMENT_REF, MAP
            });
        }

        private transient PropertyGroup(String s, int j, boolean bits[])
        {
            super(s, j);
            int mask = 0;
            if(!$assertionsDisabled && bits.length != ClassInfoImpl.SECONDARY_ANNOTATIONS.length)
                throw new AssertionError();
            for(int i = 0; i < bits.length; i++)
                if(bits[i])
                    mask |= ClassInfoImpl.SECONDARY_ANNOTATIONS[i].bitMask;

            allowedsecondaryAnnotations = ~mask;
        }
    }

    private static final class SecondaryAnnotation extends Enum
    {

        public static SecondaryAnnotation[] values()
        {
            return (SecondaryAnnotation[])$VALUES.clone();
        }

        public static SecondaryAnnotation valueOf(String name)
        {
            return (SecondaryAnnotation)Enum.valueOf(com/sun/xml/bind/v2/model/impl/ClassInfoImpl$SecondaryAnnotation, name);
        }

        public static final SecondaryAnnotation JAVA_TYPE;
        public static final SecondaryAnnotation ID_IDREF;
        public static final SecondaryAnnotation BINARY;
        public static final SecondaryAnnotation ELEMENT_WRAPPER;
        public static final SecondaryAnnotation LIST;
        public static final SecondaryAnnotation SCHEMA_TYPE;
        final int bitMask;
        final Class members[];
        private static final SecondaryAnnotation $VALUES[];

        static 
        {
            JAVA_TYPE = new SecondaryAnnotation("JAVA_TYPE", 0, 1, new Class[] {
                javax/xml/bind/annotation/adapters/XmlJavaTypeAdapter
            });
            ID_IDREF = new SecondaryAnnotation("ID_IDREF", 1, 2, new Class[] {
                javax/xml/bind/annotation/XmlID, javax/xml/bind/annotation/XmlIDREF
            });
            BINARY = new SecondaryAnnotation("BINARY", 2, 4, new Class[] {
                javax/xml/bind/annotation/XmlInlineBinaryData, javax/xml/bind/annotation/XmlMimeType, javax/xml/bind/annotation/XmlAttachmentRef
            });
            ELEMENT_WRAPPER = new SecondaryAnnotation("ELEMENT_WRAPPER", 3, 8, new Class[] {
                javax/xml/bind/annotation/XmlElementWrapper
            });
            LIST = new SecondaryAnnotation("LIST", 4, 16, new Class[] {
                javax/xml/bind/annotation/XmlList
            });
            SCHEMA_TYPE = new SecondaryAnnotation("SCHEMA_TYPE", 5, 32, new Class[] {
                javax/xml/bind/annotation/XmlSchemaType
            });
            $VALUES = (new SecondaryAnnotation[] {
                JAVA_TYPE, ID_IDREF, BINARY, ELEMENT_WRAPPER, LIST, SCHEMA_TYPE
            });
        }

        private transient SecondaryAnnotation(String s, int i, int bitMask, Class members[])
        {
            super(s, i);
            this.bitMask = bitMask;
            this.members = members;
        }
    }

    private static final class DuplicateException extends Exception
    {

        final Annotation a1;
        final Annotation a2;

        public DuplicateException(Annotation a1, Annotation a2)
        {
            this.a1 = a1;
            this.a2 = a2;
        }
    }

    private static final class ConflictException extends Exception
    {

        final List annotations;

        public ConflictException(List one)
        {
            annotations = one;
        }
    }

    private final class PropertySorter extends HashMap
        implements Comparator
    {

        public int compare(PropertyInfoImpl o1, PropertyInfoImpl o2)
        {
            int lhs = checkedGet(o1);
            int rhs = checkedGet(o2);
            return lhs - rhs;
        }

        private int checkedGet(PropertyInfoImpl p)
        {
            Integer i = (Integer)get(p.getName());
            if(i == null)
            {
                if(p.kind().isOrdered)
                    builder.reportError(new IllegalAnnotationException(Messages.PROPERTY_MISSING_FROM_ORDER.format(new Object[] {
                        p.getName()
                    }), p));
                i = Integer.valueOf(size());
                put(p.getName(), i);
            }
            int ii = i.intValue();
            if(ii < used.length)
            {
                if(used[ii] != null && used[ii] != p)
                {
                    if(collidedNames == null)
                        collidedNames = new HashSet();
                    if(collidedNames.add(p.getName()))
                        builder.reportError(new IllegalAnnotationException(Messages.DUPLICATE_PROPERTIES.format(new Object[] {
                            p.getName()
                        }), p, used[ii]));
                }
                used[ii] = p;
            }
            return i.intValue();
        }

        public void checkUnusedProperties()
        {
            for(int i = 0; i < used.length; i++)
            {
                if(used[i] != null)
                    continue;
                String unusedName = propOrder[i];
                String nearest = EditDistance.findNearest(unusedName, new AbstractList() {

                    public String get(int index)
                    {
                        return ((PropertyInfoImpl)properties.get(index)).getName();
                    }

                    public int size()
                    {
                        return properties.size();
                    }

                    public volatile Object get(int j)
                    {
                        return get(j);
                    }

                    final PropertySorter this$1;

                
                {
                    this.this$1 = PropertySorter.this;
                    super();
                }
                }
);
                boolean isOverriding = i <= properties.size() - 1 ? ((PropertyInfoImpl)properties.get(i)).hasAnnotation(com/sun/xml/bind/annotation/OverrideAnnotationOf) : false;
                if(!isOverriding)
                    builder.reportError(new IllegalAnnotationException(Messages.PROPERTY_ORDER_CONTAINS_UNUSED_ENTRY.format(new Object[] {
                        unusedName, nearest
                    }), ClassInfoImpl.this));
            }

        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((PropertyInfoImpl)obj, (PropertyInfoImpl)obj1);
        }

        PropertyInfoImpl used[];
        private Set collidedNames;
        final ClassInfoImpl this$0;


        PropertySorter()
        {
            this$0 = ClassInfoImpl.this;
            super(propOrder.length);
            used = new PropertyInfoImpl[propOrder.length];
            String as[] = propOrder;
            int i = as.length;
            for(int j = 0; j < i; j++)
            {
                String name = as[j];
                if(put(name, Integer.valueOf(size())) != null)
                    builder.reportError(new IllegalAnnotationException(Messages.DUPLICATE_ENTRY_IN_PROP_ORDER.format(new Object[] {
                        name
                    }), ClassInfoImpl.this));
            }

        }
    }


    ClassInfoImpl(ModelBuilder builder, Locatable upstream, Object clazz)
    {
        super(builder, upstream);
        baseClassComputed = false;
        hasSubClasses = false;
        factoryMethod = null;
        this.clazz = clazz;
        if(!$assertionsDisabled && clazz == null)
            throw new AssertionError();
        elementName = parseElementName(clazz);
        XmlType t = (XmlType)reader().getClassAnnotation(javax/xml/bind/annotation/XmlType, clazz, this);
        typeName = parseTypeName(clazz, t);
        if(t != null)
        {
            String propOrder[] = t.propOrder();
            if(propOrder.length == 0)
                this.propOrder = null;
            else
            if(propOrder[0].length() == 0)
                this.propOrder = DEFAULT_ORDER;
            else
                this.propOrder = propOrder;
        } else
        {
            this.propOrder = DEFAULT_ORDER;
        }
        XmlAccessorOrder xao = (XmlAccessorOrder)reader().getPackageAnnotation(javax/xml/bind/annotation/XmlAccessorOrder, clazz, this);
        if(xao != null && xao.value() == XmlAccessOrder.UNDEFINED)
            this.propOrder = null;
        xao = (XmlAccessorOrder)reader().getClassAnnotation(javax/xml/bind/annotation/XmlAccessorOrder, clazz, this);
        if(xao != null && xao.value() == XmlAccessOrder.UNDEFINED)
            this.propOrder = null;
        if(nav().isInterface(clazz))
            builder.reportError(new IllegalAnnotationException(Messages.CANT_HANDLE_INTERFACE.format(new Object[] {
                nav().getClassName(clazz)
            }), this));
        if(!hasFactoryConstructor(t) && !nav().hasDefaultConstructor(clazz))
            if(nav().isInnerClass(clazz))
                builder.reportError(new IllegalAnnotationException(Messages.CANT_HANDLE_INNER_CLASS.format(new Object[] {
                    nav().getClassName(clazz)
                }), this));
            else
            if(elementName != null)
                builder.reportError(new IllegalAnnotationException(Messages.NO_DEFAULT_CONSTRUCTOR.format(new Object[] {
                    nav().getClassName(clazz)
                }), this));
    }

    public ClassInfoImpl getBaseClass()
    {
        if(!baseClassComputed)
        {
            Object s = nav().getSuperClass(clazz);
            if(s == null || s == nav().asDecl(java/lang/Object))
            {
                baseClass = null;
            } else
            {
                NonElement b = builder.getClassInfo(s, true, this);
                if(b instanceof ClassInfoImpl)
                {
                    baseClass = (ClassInfoImpl)b;
                    baseClass.hasSubClasses = true;
                } else
                {
                    baseClass = null;
                }
            }
            baseClassComputed = true;
        }
        return baseClass;
    }

    public final Element getSubstitutionHead()
    {
        ClassInfoImpl c;
        for(c = getBaseClass(); c != null && !c.isElement(); c = c.getBaseClass());
        return c;
    }

    public final Object getClazz()
    {
        return clazz;
    }

    /**
     * @deprecated Method getScope is deprecated
     */

    public ClassInfoImpl getScope()
    {
        return null;
    }

    public final Object getType()
    {
        return nav().use(clazz);
    }

    public boolean canBeReferencedByIDREF()
    {
        for(Iterator iterator = getProperties().iterator(); iterator.hasNext();)
        {
            PropertyInfo p = (PropertyInfo)iterator.next();
            if(p.id() == ID.ID)
                return true;
        }

        ClassInfoImpl base = getBaseClass();
        if(base != null)
            return base.canBeReferencedByIDREF();
        else
            return false;
    }

    public final String getName()
    {
        return nav().getClassName(clazz);
    }

    public Annotation readAnnotation(Class a)
    {
        return reader().getClassAnnotation(a, clazz, this);
    }

    public Element asElement()
    {
        if(isElement())
            return this;
        else
            return null;
    }

    public List getProperties()
    {
        PropertyInfoImpl vp;
        PropertyInfoImpl ep;
        Iterator iterator1;
        if(properties != null)
            return properties;
        XmlAccessType at = getAccessType();
        properties = new FinalArrayList();
        findFieldProperties(clazz, at);
        findGetterSetterProperties(at);
        if(propOrder == DEFAULT_ORDER || propOrder == null)
        {
            XmlAccessOrder ao = getAccessorOrder();
            if(ao == XmlAccessOrder.ALPHABETICAL)
                Collections.sort(properties);
        } else
        {
            PropertySorter sorter = new PropertySorter();
            PropertyInfoImpl p;
            for(Iterator iterator = properties.iterator(); iterator.hasNext(); sorter.checkedGet(p))
                p = (PropertyInfoImpl)iterator.next();

            Collections.sort(properties, sorter);
            sorter.checkUnusedProperties();
        }
        vp = null;
        ep = null;
        iterator1 = properties.iterator();
        break MISSING_BLOCK_LABEL_153;
        if($assertionsDisabled) goto _L2; else goto _L1
_L1:
        throw new AssertionError();
_L2:
        do
        {
            if(!iterator1.hasNext())
                break;
            PropertyInfoImpl p = (PropertyInfoImpl)iterator1.next();
            static class _cls1
            {

                static final int $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[];
                static final int $SwitchMap$com$sun$xml$bind$v2$model$impl$ClassInfoImpl$PropertyGroup[];

                static 
                {
                    $SwitchMap$com$sun$xml$bind$v2$model$impl$ClassInfoImpl$PropertyGroup = new int[PropertyGroup.values().length];
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$impl$ClassInfoImpl$PropertyGroup[PropertyGroup.TRANSIENT.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$impl$ClassInfoImpl$PropertyGroup[PropertyGroup.ANY_ATTRIBUTE.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$impl$ClassInfoImpl$PropertyGroup[PropertyGroup.ATTRIBUTE.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror2) { }
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$impl$ClassInfoImpl$PropertyGroup[PropertyGroup.VALUE.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError nosuchfielderror3) { }
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$impl$ClassInfoImpl$PropertyGroup[PropertyGroup.ELEMENT.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError nosuchfielderror4) { }
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$impl$ClassInfoImpl$PropertyGroup[PropertyGroup.ELEMENT_REF.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError nosuchfielderror5) { }
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$impl$ClassInfoImpl$PropertyGroup[PropertyGroup.MAP.ordinal()] = 7;
                    }
                    catch(NoSuchFieldError nosuchfielderror6) { }
                    $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind = new int[PropertyKind.values().length];
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.ELEMENT.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror7) { }
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.REFERENCE.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror8) { }
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.MAP.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror9) { }
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.VALUE.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError nosuchfielderror10) { }
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.ATTRIBUTE.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError nosuchfielderror11) { }
                }
            }

            switch(_cls1..SwitchMap.com.sun.xml.bind.v2.model.core.PropertyKind[p.kind().ordinal()])
            {
            default:
                continue; /* Loop/switch isn't completed */

            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
                ep = p;
                break;

            case 5: // '\005'
                break;

            case 4: // '\004'
                if(vp != null)
                    builder.reportError(new IllegalAnnotationException(Messages.MULTIPLE_VALUE_PROPERTY.format(new Object[0]), vp, p));
                if(getBaseClass() != null)
                    builder.reportError(new IllegalAnnotationException(Messages.XMLVALUE_IN_DERIVED_TYPE.format(new Object[0]), p));
                vp = p;
                break;
            }
        } while(true);
        if(ep != null && vp != null)
            builder.reportError(new IllegalAnnotationException(Messages.ELEMENT_AND_VALUE_PROPERTY.format(new Object[0]), vp, ep));
        return properties;
    }

    private void findFieldProperties(Object c, XmlAccessType at)
    {
        Object sc = nav().getSuperClass(c);
        if(shouldRecurseSuperClass(sc))
            findFieldProperties(sc, at);
        Iterator iterator = nav().getDeclaredFields(c).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object f = iterator.next();
            Annotation annotations[] = reader().getAllFieldAnnotations(f, this);
            boolean isDummy = reader().hasFieldAnnotation(com/sun/xml/bind/annotation/OverrideAnnotationOf, f);
            if(nav().isTransient(f))
            {
                if(hasJAXBAnnotation(annotations))
                    builder.reportError(new IllegalAnnotationException(Messages.TRANSIENT_FIELD_NOT_BINDABLE.format(new Object[] {
                        nav().getFieldName(f)
                    }), getSomeJAXBAnnotation(annotations)));
            } else
            if(nav().isStaticField(f))
            {
                if(hasJAXBAnnotation(annotations))
                    addProperty(createFieldSeed(f), annotations, false);
            } else
            {
                if(at == XmlAccessType.FIELD || at == XmlAccessType.PUBLIC_MEMBER && nav().isPublicField(f) || hasJAXBAnnotation(annotations))
                    if(isDummy)
                    {
                        ClassInfo top;
                        for(top = getBaseClass(); top != null && top.getProperty("content") == null; top = top.getBaseClass());
                        DummyPropertyInfo prop = (DummyPropertyInfo)top.getProperty("content");
                        PropertySeed seed = createFieldSeed(f);
                        prop.addType(createReferenceProperty(seed));
                    } else
                    {
                        addProperty(createFieldSeed(f), annotations, false);
                    }
                checkFieldXmlLocation(f);
            }
        } while(true);
    }

    public final boolean hasValueProperty()
    {
        ClassInfoImpl bc = getBaseClass();
        if(bc != null && bc.hasValueProperty())
            return true;
        for(Iterator iterator = getProperties().iterator(); iterator.hasNext();)
        {
            PropertyInfo p = (PropertyInfo)iterator.next();
            if(p instanceof ValuePropertyInfo)
                return true;
        }

        return false;
    }

    public PropertyInfo getProperty(String name)
    {
        for(Iterator iterator = getProperties().iterator(); iterator.hasNext();)
        {
            PropertyInfo p = (PropertyInfo)iterator.next();
            if(p.getName().equals(name))
                return p;
        }

        return null;
    }

    protected void checkFieldXmlLocation(Object obj)
    {
    }

    private Annotation getClassOrPackageAnnotation(Class type)
    {
        Annotation t = reader().getClassAnnotation(type, clazz, this);
        if(t != null)
            return t;
        else
            return reader().getPackageAnnotation(type, clazz, this);
    }

    private XmlAccessType getAccessType()
    {
        XmlAccessorType xat = (XmlAccessorType)getClassOrPackageAnnotation(javax/xml/bind/annotation/XmlAccessorType);
        if(xat != null)
            return xat.value();
        else
            return XmlAccessType.PUBLIC_MEMBER;
    }

    private XmlAccessOrder getAccessorOrder()
    {
        XmlAccessorOrder xao = (XmlAccessorOrder)getClassOrPackageAnnotation(javax/xml/bind/annotation/XmlAccessorOrder);
        if(xao != null)
            return xao.value();
        else
            return XmlAccessOrder.UNDEFINED;
    }

    public boolean hasProperties()
    {
        return !properties.isEmpty();
    }

    private static transient Object pickOne(Object args[])
    {
        Object aobj[] = args;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object arg = aobj[j];
            if(arg != null)
                return arg;
        }

        return null;
    }

    private static transient List makeSet(Object args[])
    {
        List l = new FinalArrayList();
        Object aobj[] = args;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object arg = aobj[j];
            if(arg != null)
                l.add(arg);
        }

        return l;
    }

    private void checkConflict(Annotation a, Annotation b)
        throws DuplicateException
    {
        if(!$assertionsDisabled && b == null)
            throw new AssertionError();
        if(a != null)
            throw new DuplicateException(a, b);
        else
            return;
    }

    private void addProperty(PropertySeed seed, Annotation annotations[], boolean dummy)
    {
        XmlTransient t;
        XmlAnyAttribute aa;
        XmlAttribute a;
        XmlValue v;
        XmlElement e1;
        XmlElements e2;
        XmlElementRef r1;
        XmlElementRefs r2;
        XmlAnyElement xae;
        XmlMixed mx;
        OverrideAnnotationOf ov;
        int secondaryAnnotations;
        t = null;
        aa = null;
        a = null;
        v = null;
        e1 = null;
        e2 = null;
        r1 = null;
        r2 = null;
        xae = null;
        mx = null;
        ov = null;
        secondaryAnnotations = 0;
        PropertyGroup group;
        SecondaryAnnotation asecondaryannotation[];
        int j;
        int k;
        Annotation aannotation[] = annotations;
        int groupCount = aannotation.length;
        for(int i = 0; i < groupCount; i++)
        {
            Annotation ann = aannotation[i];
            Integer index = (Integer)ANNOTATION_NUMBER_MAP.get(ann.annotationType());
            if(index == null)
                continue;
            switch(index.intValue())
            {
            case 0: // '\0'
                checkConflict(t, ann);
                t = (XmlTransient)ann;
                break;

            case 1: // '\001'
                checkConflict(aa, ann);
                aa = (XmlAnyAttribute)ann;
                break;

            case 2: // '\002'
                checkConflict(a, ann);
                a = (XmlAttribute)ann;
                break;

            case 3: // '\003'
                checkConflict(v, ann);
                v = (XmlValue)ann;
                break;

            case 4: // '\004'
                checkConflict(e1, ann);
                e1 = (XmlElement)ann;
                break;

            case 5: // '\005'
                checkConflict(e2, ann);
                e2 = (XmlElements)ann;
                break;

            case 6: // '\006'
                checkConflict(r1, ann);
                r1 = (XmlElementRef)ann;
                break;

            case 7: // '\007'
                checkConflict(r2, ann);
                r2 = (XmlElementRefs)ann;
                break;

            case 8: // '\b'
                checkConflict(xae, ann);
                xae = (XmlAnyElement)ann;
                break;

            case 9: // '\t'
                checkConflict(mx, ann);
                mx = (XmlMixed)ann;
                break;

            case 10: // '\n'
                checkConflict(ov, ann);
                ov = (OverrideAnnotationOf)ann;
                break;

            default:
                secondaryAnnotations |= 1 << index.intValue() - 20;
                break;
            }
        }

        group = null;
        groupCount = 0;
        if(t != null)
        {
            group = PropertyGroup.TRANSIENT;
            groupCount++;
        }
        if(aa != null)
        {
            group = PropertyGroup.ANY_ATTRIBUTE;
            groupCount++;
        }
        if(a != null)
        {
            group = PropertyGroup.ATTRIBUTE;
            groupCount++;
        }
        if(v != null)
        {
            group = PropertyGroup.VALUE;
            groupCount++;
        }
        if(e1 != null || e2 != null)
        {
            group = PropertyGroup.ELEMENT;
            groupCount++;
        }
        if(r1 != null || r2 != null || xae != null || mx != null || ov != null)
        {
            group = PropertyGroup.ELEMENT_REF;
            groupCount++;
        }
        if(groupCount > 1)
        {
            List err = makeSet(new Annotation[] {
                t, aa, a, v, (Annotation)pickOne(new Annotation[] {
                    e1, e2
                }), (Annotation)pickOne(new Annotation[] {
                    r1, r2, xae
                })
            });
            throw new ConflictException(err);
        }
        if(group == null)
        {
            if(!$assertionsDisabled && groupCount != 0)
                throw new AssertionError();
            if(nav().isSubClassOf(seed.getRawType(), nav().ref(java/util/Map)) && !seed.hasAnnotation(javax/xml/bind/annotation/adapters/XmlJavaTypeAdapter))
                group = PropertyGroup.MAP;
            else
                group = PropertyGroup.ELEMENT;
        } else
        if(group.equals(PropertyGroup.ELEMENT) && nav().isSubClassOf(seed.getRawType(), nav().ref(java/util/Map)) && !seed.hasAnnotation(javax/xml/bind/annotation/adapters/XmlJavaTypeAdapter))
            group = PropertyGroup.MAP;
        if((secondaryAnnotations & group.allowedsecondaryAnnotations) == 0)
            break MISSING_BLOCK_LABEL_869;
        asecondaryannotation = SECONDARY_ANNOTATIONS;
        j = asecondaryannotation.length;
        k = 0;
_L4:
        Class aclass[];
        int l;
        int i1;
        if(k >= j)
            break MISSING_BLOCK_LABEL_855;
        SecondaryAnnotation sa = asecondaryannotation[k];
        if(group.allows(sa))
            break MISSING_BLOCK_LABEL_849;
        aclass = sa.members;
        l = aclass.length;
        i1 = 0;
_L2:
        if(i1 >= l)
            break MISSING_BLOCK_LABEL_849;
        Class m = aclass[i1];
        Annotation offender = seed.readAnnotation(m);
        if(offender != null)
        {
            builder.reportError(new IllegalAnnotationException(Messages.ANNOTATION_NOT_ALLOWED.format(new Object[] {
                m.getSimpleName()
            }), offender));
            return;
        }
        i1++;
        if(true) goto _L2; else goto _L1
_L1:
        k++;
        if(true) goto _L4; else goto _L3
_L3:
        if(!$assertionsDisabled)
            throw new AssertionError();
        _cls1..SwitchMap.com.sun.xml.bind.v2.model.impl.ClassInfoImpl.PropertyGroup[group.ordinal()];
        JVM INSTR tableswitch 1 7: default 1167
    //                   1 920
    //                   2 921
    //                   3 1097
    //                   4 1111
    //                   5 1125
    //                   6 1139
    //                   7 1153;
           goto _L5 _L6 _L7 _L8 _L9 _L10 _L11 _L12
_L6:
        return;
_L7:
        if(attributeWildcard != null)
        {
            builder.reportError(new IllegalAnnotationException(Messages.TWO_ATTRIBUTE_WILDCARDS.format(new Object[] {
                nav().getClassName(getClazz())
            }), aa, attributeWildcard));
            return;
        }
        attributeWildcard = seed;
        if(inheritsAttributeWildcard())
        {
            builder.reportError(new IllegalAnnotationException(Messages.SUPER_CLASS_HAS_WILDCARD.format(new Object[0]), aa, getInheritedAttributeWildcard()));
            return;
        }
        try
        {
            if(!nav().isSubClassOf(seed.getRawType(), nav().ref(java/util/Map)))
            {
                builder.reportError(new IllegalAnnotationException(Messages.INVALID_ATTRIBUTE_WILDCARD_TYPE.format(new Object[] {
                    nav().getTypeName(seed.getRawType())
                }), aa, getInheritedAttributeWildcard()));
                return;
            } else
            {
                return;
            }
        }
        catch(ConflictException x)
        {
            List err = x.annotations;
            builder.reportError(new IllegalAnnotationException(Messages.MUTUALLY_EXCLUSIVE_ANNOTATIONS.format(new Object[] {
                (new StringBuilder()).append(nav().getClassName(getClazz())).append('#').append(seed.getName()).toString(), ((Annotation)err.get(0)).annotationType().getName(), ((Annotation)err.get(1)).annotationType().getName()
            }), (Annotation)err.get(0), (Annotation)err.get(1)));
        }
        catch(DuplicateException e)
        {
            builder.reportError(new IllegalAnnotationException(Messages.DUPLICATE_ANNOTATIONS.format(new Object[] {
                e.a1.annotationType().getName()
            }), e.a1, e.a2));
        }
        break; /* Loop/switch isn't completed */
_L8:
        properties.add(createAttributeProperty(seed));
        return;
_L9:
        properties.add(createValueProperty(seed));
        return;
_L10:
        properties.add(createElementProperty(seed));
        return;
_L11:
        properties.add(createReferenceProperty(seed));
        return;
_L12:
        properties.add(createMapProperty(seed));
        return;
_L5:
        if(!$assertionsDisabled)
            throw new AssertionError();
        break; /* Loop/switch isn't completed */
    }

    protected ReferencePropertyInfoImpl createReferenceProperty(PropertySeed seed)
    {
        return new ReferencePropertyInfoImpl(this, seed);
    }

    protected AttributePropertyInfoImpl createAttributeProperty(PropertySeed seed)
    {
        return new AttributePropertyInfoImpl(this, seed);
    }

    protected ValuePropertyInfoImpl createValueProperty(PropertySeed seed)
    {
        return new ValuePropertyInfoImpl(this, seed);
    }

    protected ElementPropertyInfoImpl createElementProperty(PropertySeed seed)
    {
        return new ElementPropertyInfoImpl(this, seed);
    }

    protected MapPropertyInfoImpl createMapProperty(PropertySeed seed)
    {
        return new MapPropertyInfoImpl(this, seed);
    }

    private void findGetterSetterProperties(XmlAccessType at)
    {
        Map getters = new LinkedHashMap();
        Map setters = new LinkedHashMap();
        Object c = clazz;
        do
        {
            collectGetterSetters(clazz, getters, setters);
            c = nav().getSuperClass(c);
        } while(shouldRecurseSuperClass(c));
        Set complete = new TreeSet(getters.keySet());
        complete.retainAll(setters.keySet());
        resurrect(getters, complete);
        resurrect(setters, complete);
        Iterator iterator = complete.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String name = (String)iterator.next();
            Object getter = getters.get(name);
            Object setter = setters.get(name);
            Annotation ga[] = getter == null ? EMPTY_ANNOTATIONS : reader().getAllMethodAnnotations(getter, new MethodLocatable(this, getter, nav()));
            Annotation sa[] = setter == null ? EMPTY_ANNOTATIONS : reader().getAllMethodAnnotations(setter, new MethodLocatable(this, setter, nav()));
            boolean hasAnnotation = hasJAXBAnnotation(ga) || hasJAXBAnnotation(sa);
            boolean isOverriding = false;
            if(!hasAnnotation)
                isOverriding = getter != null && nav().isOverriding(getter, c) && setter != null && nav().isOverriding(setter, c);
            if(at == XmlAccessType.PROPERTY && !isOverriding || at == XmlAccessType.PUBLIC_MEMBER && isConsideredPublic(getter) && isConsideredPublic(setter) && !isOverriding || hasAnnotation)
                if(getter != null && setter != null && !nav().isSameType(nav().getReturnType(getter), nav().getMethodParameters(setter)[0]))
                {
                    builder.reportError(new IllegalAnnotationException(Messages.GETTER_SETTER_INCOMPATIBLE_TYPE.format(new Object[] {
                        nav().getTypeName(nav().getReturnType(getter)), nav().getTypeName(nav().getMethodParameters(setter)[0])
                    }), new MethodLocatable(this, getter, nav()), new MethodLocatable(this, setter, nav())));
                } else
                {
                    Annotation r[];
                    if(ga.length == 0)
                        r = sa;
                    else
                    if(sa.length == 0)
                    {
                        r = ga;
                    } else
                    {
                        r = new Annotation[ga.length + sa.length];
                        System.arraycopy(ga, 0, r, 0, ga.length);
                        System.arraycopy(sa, 0, r, ga.length, sa.length);
                    }
                    addProperty(createAccessorSeed(getter, setter), r, false);
                }
        } while(true);
        getters.keySet().removeAll(complete);
        setters.keySet().removeAll(complete);
    }

    private void collectGetterSetters(Object c, Map getters, Map setters)
    {
        Object sc = nav().getSuperClass(c);
        if(shouldRecurseSuperClass(sc))
            collectGetterSetters(sc, getters, setters);
        Collection methods = nav().getDeclaredMethods(c);
        Map allSetters = new LinkedHashMap();
        Iterator iterator = methods.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object method = iterator.next();
            boolean used = false;
            if(!nav().isBridgeMethod(method))
            {
                String name = nav().getMethodName(method);
                int arity = nav().getMethodParameters(method).length;
                if(nav().isStaticMethod(method))
                {
                    ensureNoAnnotation(method);
                } else
                {
                    String propName = getPropertyNameFromGetMethod(name);
                    if(propName != null && arity == 0)
                    {
                        getters.put(propName, method);
                        used = true;
                    }
                    propName = getPropertyNameFromSetMethod(name);
                    if(propName != null && arity == 1)
                    {
                        List propSetters = (List)allSetters.get(propName);
                        if(null == propSetters)
                        {
                            propSetters = new ArrayList();
                            allSetters.put(propName, propSetters);
                        }
                        propSetters.add(method);
                        used = true;
                    }
                    if(!used)
                        ensureNoAnnotation(method);
                }
            }
        } while(true);
        iterator = getters.entrySet().iterator();
label0:
        do
        {
            if(!iterator.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            String propName = (String)entry.getKey();
            Object getter = entry.getValue();
            List propSetters = (List)allSetters.remove(propName);
            if(null == propSetters)
                continue;
            Object getterType = nav().getReturnType(getter);
            Iterator iterator2 = propSetters.iterator();
            Object setter;
            Object setterType;
            do
            {
                if(!iterator2.hasNext())
                    continue label0;
                setter = iterator2.next();
                setterType = nav().getMethodParameters(setter)[0];
            } while(!nav().isSameType(setterType, getterType));
            setters.put(propName, setter);
        } while(true);
        java.util.Map.Entry e;
        for(Iterator iterator1 = allSetters.entrySet().iterator(); iterator1.hasNext(); setters.put(e.getKey(), ((List)e.getValue()).get(0)))
            e = (java.util.Map.Entry)iterator1.next();

    }

    private boolean shouldRecurseSuperClass(Object sc)
    {
        return sc != null && (builder.isReplaced(sc) || reader().hasClassAnnotation(sc, javax/xml/bind/annotation/XmlTransient));
    }

    private boolean isConsideredPublic(Object m)
    {
        return m == null || nav().isPublicMethod(m);
    }

    private void resurrect(Map methods, Set complete)
    {
        Iterator iterator = methods.entrySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            java.util.Map.Entry e = (java.util.Map.Entry)iterator.next();
            if(!complete.contains(e.getKey()) && hasJAXBAnnotation(reader().getAllMethodAnnotations(e.getValue(), this)))
                complete.add(e.getKey());
        } while(true);
    }

    private void ensureNoAnnotation(Object method)
    {
        Annotation annotations[] = reader().getAllMethodAnnotations(method, this);
        Annotation aannotation[] = annotations;
        int i = aannotation.length;
        for(int j = 0; j < i; j++)
        {
            Annotation a = aannotation[j];
            if(isJAXBAnnotation(a))
            {
                builder.reportError(new IllegalAnnotationException(Messages.ANNOTATION_ON_WRONG_METHOD.format(new Object[0]), a));
                return;
            }
        }

    }

    private static boolean isJAXBAnnotation(Annotation a)
    {
        return ANNOTATION_NUMBER_MAP.containsKey(a.annotationType());
    }

    private static boolean hasJAXBAnnotation(Annotation annotations[])
    {
        return getSomeJAXBAnnotation(annotations) != null;
    }

    private static Annotation getSomeJAXBAnnotation(Annotation annotations[])
    {
        Annotation aannotation[] = annotations;
        int i = aannotation.length;
        for(int j = 0; j < i; j++)
        {
            Annotation a = aannotation[j];
            if(isJAXBAnnotation(a))
                return a;
        }

        return null;
    }

    private static String getPropertyNameFromGetMethod(String name)
    {
        if(name.startsWith("get") && name.length() > 3)
            return name.substring(3);
        if(name.startsWith("is") && name.length() > 2)
            return name.substring(2);
        else
            return null;
    }

    private static String getPropertyNameFromSetMethod(String name)
    {
        if(name.startsWith("set") && name.length() > 3)
            return name.substring(3);
        else
            return null;
    }

    protected PropertySeed createFieldSeed(Object f)
    {
        return new FieldPropertySeed(this, f);
    }

    protected PropertySeed createAccessorSeed(Object getter, Object setter)
    {
        return new GetterSetterPropertySeed(this, getter, setter);
    }

    public final boolean isElement()
    {
        return elementName != null;
    }

    public boolean isAbstract()
    {
        return nav().isAbstract(clazz);
    }

    public boolean isOrdered()
    {
        return propOrder != null;
    }

    public final boolean isFinal()
    {
        return nav().isFinal(clazz);
    }

    public final boolean hasSubClasses()
    {
        return hasSubClasses;
    }

    public final boolean hasAttributeWildcard()
    {
        return declaresAttributeWildcard() || inheritsAttributeWildcard();
    }

    public final boolean inheritsAttributeWildcard()
    {
        return getInheritedAttributeWildcard() != null;
    }

    public final boolean declaresAttributeWildcard()
    {
        return attributeWildcard != null;
    }

    private PropertySeed getInheritedAttributeWildcard()
    {
        for(ClassInfoImpl c = getBaseClass(); c != null; c = c.getBaseClass())
            if(c.attributeWildcard != null)
                return c.attributeWildcard;

        return null;
    }

    public final QName getElementName()
    {
        return elementName;
    }

    public final QName getTypeName()
    {
        return typeName;
    }

    public final boolean isSimpleType()
    {
        List props = getProperties();
        if(props.size() != 1)
            return false;
        else
            return ((PropertyInfo)props.get(0)).kind() == PropertyKind.VALUE;
    }

    void link()
    {
        getProperties();
        Map names = new HashMap();
        Iterator iterator = properties.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PropertyInfoImpl p = (PropertyInfoImpl)iterator.next();
            p.link();
            PropertyInfoImpl old = (PropertyInfoImpl)names.put(p.getName(), p);
            if(old != null)
                builder.reportError(new IllegalAnnotationException(Messages.PROPERTY_COLLISION.format(new Object[] {
                    p.getName()
                }), p, old));
        } while(true);
        super.link();
    }

    public Location getLocation()
    {
        return nav().getClassLocation(clazz);
    }

    private boolean hasFactoryConstructor(XmlType t)
    {
        if(t == null)
            return false;
        String method = t.factoryMethod();
        Object fClass = reader().getClassValue(t, "factoryClass");
        if(method.length() > 0)
        {
            if(nav().isSameType(fClass, nav().ref(javax/xml/bind/annotation/XmlType$DEFAULT)))
                fClass = nav().use(clazz);
            Iterator iterator = nav().getDeclaredMethods(nav().asDecl(fClass)).iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Object m = iterator.next();
                if(!nav().getMethodName(m).equals(method) || !nav().isSameType(nav().getReturnType(m), nav().use(clazz)) || nav().getMethodParameters(m).length != 0 || !nav().isStaticMethod(m))
                    continue;
                factoryMethod = m;
                break;
            } while(true);
            if(factoryMethod == null)
                builder.reportError(new IllegalAnnotationException(Messages.NO_FACTORY_METHOD.format(new Object[] {
                    nav().getClassName(nav().asDecl(fClass)), method
                }), this));
        } else
        if(!nav().isSameType(fClass, nav().ref(javax/xml/bind/annotation/XmlType$DEFAULT)))
            builder.reportError(new IllegalAnnotationException(Messages.FACTORY_CLASS_NEEDS_FACTORY_METHOD.format(new Object[] {
                nav().getClassName(nav().asDecl(fClass))
            }), this));
        return factoryMethod != null;
    }

    public Method getFactoryMethod()
    {
        return (Method)factoryMethod;
    }

    public String toString()
    {
        return (new StringBuilder()).append("ClassInfo(").append(clazz).append(')').toString();
    }

    public volatile Locatable getUpstream()
    {
        return super.getUpstream();
    }

    public volatile ClassInfo getBaseClass()
    {
        return getBaseClass();
    }

    public volatile ClassInfo getScope()
    {
        return getScope();
    }

    protected final Object clazz;
    private final QName elementName;
    private final QName typeName;
    private FinalArrayList properties;
    private String propOrder[];
    private ClassInfoImpl baseClass;
    private boolean baseClassComputed;
    private boolean hasSubClasses;
    protected PropertySeed attributeWildcard;
    private Object factoryMethod;
    private static final SecondaryAnnotation SECONDARY_ANNOTATIONS[];
    private static final Annotation EMPTY_ANNOTATIONS[] = new Annotation[0];
    private static final HashMap ANNOTATION_NUMBER_MAP;
    private static final String DEFAULT_ORDER[] = new String[0];
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/model/impl/ClassInfoImpl.desiredAssertionStatus();

    static 
    {
        SECONDARY_ANNOTATIONS = SecondaryAnnotation.values();
        ANNOTATION_NUMBER_MAP = new HashMap();
        Class annotations[] = {
            javax/xml/bind/annotation/XmlTransient, javax/xml/bind/annotation/XmlAnyAttribute, javax/xml/bind/annotation/XmlAttribute, javax/xml/bind/annotation/XmlValue, javax/xml/bind/annotation/XmlElement, javax/xml/bind/annotation/XmlElements, javax/xml/bind/annotation/XmlElementRef, javax/xml/bind/annotation/XmlElementRefs, javax/xml/bind/annotation/XmlAnyElement, javax/xml/bind/annotation/XmlMixed, 
            com/sun/xml/bind/annotation/OverrideAnnotationOf
        };
        HashMap m = ANNOTATION_NUMBER_MAP;
        Class aclass[] = annotations;
        int i = aclass.length;
        for(int j = 0; j < i; j++)
        {
            Class c = aclass[j];
            m.put(c, Integer.valueOf(m.size()));
        }

        int index = 20;
        SecondaryAnnotation asecondaryannotation[] = SECONDARY_ANNOTATIONS;
        int k = asecondaryannotation.length;
        for(int l = 0; l < k; l++)
        {
            SecondaryAnnotation sa = asecondaryannotation[l];
            Class aclass1[] = sa.members;
            int i1 = aclass1.length;
            for(int j1 = 0; j1 < i1; j1++)
            {
                Class member = aclass1[j1];
                m.put(member, Integer.valueOf(index));
            }

            index++;
        }

    }



}

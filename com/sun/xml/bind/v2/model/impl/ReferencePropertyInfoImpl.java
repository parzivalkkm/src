// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReferencePropertyInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.annotation.AnnotationReader;
import com.sun.xml.bind.v2.model.core.*;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.runtime.IllegalAnnotationException;
import java.util.*;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.*;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            ERPropertyInfoImpl, DummyPropertyInfo, ClassInfoImpl, PropertySeed, 
//            Messages, ModelBuilder, TypeInfoSetImpl, PropertyInfoImpl

class ReferencePropertyInfoImpl extends ERPropertyInfoImpl
    implements ReferencePropertyInfo, DummyPropertyInfo
{

    public ReferencePropertyInfoImpl(ClassInfoImpl classInfo, PropertySeed seed)
    {
        super(classInfo, seed);
        subTypes = new LinkedHashSet();
        isMixed = seed.readAnnotation(javax/xml/bind/annotation/XmlMixed) != null;
        XmlAnyElement xae = (XmlAnyElement)seed.readAnnotation(javax/xml/bind/annotation/XmlAnyElement);
        if(xae == null)
        {
            wildcard = null;
            domHandler = null;
        } else
        {
            wildcard = xae.lax() ? WildcardMode.LAX : WildcardMode.SKIP;
            domHandler = nav().asDecl(reader().getClassValue(xae, "value"));
        }
    }

    public Set ref()
    {
        return getElements();
    }

    public PropertyKind kind()
    {
        return PropertyKind.REFERENCE;
    }

    public Set getElements()
    {
        if(types == null)
            calcTypes(false);
        if(!$assertionsDisabled && types == null)
            throw new AssertionError();
        else
            return types;
    }

    private void calcTypes(boolean last)
    {
        types = new LinkedHashSet();
        XmlElementRefs refs = (XmlElementRefs)seed.readAnnotation(javax/xml/bind/annotation/XmlElementRefs);
        XmlElementRef ref = (XmlElementRef)seed.readAnnotation(javax/xml/bind/annotation/XmlElementRef);
        if(refs != null && ref != null)
            parent.builder.reportError(new IllegalAnnotationException(Messages.MUTUALLY_EXCLUSIVE_ANNOTATIONS.format(new Object[] {
                (new StringBuilder()).append(nav().getClassName(parent.getClazz())).append('#').append(seed.getName()).toString(), ref.annotationType().getName(), refs.annotationType().getName()
            }), ref, refs));
        XmlElementRef ann[];
        if(refs != null)
            ann = refs.value();
        else
        if(ref != null)
            ann = (new XmlElementRef[] {
                ref
            });
        else
            ann = null;
        isRequired = Boolean.valueOf(!isCollection());
        if(ann != null)
        {
            Navigator nav = nav();
            AnnotationReader reader = reader();
            Object defaultType = nav.ref(javax/xml/bind/annotation/XmlElementRef$DEFAULT);
            Object je = nav.asDecl(javax/xml/bind/JAXBElement);
            XmlElementRef axmlelementref[] = ann;
            int i = axmlelementref.length;
            for(int j = 0; j < i; j++)
            {
                XmlElementRef r = axmlelementref[j];
                Object type = reader.getClassValue(r, "type");
                if(nav().isSameType(type, defaultType))
                    type = nav.erasure(getIndividualType());
                boolean yield;
                if(nav.getBaseClass(type, je) != null)
                    yield = addGenericElement(r);
                else
                    yield = addAllSubtypes(type);
                if(isRequired.booleanValue() && !isRequired(r))
                    isRequired = Boolean.valueOf(false);
                if(last && !yield)
                {
                    if(nav().isSameType(type, nav.ref(javax/xml/bind/JAXBElement)))
                        parent.builder.reportError(new IllegalAnnotationException(Messages.NO_XML_ELEMENT_DECL.format(new Object[] {
                            getEffectiveNamespaceFor(r), r.name()
                        }), this));
                    else
                        parent.builder.reportError(new IllegalAnnotationException(Messages.INVALID_XML_ELEMENT_REF.format(new Object[] {
                            type
                        }), this));
                    return;
                }
            }

        }
        Iterator iterator = subTypes.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ReferencePropertyInfoImpl info = (ReferencePropertyInfoImpl)iterator.next();
            PropertySeed sd = info.seed;
            refs = (XmlElementRefs)sd.readAnnotation(javax/xml/bind/annotation/XmlElementRefs);
            ref = (XmlElementRef)sd.readAnnotation(javax/xml/bind/annotation/XmlElementRef);
            if(refs != null && ref != null)
                parent.builder.reportError(new IllegalAnnotationException(Messages.MUTUALLY_EXCLUSIVE_ANNOTATIONS.format(new Object[] {
                    (new StringBuilder()).append(nav().getClassName(parent.getClazz())).append('#').append(seed.getName()).toString(), ref.annotationType().getName(), refs.annotationType().getName()
                }), ref, refs));
            if(refs != null)
                ann = refs.value();
            else
            if(ref != null)
                ann = (new XmlElementRef[] {
                    ref
                });
            else
                ann = null;
            if(ann != null)
            {
                Navigator nav = nav();
                AnnotationReader reader = reader();
                Object defaultType = nav.ref(javax/xml/bind/annotation/XmlElementRef$DEFAULT);
                Object je = nav.asDecl(javax/xml/bind/JAXBElement);
                XmlElementRef axmlelementref1[] = ann;
                int k = axmlelementref1.length;
                int l = 0;
                while(l < k) 
                {
                    XmlElementRef r = axmlelementref1[l];
                    Object type = reader.getClassValue(r, "type");
                    if(nav().isSameType(type, defaultType))
                        type = nav.erasure(getIndividualType());
                    boolean yield;
                    if(nav.getBaseClass(type, je) != null)
                        yield = addGenericElement(r, info);
                    else
                        yield = addAllSubtypes(type);
                    if(last && !yield)
                    {
                        if(nav().isSameType(type, nav.ref(javax/xml/bind/JAXBElement)))
                            parent.builder.reportError(new IllegalAnnotationException(Messages.NO_XML_ELEMENT_DECL.format(new Object[] {
                                getEffectiveNamespaceFor(r), r.name()
                            }), this));
                        else
                            parent.builder.reportError(new IllegalAnnotationException(Messages.INVALID_XML_ELEMENT_REF.format(new Object[0]), this));
                        return;
                    }
                    l++;
                }
            }
        } while(true);
        types = Collections.unmodifiableSet(types);
    }

    public boolean isRequired()
    {
        if(isRequired == null)
            calcTypes(false);
        return isRequired.booleanValue();
    }

    private boolean isRequired(XmlElementRef ref)
    {
        if(!is2_2)
            return true;
        try
        {
            return ref.required();
        }
        catch(LinkageError e)
        {
            is2_2 = false;
        }
        return true;
    }

    private boolean addGenericElement(XmlElementRef r)
    {
        String nsUri = getEffectiveNamespaceFor(r);
        return addGenericElement(((ElementInfo) (parent.owner.getElementInfo(parent.getClazz(), new QName(nsUri, r.name())))));
    }

    private boolean addGenericElement(XmlElementRef r, ReferencePropertyInfoImpl info)
    {
        String nsUri = info.getEffectiveNamespaceFor(r);
        ElementInfo ei = parent.owner.getElementInfo(info.parent.getClazz(), new QName(nsUri, r.name()));
        types.add(ei);
        return true;
    }

    private String getEffectiveNamespaceFor(XmlElementRef r)
    {
        String nsUri = r.namespace();
        XmlSchema xs = (XmlSchema)reader().getPackageAnnotation(javax/xml/bind/annotation/XmlSchema, parent.getClazz(), this);
        if(xs != null && xs.attributeFormDefault() == XmlNsForm.QUALIFIED && nsUri.length() == 0)
            nsUri = parent.builder.defaultNsUri;
        return nsUri;
    }

    private boolean addGenericElement(ElementInfo ei)
    {
        if(ei == null)
            return false;
        types.add(ei);
        ElementInfo subst;
        for(Iterator iterator = ei.getSubstitutionMembers().iterator(); iterator.hasNext(); addGenericElement(subst))
            subst = (ElementInfo)iterator.next();

        return true;
    }

    private boolean addAllSubtypes(Object type)
    {
        Navigator nav = nav();
        NonElement t = parent.builder.getClassInfo(nav.asDecl(type), this);
        if(!(t instanceof ClassInfo))
            return false;
        boolean result = false;
        ClassInfo c = (ClassInfo)t;
        if(c.isElement())
        {
            types.add(c.asElement());
            result = true;
        }
        Iterator iterator = parent.owner.beans().values().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ClassInfo ci = (ClassInfo)iterator.next();
            if(ci.isElement() && nav.isSubClassOf(ci.getType(), type))
            {
                types.add(ci.asElement());
                result = true;
            }
        } while(true);
        iterator = parent.owner.getElementMappings(null).values().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ElementInfo ei = (ElementInfo)iterator.next();
            if(nav.isSubClassOf(ei.getType(), type))
            {
                types.add(ei);
                result = true;
            }
        } while(true);
        return result;
    }

    protected void link()
    {
        super.link();
        calcTypes(true);
    }

    public final void addType(PropertyInfoImpl info)
    {
        subTypes.add((ReferencePropertyInfoImpl)info);
    }

    public final boolean isMixed()
    {
        return isMixed;
    }

    public final WildcardMode getWildcard()
    {
        return wildcard;
    }

    public final Object getDOMHandler()
    {
        return domHandler;
    }

    public volatile Collection ref()
    {
        return ref();
    }

    private Set types;
    private Set subTypes;
    private final boolean isMixed;
    private final WildcardMode wildcard;
    private final Object domHandler;
    private Boolean isRequired;
    private static boolean is2_2 = true;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/model/impl/ReferencePropertyInfoImpl.desiredAssertionStatus();

}

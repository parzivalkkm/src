// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeInfoSetImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.annotation.AnnotationReader;
import com.sun.xml.bind.v2.model.core.*;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.runtime.IllegalAnnotationException;
import com.sun.xml.bind.v2.runtime.RuntimeUtil;
import com.sun.xml.bind.v2.util.FlattenIterator;
import java.util.*;
import javax.xml.bind.*;
import javax.xml.bind.annotation.*;
import javax.xml.namespace.QName;
import javax.xml.transform.Result;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            AnyTypeImpl, ElementInfoImpl, ClassInfoImpl, EnumLeafInfoImpl, 
//            ArrayInfoImpl, Messages, ModelBuilder

class TypeInfoSetImpl
    implements TypeInfoSet
{

    public TypeInfoSetImpl(Navigator nav, AnnotationReader reader, Map leaves)
    {
        beansView = Collections.unmodifiableMap(beans);
        this.nav = nav;
        this.reader = reader;
        builtins.putAll(leaves);
        java.util.Map.Entry e;
        for(Iterator iterator = RuntimeUtil.primitiveToBox.entrySet().iterator(); iterator.hasNext(); builtins.put(nav.getPrimitive((Class)e.getKey()), leaves.get(nav.ref((Class)e.getValue()))))
            e = (java.util.Map.Entry)iterator.next();

        elementMappings.put(null, new LinkedHashMap());
    }

    protected NonElement createAnyType()
    {
        return new AnyTypeImpl(nav);
    }

    public Navigator getNavigator()
    {
        return nav;
    }

    public void add(ClassInfoImpl ci)
    {
        beans.put(ci.getClazz(), ci);
    }

    public void add(EnumLeafInfoImpl li)
    {
        enums.put(li.clazz, li);
    }

    public void add(ArrayInfoImpl ai)
    {
        arrays.put(ai.getType(), ai);
    }

    public NonElement getTypeInfo(Object type)
    {
        type = nav.erasure(type);
        LeafInfo l = (LeafInfo)builtins.get(type);
        if(l != null)
            return l;
        if(nav.isArray(type))
            return (NonElement)arrays.get(type);
        Object d = nav.asDecl(type);
        if(d == null)
            return null;
        else
            return getClassInfo(d);
    }

    public NonElement getAnyTypeInfo()
    {
        return anyType;
    }

    public NonElement getTypeInfo(Ref ref)
    {
        if(!$assertionsDisabled && ref.valueList)
            throw new AssertionError();
        Object c = nav.asDecl(ref.type);
        if(c != null && reader.getClassAnnotation(javax/xml/bind/annotation/XmlRegistry, c, null) != null)
            return null;
        else
            return getTypeInfo(ref.type);
    }

    public Map beans()
    {
        return beansView;
    }

    public Map builtins()
    {
        return builtins;
    }

    public Map enums()
    {
        return enums;
    }

    public Map arrays()
    {
        return arrays;
    }

    public NonElement getClassInfo(Object type)
    {
        LeafInfo l = (LeafInfo)builtins.get(nav.use(type));
        if(l != null)
            return l;
        l = (LeafInfo)enums.get(type);
        if(l != null)
            return l;
        if(nav.asDecl(java/lang/Object).equals(type))
            return anyType;
        else
            return (NonElement)beans.get(type);
    }

    public ElementInfoImpl getElementInfo(Object scope, QName name)
    {
        for(; scope != null; scope = nav.getSuperClass(scope))
        {
            Map m = (Map)elementMappings.get(scope);
            if(m == null)
                continue;
            ElementInfoImpl r = (ElementInfoImpl)m.get(name);
            if(r != null)
                return r;
        }

        return (ElementInfoImpl)((Map)elementMappings.get(null)).get(name);
    }

    public final void add(ElementInfoImpl ei, ModelBuilder builder)
    {
        Object scope = null;
        if(ei.getScope() != null)
            scope = ei.getScope().getClazz();
        Map m = (Map)elementMappings.get(scope);
        if(m == null)
            elementMappings.put(scope, m = new LinkedHashMap());
        ElementInfoImpl existing = (ElementInfoImpl)m.put(ei.getElementName(), ei);
        if(existing != null)
        {
            QName en = ei.getElementName();
            builder.reportError(new IllegalAnnotationException(Messages.CONFLICTING_XML_ELEMENT_MAPPING.format(new Object[] {
                en.getNamespaceURI(), en.getLocalPart()
            }), ei, existing));
        }
    }

    public Map getElementMappings(Object scope)
    {
        return (Map)elementMappings.get(scope);
    }

    public Iterable getAllElements()
    {
        return allElements;
    }

    public Map getXmlNs(String namespaceUri)
    {
        if(xmlNsCache == null)
        {
            xmlNsCache = new HashMap();
            Iterator iterator = beans().values().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                ClassInfoImpl ci = (ClassInfoImpl)iterator.next();
                XmlSchema xs = (XmlSchema)reader.getPackageAnnotation(javax/xml/bind/annotation/XmlSchema, ci.getClazz(), null);
                if(xs != null)
                {
                    String uri = xs.namespace();
                    Map m = (Map)xmlNsCache.get(uri);
                    if(m == null)
                        xmlNsCache.put(uri, m = new HashMap());
                    XmlNs axmlns[] = xs.xmlns();
                    int i = axmlns.length;
                    int j = 0;
                    while(j < i) 
                    {
                        XmlNs xns = axmlns[j];
                        m.put(xns.prefix(), xns.namespaceURI());
                        j++;
                    }
                }
            } while(true);
        }
        Map r = (Map)xmlNsCache.get(namespaceUri);
        if(r != null)
            return r;
        else
            return Collections.emptyMap();
    }

    public Map getSchemaLocations()
    {
        Map r = new HashMap();
        Iterator iterator = beans().values().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ClassInfoImpl ci = (ClassInfoImpl)iterator.next();
            XmlSchema xs = (XmlSchema)reader.getPackageAnnotation(javax/xml/bind/annotation/XmlSchema, ci.getClazz(), null);
            if(xs != null)
            {
                String loc = xs.location();
                if(!loc.equals("##generate"))
                    r.put(xs.namespace(), loc);
            }
        } while(true);
        return r;
    }

    public final XmlNsForm getElementFormDefault(String nsUri)
    {
        for(Iterator iterator = beans().values().iterator(); iterator.hasNext();)
        {
            ClassInfoImpl ci = (ClassInfoImpl)iterator.next();
            XmlSchema xs = (XmlSchema)reader.getPackageAnnotation(javax/xml/bind/annotation/XmlSchema, ci.getClazz(), null);
            if(xs != null && xs.namespace().equals(nsUri))
            {
                XmlNsForm xnf = xs.elementFormDefault();
                if(xnf != XmlNsForm.UNSET)
                    return xnf;
            }
        }

        return XmlNsForm.UNSET;
    }

    public final XmlNsForm getAttributeFormDefault(String nsUri)
    {
        for(Iterator iterator = beans().values().iterator(); iterator.hasNext();)
        {
            ClassInfoImpl ci = (ClassInfoImpl)iterator.next();
            XmlSchema xs = (XmlSchema)reader.getPackageAnnotation(javax/xml/bind/annotation/XmlSchema, ci.getClazz(), null);
            if(xs != null && xs.namespace().equals(nsUri))
            {
                XmlNsForm xnf = xs.attributeFormDefault();
                if(xnf != XmlNsForm.UNSET)
                    return xnf;
            }
        }

        return XmlNsForm.UNSET;
    }

    public void dump(Result out)
        throws JAXBException
    {
        JAXBContext context = JAXBContext.newInstance(new Class[] {
            getClass()
        });
        Marshaller m = context.createMarshaller();
        m.marshal(this, out);
    }

    public volatile ElementInfo getElementInfo(Object obj, QName qname)
    {
        return getElementInfo(obj, qname);
    }

    public final Navigator nav;
    public final AnnotationReader reader;
    private final Map builtins = new LinkedHashMap();
    private final Map enums = new LinkedHashMap();
    private final Map arrays = new LinkedHashMap();
    private final Map beans = new LinkedHashMap();
    private final Map beansView;
    private final Map elementMappings = new LinkedHashMap();
    private final Iterable allElements = new Iterable() {

        public Iterator iterator()
        {
            return new FlattenIterator(elementMappings.values());
        }

        final TypeInfoSetImpl this$0;

            
            {
                this.this$0 = TypeInfoSetImpl.this;
                super();
            }
    }
;
    private final NonElement anyType = createAnyType();
    private Map xmlNsCache;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/model/impl/TypeInfoSetImpl.desiredAssertionStatus();


}

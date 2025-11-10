// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElementInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.istack.FinalArrayList;
import com.sun.xml.bind.v2.TODO;
import com.sun.xml.bind.v2.model.annotation.*;
import com.sun.xml.bind.v2.model.core.*;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.runtime.*;
import java.lang.annotation.Annotation;
import java.util.*;
import javax.activation.MimeType;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.*;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            TypeInfoImpl, ModelBuilder, RegistryInfoImpl, Messages, 
//            TypeInfoSetImpl, Util

class ElementInfoImpl extends TypeInfoImpl
    implements ElementInfo
{
    protected class PropertyImpl
        implements ElementPropertyInfo, TypeRef, AnnotationSource
    {

        public NonElement getTarget()
        {
            return contentType;
        }

        public QName getTagName()
        {
            return tagName;
        }

        public List getTypes()
        {
            return Collections.singletonList(this);
        }

        public List ref()
        {
            return Collections.singletonList(contentType);
        }

        public QName getXmlName()
        {
            return tagName;
        }

        public boolean isCollectionRequired()
        {
            return false;
        }

        public boolean isCollectionNillable()
        {
            return true;
        }

        public boolean isNillable()
        {
            return true;
        }

        public String getDefaultValue()
        {
            String v = anno.defaultValue();
            if(v.equals("\0"))
                return null;
            else
                return v;
        }

        public ElementInfoImpl parent()
        {
            return ElementInfoImpl.this;
        }

        public String getName()
        {
            return "value";
        }

        public String displayName()
        {
            return "JAXBElement#value";
        }

        public boolean isCollection()
        {
            return ElementInfoImpl.this.isCollection;
        }

        public boolean isValueList()
        {
            return ElementInfoImpl.this.isCollection;
        }

        public boolean isRequired()
        {
            return true;
        }

        public PropertyKind kind()
        {
            return PropertyKind.ELEMENT;
        }

        public Adapter getAdapter()
        {
            return adapter;
        }

        public ID id()
        {
            return ElementInfoImpl.this.id;
        }

        public MimeType getExpectedMimeType()
        {
            return expectedMimeType;
        }

        public QName getSchemaType()
        {
            return schemaType;
        }

        public boolean inlineBinaryData()
        {
            return inlineBinary;
        }

        public PropertyInfo getSource()
        {
            return this;
        }

        public Annotation readAnnotation(Class annotationType)
        {
            return reader().getMethodAnnotation(annotationType, method, ElementInfoImpl.this);
        }

        public boolean hasAnnotation(Class annotationType)
        {
            return reader().hasMethodAnnotation(annotationType, method);
        }

        public volatile Collection ref()
        {
            return ref();
        }

        public volatile TypeInfo parent()
        {
            return parent();
        }

        final ElementInfoImpl this$0;

        protected PropertyImpl()
        {
            this.this$0 = ElementInfoImpl.this;
            super();
        }
    }


    public ElementInfoImpl(ModelBuilder builder, RegistryInfoImpl registry, Object m)
        throws IllegalAnnotationException
    {
        super(builder, registry);
        method = m;
        anno = (XmlElementDecl)reader().getMethodAnnotation(javax/xml/bind/annotation/XmlElementDecl, m, this);
        if(!$assertionsDisabled && anno == null)
            throw new AssertionError();
        if(!$assertionsDisabled && !(anno instanceof Locatable))
            throw new AssertionError();
        elementType = nav().getReturnType(m);
        Object baseClass = nav().getBaseClass(elementType, nav().asDecl(javax/xml/bind/JAXBElement));
        if(baseClass == null)
            throw new IllegalAnnotationException(Messages.XML_ELEMENT_MAPPING_ON_NON_IXMLELEMENT_METHOD.format(new Object[] {
                nav().getMethodName(m)
            }), anno);
        tagName = parseElementName(anno);
        Object methodParams[] = nav().getMethodParameters(m);
        Adapter a = null;
        if(methodParams.length > 0)
        {
            XmlJavaTypeAdapter adapter = (XmlJavaTypeAdapter)reader().getMethodAnnotation(javax/xml/bind/annotation/adapters/XmlJavaTypeAdapter, m, this);
            if(adapter != null)
            {
                a = new Adapter(adapter, reader(), nav());
            } else
            {
                XmlAttachmentRef xsa = (XmlAttachmentRef)reader().getMethodAnnotation(javax/xml/bind/annotation/XmlAttachmentRef, m, this);
                if(xsa != null)
                {
                    TODO.prototype("in Annotation Processing swaRefAdapter isn't avaialble, so this returns null");
                    a = new Adapter(owner.nav.asDecl(com/sun/xml/bind/v2/runtime/SwaRefAdapter), owner.nav);
                }
            }
        }
        this.adapter = a;
        tOfJAXBElementT = methodParams.length <= 0 ? nav().getTypeArgument(baseClass, 0) : methodParams[0];
        if(this.adapter == null)
        {
            Object list = nav().getBaseClass(tOfJAXBElementT, nav().asDecl(java/util/List));
            if(list == null)
            {
                isCollection = false;
                contentType = builder.getTypeInfo(tOfJAXBElementT, this);
            } else
            {
                isCollection = true;
                contentType = builder.getTypeInfo(nav().getTypeArgument(list, 0), this);
            }
        } else
        {
            contentType = builder.getTypeInfo(this.adapter.defaultType, this);
            isCollection = false;
        }
        Object s = reader().getClassValue(anno, "scope");
        if(nav().isSameType(s, nav().ref(javax/xml/bind/annotation/XmlElementDecl$GLOBAL)))
        {
            scope = null;
        } else
        {
            NonElement scp = builder.getClassInfo(nav().asDecl(s), this);
            if(!(scp instanceof ClassInfo))
                throw new IllegalAnnotationException(Messages.SCOPE_IS_NOT_COMPLEXTYPE.format(new Object[] {
                    nav().getTypeName(s)
                }), anno);
            scope = (ClassInfo)scp;
        }
        expectedMimeType = Util.calcExpectedMediaType(property, builder);
        inlineBinary = reader().hasMethodAnnotation(javax/xml/bind/annotation/XmlInlineBinaryData, method);
        schemaType = Util.calcSchemaType(reader(), property, registry.registryClass, getContentInMemoryType(), this);
    }

    final QName parseElementName(XmlElementDecl e)
    {
        String local = e.name();
        String nsUri = e.namespace();
        if(nsUri.equals("##default"))
        {
            XmlSchema xs = (XmlSchema)reader().getPackageAnnotation(javax/xml/bind/annotation/XmlSchema, nav().getDeclaringClassForMethod(method), this);
            if(xs != null)
                nsUri = xs.namespace();
            else
                nsUri = builder.defaultNsUri;
        }
        return new QName(nsUri.intern(), local.intern());
    }

    protected PropertyImpl createPropertyImpl()
    {
        return new PropertyImpl();
    }

    public ElementPropertyInfo getProperty()
    {
        return property;
    }

    public NonElement getContentType()
    {
        return contentType;
    }

    public Object getContentInMemoryType()
    {
        if(adapter == null)
            return tOfJAXBElementT;
        else
            return adapter.customType;
    }

    public QName getElementName()
    {
        return tagName;
    }

    public Object getType()
    {
        return elementType;
    }

    /**
     * @deprecated Method canBeReferencedByIDREF is deprecated
     */

    public final boolean canBeReferencedByIDREF()
    {
        return false;
    }

    private ID calcId()
    {
        if(reader().hasMethodAnnotation(javax/xml/bind/annotation/XmlID, method))
            return ID.ID;
        if(reader().hasMethodAnnotation(javax/xml/bind/annotation/XmlIDREF, method))
            return ID.IDREF;
        else
            return ID.NONE;
    }

    public ClassInfo getScope()
    {
        return scope;
    }

    public ElementInfo getSubstitutionHead()
    {
        return substitutionHead;
    }

    public Collection getSubstitutionMembers()
    {
        if(substitutionMembers == null)
            return Collections.emptyList();
        else
            return substitutionMembers;
    }

    void link()
    {
        if(anno.substitutionHeadName().length() != 0)
        {
            QName name = new QName(anno.substitutionHeadNamespace(), anno.substitutionHeadName());
            substitutionHead = owner.getElementInfo(null, name);
            if(substitutionHead == null)
                builder.reportError(new IllegalAnnotationException(Messages.NON_EXISTENT_ELEMENT_MAPPING.format(new Object[] {
                    name.getNamespaceURI(), name.getLocalPart()
                }), anno));
            else
                substitutionHead.addSubstitutionMember(this);
        } else
        {
            substitutionHead = null;
        }
        super.link();
    }

    private void addSubstitutionMember(ElementInfoImpl child)
    {
        if(substitutionMembers == null)
            substitutionMembers = new FinalArrayList();
        substitutionMembers.add(child);
    }

    public Location getLocation()
    {
        return nav().getMethodLocation(method);
    }

    public volatile Element getSubstitutionHead()
    {
        return getSubstitutionHead();
    }

    private final QName tagName;
    private final NonElement contentType;
    private final Object tOfJAXBElementT;
    private final Object elementType;
    private final ClassInfo scope;
    private final XmlElementDecl anno;
    private ElementInfoImpl substitutionHead;
    private FinalArrayList substitutionMembers;
    private final Object method;
    private final Adapter adapter;
    private final boolean isCollection;
    private final ID id = calcId();
    private final PropertyImpl property = createPropertyImpl();
    private final MimeType expectedMimeType;
    private final boolean inlineBinary;
    private final QName schemaType;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/model/impl/ElementInfoImpl.desiredAssertionStatus();











}

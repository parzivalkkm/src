// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlSchemaGenerator.java

package com.sun.xml.bind.v2.schemagen;

import com.sun.xml.bind.Util;
import com.sun.xml.bind.api.CompositeStructure;
import com.sun.xml.bind.api.ErrorListener;
import com.sun.xml.bind.v2.TODO;
import com.sun.xml.bind.v2.WellKnownNamespace;
import com.sun.xml.bind.v2.model.core.Adapter;
import com.sun.xml.bind.v2.model.core.ArrayInfo;
import com.sun.xml.bind.v2.model.core.AttributePropertyInfo;
import com.sun.xml.bind.v2.model.core.ClassInfo;
import com.sun.xml.bind.v2.model.core.Element;
import com.sun.xml.bind.v2.model.core.ElementInfo;
import com.sun.xml.bind.v2.model.core.ElementPropertyInfo;
import com.sun.xml.bind.v2.model.core.EnumConstant;
import com.sun.xml.bind.v2.model.core.EnumLeafInfo;
import com.sun.xml.bind.v2.model.core.ID;
import com.sun.xml.bind.v2.model.core.MapPropertyInfo;
import com.sun.xml.bind.v2.model.core.MaybeElement;
import com.sun.xml.bind.v2.model.core.NonElement;
import com.sun.xml.bind.v2.model.core.NonElementRef;
import com.sun.xml.bind.v2.model.core.PropertyInfo;
import com.sun.xml.bind.v2.model.core.PropertyKind;
import com.sun.xml.bind.v2.model.core.ReferencePropertyInfo;
import com.sun.xml.bind.v2.model.core.TypeInfo;
import com.sun.xml.bind.v2.model.core.TypeInfoSet;
import com.sun.xml.bind.v2.model.core.TypeRef;
import com.sun.xml.bind.v2.model.core.ValuePropertyInfo;
import com.sun.xml.bind.v2.model.core.WildcardMode;
import com.sun.xml.bind.v2.model.impl.ClassInfoImpl;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.runtime.SwaRefAdapter;
import com.sun.xml.bind.v2.schemagen.episode.Bindings;
import com.sun.xml.bind.v2.schemagen.episode.Klass;
import com.sun.xml.bind.v2.schemagen.episode.SchemaBindings;
import com.sun.xml.bind.v2.schemagen.xmlschema.Any;
import com.sun.xml.bind.v2.schemagen.xmlschema.AttrDecls;
import com.sun.xml.bind.v2.schemagen.xmlschema.AttributeType;
import com.sun.xml.bind.v2.schemagen.xmlschema.ComplexContent;
import com.sun.xml.bind.v2.schemagen.xmlschema.ComplexExtension;
import com.sun.xml.bind.v2.schemagen.xmlschema.ComplexType;
import com.sun.xml.bind.v2.schemagen.xmlschema.ComplexTypeHost;
import com.sun.xml.bind.v2.schemagen.xmlschema.ContentModelContainer;
import com.sun.xml.bind.v2.schemagen.xmlschema.ExplicitGroup;
import com.sun.xml.bind.v2.schemagen.xmlschema.Import;
import com.sun.xml.bind.v2.schemagen.xmlschema.LocalAttribute;
import com.sun.xml.bind.v2.schemagen.xmlschema.LocalElement;
import com.sun.xml.bind.v2.schemagen.xmlschema.NoFixedFacet;
import com.sun.xml.bind.v2.schemagen.xmlschema.Occurs;
import com.sun.xml.bind.v2.schemagen.xmlschema.Schema;
import com.sun.xml.bind.v2.schemagen.xmlschema.SimpleContent;
import com.sun.xml.bind.v2.schemagen.xmlschema.SimpleExtension;
import com.sun.xml.bind.v2.schemagen.xmlschema.SimpleRestrictionModel;
import com.sun.xml.bind.v2.schemagen.xmlschema.SimpleType;
import com.sun.xml.bind.v2.schemagen.xmlschema.SimpleTypeHost;
import com.sun.xml.bind.v2.schemagen.xmlschema.TopLevelAttribute;
import com.sun.xml.bind.v2.schemagen.xmlschema.TypeDefParticle;
import com.sun.xml.bind.v2.schemagen.xmlschema.TypeHost;
import com.sun.xml.bind.v2.schemagen.xmlschema.Wildcard;
import com.sun.xml.bind.v2.util.CollisionCheckStack;
import com.sun.xml.bind.v2.util.StackRecorder;
import com.sun.xml.txw2.TXW;
import com.sun.xml.txw2.TxwException;
import com.sun.xml.txw2.TypedXmlWriter;
import com.sun.xml.txw2.output.ResultFactory;
import com.sun.xml.txw2.output.XmlSerializer;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.activation.MimeType;
import javax.xml.bind.SchemaOutputResolver;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.namespace.QName;
import javax.xml.transform.Result;
import javax.xml.transform.stream.StreamResult;
import org.xml.sax.SAXParseException;

// Referenced classes of package com.sun.xml.bind.v2.schemagen:
//            FoolProofResolver, MultiMap, Util, GroupKind, 
//            Tree, Form, Messages

public final class XmlSchemaGenerator
{
    private class Namespace
    {
        abstract class ElementDeclaration
        {

            public abstract boolean equals(Object obj);

            public abstract int hashCode();

            public abstract void writeTo(String s, Schema schema);

            final Namespace this$1;

            ElementDeclaration()
            {
                this.this$1 = Namespace.this;
                super();
            }
        }


        void resetWritten()
        {
            written.clear();
        }

        private void processForeignNamespaces(PropertyInfo p, int processingDepth)
        {
            Iterator iterator = p.ref().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                TypeInfo t = (TypeInfo)iterator.next();
                if((t instanceof ClassInfo) && processingDepth > 0)
                {
                    List l = ((ClassInfo)t).getProperties();
                    PropertyInfo subp;
                    for(Iterator iterator1 = l.iterator(); iterator1.hasNext(); processForeignNamespaces(subp, --processingDepth))
                        subp = (PropertyInfo)iterator1.next();

                }
                if(t instanceof Element)
                    addDependencyTo(((Element)t).getElementName());
                if(t instanceof NonElement)
                    addDependencyTo(((NonElement)t).getTypeName());
            } while(true);
        }

        private void addDependencyTo(QName qname)
        {
            if(qname == null)
                return;
            String nsUri = qname.getNamespaceURI();
            if(nsUri.equals("http://www.w3.org/2001/XMLSchema"))
                return;
            if(nsUri.equals(uri))
            {
                selfReference = true;
                return;
            } else
            {
                depends.add(getNamespace(nsUri));
                return;
            }
        }

        private void writeTo(Result result, Map systemIds)
            throws IOException
        {
            try
            {
                Schema schema = (Schema)TXW.create(com/sun/xml/bind/v2/schemagen/xmlschema/Schema, ResultFactory.createSerializer(result));
                Map xmlNs = types.getXmlNs(uri);
                java.util.Map.Entry e;
                for(Iterator iterator = xmlNs.entrySet().iterator(); iterator.hasNext(); schema._namespace((String)e.getValue(), (String)e.getKey()))
                    e = (java.util.Map.Entry)iterator.next();

                if(useSwaRef)
                    schema._namespace("http://ws-i.org/profiles/basic/1.1/xsd", "swaRef");
                if(useMimeNs)
                    schema._namespace("http://www.w3.org/2005/05/xmlmime", "xmime");
                attributeFormDefault = Form.get(types.getAttributeFormDefault(uri));
                attributeFormDefault.declare("attributeFormDefault", schema);
                elementFormDefault = Form.get(types.getElementFormDefault(uri));
                elementFormDefault.declare("elementFormDefault", schema);
                if(!xmlNs.containsValue("http://www.w3.org/2001/XMLSchema") && !xmlNs.containsKey("xs"))
                    schema._namespace("http://www.w3.org/2001/XMLSchema", "xs");
                schema.version("1.0");
                if(uri.length() != 0)
                    schema.targetNamespace(uri);
                Namespace ns;
                for(Iterator iterator1 = depends.iterator(); iterator1.hasNext(); schema._namespace(ns.uri))
                    ns = (Namespace)iterator1.next();

                if(selfReference && uri.length() != 0)
                    schema._namespace(uri, "tns");
                schema._pcdata("\n");
                for(Iterator iterator2 = depends.iterator(); iterator2.hasNext(); schema._pcdata("\n"))
                {
                    Namespace n = (Namespace)iterator2.next();
                    Import imp = schema._import();
                    if(n.uri.length() != 0)
                        imp.namespace(n.uri);
                    String refSystemId = (String)systemIds.get(n);
                    if(refSystemId != null && !refSystemId.equals(""))
                        imp.schemaLocation(XmlSchemaGenerator.relativize(refSystemId, result.getSystemId()));
                }

                if(useSwaRef)
                    schema._import().namespace("http://ws-i.org/profiles/basic/1.1/xsd").schemaLocation("http://ws-i.org/profiles/basic/1.1/swaref.xsd");
                if(useMimeNs)
                    schema._import().namespace("http://www.w3.org/2005/05/xmlmime").schemaLocation("http://www.w3.org/2005/05/xmlmime");
                for(Iterator iterator3 = elementDecls.entrySet().iterator(); iterator3.hasNext(); schema._pcdata("\n"))
                {
                    java.util.Map.Entry e = (java.util.Map.Entry)iterator3.next();
                    ((ElementDeclaration)e.getValue()).writeTo((String)e.getKey(), schema);
                }

                Iterator iterator4 = classes.iterator();
                do
                {
                    if(!iterator4.hasNext())
                        break;
                    ClassInfo c = (ClassInfo)iterator4.next();
                    if(c.getTypeName() != null)
                    {
                        if(uri.equals(c.getTypeName().getNamespaceURI()))
                            writeClass(c, schema);
                        schema._pcdata("\n");
                    }
                } while(true);
                iterator4 = enums.iterator();
                do
                {
                    if(!iterator4.hasNext())
                        break;
                    EnumLeafInfo e = (EnumLeafInfo)iterator4.next();
                    if(e.getTypeName() != null)
                    {
                        if(uri.equals(e.getTypeName().getNamespaceURI()))
                            writeEnum(e, schema);
                        schema._pcdata("\n");
                    }
                } while(true);
                for(Iterator iterator5 = arrays.iterator(); iterator5.hasNext(); schema._pcdata("\n"))
                {
                    ArrayInfo a = (ArrayInfo)iterator5.next();
                    writeArray(a, schema);
                }

                for(Iterator iterator6 = attributeDecls.entrySet().iterator(); iterator6.hasNext(); schema._pcdata("\n"))
                {
                    java.util.Map.Entry e = (java.util.Map.Entry)iterator6.next();
                    TopLevelAttribute a = schema.attribute();
                    a.name((String)e.getKey());
                    if(e.getValue() == null)
                        writeTypeRef(a, stringType, "type");
                    else
                        writeAttributeTypeRef((AttributePropertyInfo)e.getValue(), a);
                }

                schema.commit();
            }
            catch(TxwException e)
            {
                XmlSchemaGenerator.logger.log(Level.INFO, e.getMessage(), e);
                throw new IOException(e.getMessage());
            }
        }

        private void writeTypeRef(TypeHost th, NonElementRef typeRef, String refAttName)
        {
            static class _cls2
            {

                static final int $SwitchMap$com$sun$xml$bind$v2$model$core$ID[];
                static final int $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[];
                static final int $SwitchMap$com$sun$xml$bind$v2$model$core$WildcardMode[];

                static 
                {
                    $SwitchMap$com$sun$xml$bind$v2$model$core$WildcardMode = new int[WildcardMode.values().length];
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$core$WildcardMode[WildcardMode.LAX.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$core$WildcardMode[WildcardMode.SKIP.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$core$WildcardMode[WildcardMode.STRICT.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror2) { }
                    $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind = new int[PropertyKind.values().length];
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.ATTRIBUTE.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror3) { }
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.VALUE.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror4) { }
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.ELEMENT.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror5) { }
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.REFERENCE.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError nosuchfielderror6) { }
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.MAP.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError nosuchfielderror7) { }
                    $SwitchMap$com$sun$xml$bind$v2$model$core$ID = new int[ID.values().length];
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$core$ID[ID.ID.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror8) { }
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$core$ID[ID.IDREF.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror9) { }
                    try
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$core$ID[ID.NONE.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror10) { }
                }
            }

            MimeType mimeType;
            switch(_cls2..SwitchMap.com.sun.xml.bind.v2.model.core.ID[typeRef.getSource().id().ordinal()])
            {
            case 1: // '\001'
                th._attribute(refAttName, new QName("http://www.w3.org/2001/XMLSchema", "ID"));
                return;

            case 2: // '\002'
                th._attribute(refAttName, new QName("http://www.w3.org/2001/XMLSchema", "IDREF"));
                return;

            default:
                throw new IllegalStateException();

            case 3: // '\003'
                mimeType = typeRef.getSource().getExpectedMimeType();
                break;
            }
            if(mimeType != null)
                th._attribute(new QName("http://www.w3.org/2005/05/xmlmime", "expectedContentTypes", "xmime"), mimeType.toString());
            if(generateSwaRefAdapter(typeRef))
            {
                th._attribute(refAttName, new QName("http://ws-i.org/profiles/basic/1.1/xsd", "swaRef", "ref"));
                return;
            }
            if(typeRef.getSource().getSchemaType() != null)
            {
                th._attribute(refAttName, typeRef.getSource().getSchemaType());
                return;
            } else
            {
                writeTypeRef(th, typeRef.getTarget(), refAttName);
                return;
            }
        }

        private void writeTypeRef(TypeHost th, NonElement type, String refAttName)
        {
            Element e = null;
            if(type instanceof MaybeElement)
            {
                MaybeElement me = (MaybeElement)type;
                boolean isElement = me.isElement();
                if(isElement)
                    e = me.asElement();
            }
            if(type instanceof Element)
                e = (Element)type;
            if(type.getTypeName() == null)
            {
                if(e != null && e.getElementName() != null)
                {
                    th.block();
                    if(type instanceof ClassInfo)
                        writeClass((ClassInfo)type, th);
                    else
                        writeEnum((EnumLeafInfo)type, (SimpleTypeHost)th);
                } else
                {
                    th.block();
                    if(type instanceof ClassInfo)
                    {
                        if(collisionChecker.push((ClassInfo)type))
                            errorListener.warning(new SAXParseException(Messages.ANONYMOUS_TYPE_CYCLE.format(new Object[] {
                                collisionChecker.getCycleString()
                            }), null));
                        else
                            writeClass((ClassInfo)type, th);
                        collisionChecker.pop();
                    } else
                    {
                        writeEnum((EnumLeafInfo)type, (SimpleTypeHost)th);
                    }
                }
            } else
            {
                th._attribute(refAttName, type.getTypeName());
            }
        }

        private void writeArray(ArrayInfo a, Schema schema)
        {
            ComplexType ct = schema.complexType().name(a.getTypeName().getLocalPart());
            ct._final("#all");
            LocalElement le = ct.sequence().element().name("item");
            le.type(a.getItemType().getTypeName());
            le.minOccurs(0).maxOccurs("unbounded");
            le.nillable(true);
            ct.commit();
        }

        private void writeEnum(EnumLeafInfo e, SimpleTypeHost th)
        {
            SimpleType st = th.simpleType();
            writeName(e, st);
            SimpleRestrictionModel base = st.restriction();
            writeTypeRef(base, e.getBaseType(), "base");
            EnumConstant c;
            for(Iterator iterator = e.getConstants().iterator(); iterator.hasNext(); base.enumeration().value(c.getLexicalValue()))
                c = (EnumConstant)iterator.next();

            st.commit();
        }

        private void writeClass(ClassInfo c, TypeHost parent)
        {
            if(written.contains(c))
                return;
            written.add(c);
            ComplexType ct;
            if(containsValueProp(c))
            {
                if(c.getProperties().size() == 1)
                {
                    ValuePropertyInfo vp = (ValuePropertyInfo)c.getProperties().get(0);
                    SimpleType st = ((SimpleTypeHost)parent).simpleType();
                    writeName(c, st);
                    if(vp.isCollection())
                        writeTypeRef(st.list(), vp.getTarget(), "itemType");
                    else
                        writeTypeRef(st.restriction(), vp.getTarget(), "base");
                    return;
                }
                ct = ((ComplexTypeHost)parent).complexType();
                writeName(c, ct);
                if(c.isFinal())
                    ct._final("extension restriction");
                SimpleExtension se = ct.simpleContent().extension();
                se.block();
                Iterator iterator = c.getProperties().iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    PropertyInfo p = (PropertyInfo)iterator.next();
                    switch(_cls2..SwitchMap.com.sun.xml.bind.v2.model.core.PropertyKind[p.kind().ordinal()])
                    {
                    case 1: // '\001'
                        handleAttributeProp((AttributePropertyInfo)p, se);
                        break;

                    case 2: // '\002'
                        TODO.checkSpec("what if vp.isCollection() == true?");
                        ValuePropertyInfo vp = (ValuePropertyInfo)p;
                        se.base(vp.getTarget().getTypeName());
                        break;

                    case 3: // '\003'
                    case 4: // '\004'
                    default:
                        if(!$assertionsDisabled)
                            throw new AssertionError();
                        else
                            throw new IllegalStateException();
                    }
                } while(true);
                se.commit();
                TODO.schemaGenerator("figure out what to do if bc != null");
                TODO.checkSpec("handle sec 8.9.5.2, bullet #4");
                return;
            }
            ct = ((ComplexTypeHost)parent).complexType();
            writeName(c, ct);
            if(c.isFinal())
                ct._final("extension restriction");
            if(c.isAbstract())
                ct._abstract(true);
            AttrDecls contentModel = ct;
            TypeDefParticle contentModelOwner = ct;
            ClassInfo bc = c.getBaseClass();
            if(bc != null)
                if(bc.hasValueProperty())
                {
                    SimpleExtension se = ct.simpleContent().extension();
                    contentModel = se;
                    contentModelOwner = null;
                    se.base(bc.getTypeName());
                } else
                {
                    ComplexExtension ce = ct.complexContent().extension();
                    contentModel = ce;
                    contentModelOwner = ce;
                    ce.base(bc.getTypeName());
                }
            if(contentModelOwner != null)
            {
                ArrayList children = new ArrayList();
                Tree top = c.getProperties().iterator();
                do
                {
                    if(!top.hasNext())
                        break;
                    PropertyInfo p = (PropertyInfo)top.next();
                    if((p instanceof ReferencePropertyInfo) && ((ReferencePropertyInfo)p).isMixed())
                        ct.mixed(true);
                    Tree t = buildPropertyContentModel(p);
                    if(t != null)
                        children.add(t);
                } while(true);
                top = Tree.makeGroup(c.isOrdered() ? GroupKind.SEQUENCE : GroupKind.ALL, children);
                top.write(contentModelOwner);
            }
            Iterator iterator1 = c.getProperties().iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                PropertyInfo p = (PropertyInfo)iterator1.next();
                if(p instanceof AttributePropertyInfo)
                    handleAttributeProp((AttributePropertyInfo)p, contentModel);
            } while(true);
            if(c.hasAttributeWildcard())
                contentModel.anyAttribute().namespace("##other").processContents("skip");
            ct.commit();
        }

        private void writeName(NonElement c, TypedXmlWriter xw)
        {
            QName tn = c.getTypeName();
            if(tn != null)
                xw._attribute("name", tn.getLocalPart());
        }

        private boolean containsValueProp(ClassInfo c)
        {
            for(Iterator iterator = c.getProperties().iterator(); iterator.hasNext();)
            {
                PropertyInfo p = (PropertyInfo)iterator.next();
                if(p instanceof ValuePropertyInfo)
                    return true;
            }

            return false;
        }

        private Tree buildPropertyContentModel(PropertyInfo p)
        {
            switch(_cls2..SwitchMap.com.sun.xml.bind.v2.model.core.PropertyKind[p.kind().ordinal()])
            {
            case 3: // '\003'
                return handleElementProp((ElementPropertyInfo)p);

            case 1: // '\001'
                return null;

            case 4: // '\004'
                return handleReferenceProp((ReferencePropertyInfo)p);

            case 5: // '\005'
                return handleMapProp((MapPropertyInfo)p);

            case 2: // '\002'
                if(!$assertionsDisabled)
                    throw new AssertionError();
                else
                    throw new IllegalStateException();
            }
            if(!$assertionsDisabled)
                throw new AssertionError();
            else
                throw new IllegalStateException();
        }

        private Tree handleElementProp(final ElementPropertyInfo ep)
        {
            if(ep.isValueList())
                return new Tree.Term() {

                    protected void write(ContentModelContainer parent, boolean isOptional, boolean repeated)
                    {
                        TypeRef t = (TypeRef)ep.getTypes().get(0);
                        LocalElement e = parent.element();
                        e.block();
                        QName tn = t.getTagName();
                        e.name(tn.getLocalPart());
                        com.sun.xml.bind.v2.schemagen.xmlschema.List lst = e.simpleType().list();
                        writeTypeRef(lst, t, "itemType");
                        elementFormDefault.writeForm(e, tn);
                        writeOccurs(e, isOptional || !ep.isRequired(), repeated);
                    }

                    final ElementPropertyInfo val$ep;
                    final Namespace this$1;

                
                {
                    this.this$1 = Namespace.this;
                    ep = elementpropertyinfo;
                    super();
                }
                }
;
            ArrayList children = new ArrayList();
            final TypeRef t;
            for(Iterator iterator = ep.getTypes().iterator(); iterator.hasNext(); children.add(new Tree.Term() {

        protected void write(ContentModelContainer parent, boolean isOptional, boolean repeated)
        {
            LocalElement e = parent.element();
            QName tn = t.getTagName();
            PropertyInfo propInfo = t.getSource();
            TypeInfo parentInfo = propInfo != null ? propInfo.parent() : null;
            if(canBeDirectElementRef(t, tn, parentInfo))
            {
                if(!t.getTarget().isSimpleType() && (t.getTarget() instanceof ClassInfo) && collisionChecker.findDuplicate((ClassInfo)t.getTarget()))
                {
                    e.ref(new QName(uri, tn.getLocalPart()));
                } else
                {
                    QName elemName = null;
                    if(t.getTarget() instanceof Element)
                    {
                        Element te = (Element)t.getTarget();
                        elemName = te.getElementName();
                    }
                    Collection refs = propInfo.ref();
                    if(refs != null && !refs.isEmpty() && elemName != null)
                    {
                        ClassInfoImpl cImpl = null;
                        Iterator iterator1 = refs.iterator();
                        do
                        {
                            if(!iterator1.hasNext())
                                break;
                            TypeInfo ref = (TypeInfo)iterator1.next();
                            if(ref != null && !(ref instanceof ClassInfoImpl) || !elemName.equals(((ClassInfoImpl)ref).getElementName()))
                                continue;
                            cImpl = (ClassInfoImpl)ref;
                            break;
                        } while(true);
                        if(cImpl != null)
                        {
                            if(tn.getNamespaceURI() != null && tn.getNamespaceURI().trim().length() != 0)
                                e.ref(new QName(tn.getNamespaceURI(), tn.getLocalPart()));
                            else
                                e.ref(new QName(cImpl.getElementName().getNamespaceURI(), tn.getLocalPart()));
                        } else
                        {
                            e.ref(new QName("", tn.getLocalPart()));
                        }
                    } else
                    {
                        e.ref(tn);
                    }
                }
            } else
            {
                e.name(tn.getLocalPart());
                writeTypeRef(e, t, "type");
                elementFormDefault.writeForm(e, tn);
            }
            if(t.isNillable())
                e.nillable(true);
            if(t.getDefaultValue() != null)
                e._default(t.getDefaultValue());
            writeOccurs(e, isOptional, repeated);
        }

        final TypeRef val$t;
        final Namespace this$1;

                
                {
                    this.this$1 = Namespace.this;
                    t = typeref;
                    super();
                }
    }
))
                t = (TypeRef)iterator.next();

            final Tree choice = Tree.makeGroup(GroupKind.CHOICE, children).makeOptional(!ep.isRequired()).makeRepeated(ep.isCollection());
            final QName ename = ep.getXmlName();
            if(ename != null)
                return new Tree.Term() {

                    protected void write(ContentModelContainer parent, boolean isOptional, boolean repeated)
                    {
                        LocalElement e = parent.element();
                        if(ename.getNamespaceURI().length() > 0 && !ename.getNamespaceURI().equals(uri))
                        {
                            e.ref(new QName(ename.getNamespaceURI(), ename.getLocalPart()));
                            return;
                        }
                        e.name(ename.getLocalPart());
                        elementFormDefault.writeForm(e, ename);
                        if(ep.isCollectionNillable())
                            e.nillable(true);
                        writeOccurs(e, !ep.isCollectionRequired(), repeated);
                        ComplexType p = e.complexType();
                        choice.write(p);
                    }

                    final QName val$ename;
                    final ElementPropertyInfo val$ep;
                    final Tree val$choice;
                    final Namespace this$1;

                
                {
                    this.this$1 = Namespace.this;
                    ename = qname;
                    ep = elementpropertyinfo;
                    choice = tree;
                    super();
                }
                }
;
            else
                return choice;
        }

        private boolean canBeDirectElementRef(TypeRef t, QName tn, TypeInfo parentInfo)
        {
            Element te = null;
            ClassInfo ci = null;
            QName targetTagName = null;
            if(t.isNillable() || t.getDefaultValue() != null)
                return false;
            if(t.getTarget() instanceof Element)
            {
                te = (Element)t.getTarget();
                targetTagName = te.getElementName();
                if(te instanceof ClassInfo)
                    ci = (ClassInfo)te;
            }
            String nsUri = tn.getNamespaceURI();
            if(!nsUri.equals(uri) && nsUri.length() > 0 && (!(parentInfo instanceof ClassInfo) || ((ClassInfo)parentInfo).getTypeName() != null))
                return true;
            if(ci != null && targetTagName != null && te.getScope() == null && targetTagName.getNamespaceURI() == null && targetTagName.equals(tn))
                return true;
            if(te != null)
                return targetTagName != null && targetTagName.equals(tn);
            else
                return false;
        }

        private void handleAttributeProp(AttributePropertyInfo ap, AttrDecls attr)
        {
            LocalAttribute localAttribute = attr.attribute();
            String attrURI = ap.getXmlName().getNamespaceURI();
            if(attrURI.equals(""))
            {
                localAttribute.name(ap.getXmlName().getLocalPart());
                writeAttributeTypeRef(ap, localAttribute);
                attributeFormDefault.writeForm(localAttribute, ap.getXmlName());
            } else
            {
                localAttribute.ref(ap.getXmlName());
            }
            if(ap.isRequired())
                localAttribute.use("required");
        }

        private void writeAttributeTypeRef(AttributePropertyInfo ap, AttributeType a)
        {
            if(ap.isCollection())
                writeTypeRef(a.simpleType().list(), ap, "itemType");
            else
                writeTypeRef(a, ap, "type");
        }

        private Tree handleReferenceProp(final ReferencePropertyInfo rp)
        {
            ArrayList children = new ArrayList();
            final Element e;
            for(Iterator iterator = rp.getElements().iterator(); iterator.hasNext(); children.add(new Tree.Term() {

        protected void write(ContentModelContainer parent, boolean isOptional, boolean repeated)
        {
            LocalElement eref = parent.element();
            boolean local = false;
            QName en = e.getElementName();
            if(e.getScope() != null)
            {
                boolean qualified = en.getNamespaceURI().equals(uri);
                boolean unqualified = en.getNamespaceURI().equals("");
                if(qualified || unqualified)
                {
                    if(unqualified)
                    {
                        if(elementFormDefault.isEffectivelyQualified)
                            eref.form("unqualified");
                    } else
                    if(!elementFormDefault.isEffectivelyQualified)
                        eref.form("qualified");
                    local = true;
                    eref.name(en.getLocalPart());
                    if(e instanceof ClassInfo)
                        writeTypeRef(eref, (ClassInfo)e, "type");
                    else
                        writeTypeRef(eref, ((ElementInfo)e).getContentType(), "type");
                }
            }
            if(!local)
                eref.ref(en);
            writeOccurs(eref, isOptional, repeated);
        }

        final Element val$e;
        final Namespace this$1;

                
                {
                    this.this$1 = Namespace.this;
                    e = element;
                    super();
                }
    }
))
                e = (Element)iterator.next();

            final WildcardMode wc = rp.getWildcard();
            if(wc != null)
                children.add(new Tree.Term() {

                    protected void write(ContentModelContainer parent, boolean isOptional, boolean repeated)
                    {
                        Any any = parent.any();
                        String pcmode = XmlSchemaGenerator.getProcessContentsModeName(wc);
                        if(pcmode != null)
                            any.processContents(pcmode);
                        any.namespace("##other");
                        writeOccurs(any, isOptional, repeated);
                    }

                    final WildcardMode val$wc;
                    final Namespace this$1;

                
                {
                    this.this$1 = Namespace.this;
                    wc = wildcardmode;
                    super();
                }
                }
);
            final Tree choice = Tree.makeGroup(GroupKind.CHOICE, children).makeRepeated(rp.isCollection()).makeOptional(!rp.isRequired());
            final QName ename = rp.getXmlName();
            if(ename != null)
                return new Tree.Term() {

                    protected void write(ContentModelContainer parent, boolean isOptional, boolean repeated)
                    {
                        LocalElement e = parent.element().name(ename.getLocalPart());
                        elementFormDefault.writeForm(e, ename);
                        if(rp.isCollectionNillable())
                            e.nillable(true);
                        writeOccurs(e, true, repeated);
                        ComplexType p = e.complexType();
                        choice.write(p);
                    }

                    final QName val$ename;
                    final ReferencePropertyInfo val$rp;
                    final Tree val$choice;
                    final Namespace this$1;

                
                {
                    this.this$1 = Namespace.this;
                    ename = qname;
                    rp = referencepropertyinfo;
                    choice = tree;
                    super();
                }
                }
;
            else
                return choice;
        }

        private Tree handleMapProp(final MapPropertyInfo mp)
        {
            return new Tree.Term() {

                protected void write(ContentModelContainer parent, boolean isOptional, boolean repeated)
                {
                    QName ename = mp.getXmlName();
                    LocalElement e = parent.element();
                    elementFormDefault.writeForm(e, ename);
                    if(mp.isCollectionNillable())
                        e.nillable(true);
                    e = e.name(ename.getLocalPart());
                    writeOccurs(e, isOptional, repeated);
                    ComplexType p = e.complexType();
                    e = p.sequence().element();
                    e.name("entry").minOccurs(0).maxOccurs("unbounded");
                    ExplicitGroup seq = e.complexType().sequence();
                    writeKeyOrValue(seq, "key", mp.getKeyType());
                    writeKeyOrValue(seq, "value", mp.getValueType());
                }

                final MapPropertyInfo val$mp;
                final Namespace this$1;

                
                {
                    this.this$1 = Namespace.this;
                    mp = mappropertyinfo;
                    super();
                }
            }
;
        }

        private void writeKeyOrValue(ExplicitGroup seq, String tagName, NonElement typeRef)
        {
            LocalElement key = seq.element().name(tagName);
            key.minOccurs(0);
            writeTypeRef(key, typeRef, "type");
        }

        public void addGlobalAttribute(AttributePropertyInfo ap)
        {
            attributeDecls.put(ap.getXmlName().getLocalPart(), ap);
            addDependencyTo(ap.getTarget().getTypeName());
        }

        public void addGlobalElement(TypeRef tref)
        {
            elementDecls.put(tref.getTagName().getLocalPart(), new ElementWithType(false, tref.getTarget()));
            addDependencyTo(tref.getTarget().getTypeName());
        }

        public String toString()
        {
            StringBuilder buf = new StringBuilder();
            buf.append("[classes=").append(classes);
            buf.append(",elementDecls=").append(elementDecls);
            buf.append(",enums=").append(enums);
            buf.append("]");
            return super.toString();
        }

        final String uri;
        private final Set depends = new LinkedHashSet();
        private boolean selfReference;
        private final Set classes = new LinkedHashSet();
        private final Set enums = new LinkedHashSet();
        private final Set arrays = new LinkedHashSet();
        private final MultiMap attributeDecls = new MultiMap(null);
        private final MultiMap elementDecls;
        private Form attributeFormDefault;
        private Form elementFormDefault;
        private boolean useSwaRef;
        private boolean useMimeNs;
        private final Set written = new HashSet();
        static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/schemagen/XmlSchemaGenerator.desiredAssertionStatus();
        final XmlSchemaGenerator this$0;
















        public Namespace(String uri)
        {
            this$0 = XmlSchemaGenerator.this;
            super();
            elementDecls = new MultiMap(new ElementWithType(true, anyType));
            this.uri = uri;
            if(!$assertionsDisabled && namespaces.containsKey(uri))
            {
                throw new AssertionError();
            } else
            {
                namespaces.put(uri, this);
                return;
            }
        }
    }


    public XmlSchemaGenerator(Navigator navigator, TypeInfoSet types)
    {
        namespaces = new TreeMap(NAMESPACE_COMPARATOR);
        this.navigator = navigator;
        this.types = types;
        stringType = types.getTypeInfo(navigator.ref(java/lang/String));
        anyType = types.getAnyTypeInfo();
        ClassInfo ci;
        for(Iterator iterator = types.beans().values().iterator(); iterator.hasNext(); add(ci))
            ci = (ClassInfo)iterator.next();

        ElementInfo ei1;
        for(Iterator iterator1 = types.getElementMappings(null).values().iterator(); iterator1.hasNext(); add(ei1))
            ei1 = (ElementInfo)iterator1.next();

        EnumLeafInfo ei;
        for(Iterator iterator2 = types.enums().values().iterator(); iterator2.hasNext(); add(ei))
            ei = (EnumLeafInfo)iterator2.next();

        ArrayInfo a;
        for(Iterator iterator3 = types.arrays().values().iterator(); iterator3.hasNext(); add(a))
            a = (ArrayInfo)iterator3.next();

    }

    private Namespace getNamespace(String uri)
    {
        Namespace n = (Namespace)namespaces.get(uri);
        if(n == null)
            namespaces.put(uri, n = new Namespace(uri));
        return n;
    }

    public void add(ClassInfo clazz)
    {
        if(!$assertionsDisabled && clazz == null)
            throw new AssertionError();
        String nsUri = null;
        if(clazz.getClazz() == navigator.asDecl(com/sun/xml/bind/api/CompositeStructure))
            return;
        if(clazz.isElement())
        {
            nsUri = clazz.getElementName().getNamespaceURI();
            Namespace ns = getNamespace(nsUri);
            ns.classes.add(clazz);
            ns.addDependencyTo(clazz.getTypeName());
            add(clazz.getElementName(), false, ((NonElement) (clazz)));
        }
        QName tn = clazz.getTypeName();
        if(tn != null)
            nsUri = tn.getNamespaceURI();
        else
        if(nsUri == null)
            return;
        Namespace n = getNamespace(nsUri);
        n.classes.add(clazz);
        ClassInfo bc = clazz.getProperties().iterator();
        do
        {
            if(!bc.hasNext())
                break;
            PropertyInfo p = (PropertyInfo)bc.next();
            n.processForeignNamespaces(p, 1);
            if(p instanceof AttributePropertyInfo)
            {
                AttributePropertyInfo ap = (AttributePropertyInfo)p;
                String aUri = ap.getXmlName().getNamespaceURI();
                if(aUri.length() > 0)
                {
                    getNamespace(aUri).addGlobalAttribute(ap);
                    n.addDependencyTo(ap.getXmlName());
                }
            }
            if(p instanceof ElementPropertyInfo)
            {
                ElementPropertyInfo ep = (ElementPropertyInfo)p;
                Iterator iterator = ep.getTypes().iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    TypeRef tref = (TypeRef)iterator.next();
                    String eUri = tref.getTagName().getNamespaceURI();
                    if(eUri.length() > 0 && !eUri.equals(n.uri))
                    {
                        getNamespace(eUri).addGlobalElement(tref);
                        n.addDependencyTo(tref.getTagName());
                    }
                } while(true);
            }
            if(generateSwaRefAdapter(p))
                n.useSwaRef = true;
            MimeType mimeType = p.getExpectedMimeType();
            if(mimeType != null)
                n.useMimeNs = true;
        } while(true);
        bc = clazz.getBaseClass();
        if(bc != null)
        {
            add(bc);
            n.addDependencyTo(bc.getTypeName());
        }
    }

    public void add(ElementInfo elem)
    {
        if(!$assertionsDisabled && elem == null)
            throw new AssertionError();
        boolean nillable = false;
        QName name = elem.getElementName();
        Namespace n = getNamespace(name.getNamespaceURI());
        ElementInfo ei;
        if(elem.getScope() != null)
            ei = types.getElementInfo(elem.getScope().getClazz(), name);
        else
            ei = types.getElementInfo(null, name);
        XmlElement xmlElem = (XmlElement)ei.getProperty().readAnnotation(javax/xml/bind/annotation/XmlElement);
        if(xmlElem == null)
            nillable = false;
        else
            nillable = xmlElem.nillable();
        Objects.requireNonNull(n);
        n.elementDecls.put(name.getLocalPart(), new Namespace.ElementWithType(n, nillable, elem.getContentType()));
        n.processForeignNamespaces(elem.getProperty(), 1);
    }

    public void add(EnumLeafInfo envm)
    {
        if(!$assertionsDisabled && envm == null)
            throw new AssertionError();
        String nsUri = null;
        if(envm.isElement())
        {
            nsUri = envm.getElementName().getNamespaceURI();
            Namespace ns = getNamespace(nsUri);
            ns.enums.add(envm);
            ns.addDependencyTo(envm.getTypeName());
            add(envm.getElementName(), false, ((NonElement) (envm)));
        }
        QName typeName = envm.getTypeName();
        if(typeName != null)
            nsUri = typeName.getNamespaceURI();
        else
        if(nsUri == null)
            return;
        Namespace n = getNamespace(nsUri);
        n.enums.add(envm);
        n.addDependencyTo(envm.getBaseType().getTypeName());
    }

    public void add(ArrayInfo a)
    {
        if(!$assertionsDisabled && a == null)
        {
            throw new AssertionError();
        } else
        {
            String namespaceURI = a.getTypeName().getNamespaceURI();
            Namespace n = getNamespace(namespaceURI);
            n.arrays.add(a);
            n.addDependencyTo(a.getItemType().getTypeName());
            return;
        }
    }

    public void add(QName tagName, boolean isNillable, NonElement type)
    {
        if(type != null && type.getType() == navigator.ref(com/sun/xml/bind/api/CompositeStructure))
            return;
        Namespace n = getNamespace(tagName.getNamespaceURI());
        Objects.requireNonNull(n);
        n.elementDecls.put(tagName.getLocalPart(), new Namespace.ElementWithType(n, isNillable, type));
        if(type != null)
            n.addDependencyTo(type.getTypeName());
    }

    public void writeEpisodeFile(XmlSerializer out)
    {
        Bindings root = (Bindings)TXW.create(com/sun/xml/bind/v2/schemagen/episode/Bindings, out);
        if(namespaces.containsKey(""))
            root._namespace("http://java.sun.com/xml/ns/jaxb", "jaxb");
        root.version("2.1");
        Bindings group;
label0:
        for(Iterator iterator = namespaces.entrySet().iterator(); iterator.hasNext(); group.commit(true))
        {
            java.util.Map.Entry e = (java.util.Map.Entry)iterator.next();
            group = root.bindings();
            String tns = (String)e.getKey();
            String prefix;
            if(!tns.equals(""))
            {
                group._namespace(tns, "tns");
                prefix = "tns:";
            } else
            {
                prefix = "";
            }
            group.scd((new StringBuilder()).append("x-schema::").append(tns.equals("") ? "" : "tns").toString());
            group.schemaBindings().map(false);
            Iterator iterator1 = ((Namespace)e.getValue()).classes.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                ClassInfo ci = (ClassInfo)iterator1.next();
                if(ci.getTypeName() != null)
                {
                    if(ci.getTypeName().getNamespaceURI().equals(tns))
                    {
                        Bindings child = group.bindings();
                        child.scd((new StringBuilder()).append('~').append(prefix).append(ci.getTypeName().getLocalPart()).toString());
                        child.klass().ref(ci.getName());
                    }
                    if(ci.isElement() && ci.getElementName().getNamespaceURI().equals(tns))
                    {
                        Bindings child = group.bindings();
                        child.scd((new StringBuilder()).append(prefix).append(ci.getElementName().getLocalPart()).toString());
                        child.klass().ref(ci.getName());
                    }
                }
            } while(true);
            iterator1 = ((Namespace)e.getValue()).enums.iterator();
            do
            {
                if(!iterator1.hasNext())
                    continue label0;
                EnumLeafInfo en = (EnumLeafInfo)iterator1.next();
                if(en.getTypeName() != null)
                {
                    Bindings child = group.bindings();
                    child.scd((new StringBuilder()).append('~').append(prefix).append(en.getTypeName().getLocalPart()).toString());
                    child.klass().ref(navigator.getClassName(en.getClazz()));
                }
            } while(true);
        }

        root.commit();
    }

    public void write(SchemaOutputResolver resolver, ErrorListener errorListener)
        throws IOException
    {
        if(resolver == null)
            throw new IllegalArgumentException();
        if(logger.isLoggable(Level.FINE))
            logger.log(Level.FINE, (new StringBuilder()).append("Writing XML Schema for ").append(toString()).toString(), new StackRecorder());
        resolver = new FoolProofResolver(resolver);
        this.errorListener = errorListener;
        Map schemaLocations = types.getSchemaLocations();
        Map out = new HashMap();
        Map systemIds = new HashMap();
        namespaces.remove("http://www.w3.org/2001/XMLSchema");
        Namespace n;
        for(Iterator iterator = namespaces.values().iterator(); iterator.hasNext(); n.resetWritten())
        {
            n = (Namespace)iterator.next();
            String schemaLocation = (String)schemaLocations.get(n.uri);
            if(schemaLocation != null)
            {
                systemIds.put(n, schemaLocation);
                continue;
            }
            Result output = resolver.createOutput(n.uri, (new StringBuilder()).append("schema").append(out.size() + 1).append(".xsd").toString());
            if(output != null)
            {
                out.put(n, output);
                systemIds.put(n, output.getSystemId());
            }
        }

        Iterator iterator1 = out.entrySet().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            java.util.Map.Entry e = (java.util.Map.Entry)iterator1.next();
            Result result = (Result)e.getValue();
            ((Namespace)e.getKey()).writeTo(result, systemIds);
            if(result instanceof StreamResult)
            {
                OutputStream outputStream = ((StreamResult)result).getOutputStream();
                if(outputStream != null)
                {
                    outputStream.close();
                } else
                {
                    Writer writer = ((StreamResult)result).getWriter();
                    if(writer != null)
                        writer.close();
                }
            }
        } while(true);
    }

    private boolean generateSwaRefAdapter(NonElementRef typeRef)
    {
        return generateSwaRefAdapter(typeRef.getSource());
    }

    private boolean generateSwaRefAdapter(PropertyInfo prop)
    {
        Adapter adapter = prop.getAdapter();
        if(adapter == null)
            return false;
        Object o = navigator.asDecl(com/sun/xml/bind/v2/runtime/SwaRefAdapter);
        if(o == null)
            return false;
        else
            return o.equals(adapter.adapterType);
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder();
        Namespace ns;
        for(Iterator iterator = namespaces.values().iterator(); iterator.hasNext(); buf.append(ns.uri).append('=').append(ns))
        {
            ns = (Namespace)iterator.next();
            if(buf.length() > 0)
                buf.append(',');
        }

        return (new StringBuilder()).append(super.toString()).append('[').append(buf).append(']').toString();
    }

    private static String getProcessContentsModeName(WildcardMode wc)
    {
        switch(_cls2..SwitchMap.com.sun.xml.bind.v2.model.core.WildcardMode[wc.ordinal()])
        {
        case 1: // '\001'
        case 2: // '\002'
            return wc.name().toLowerCase();

        case 3: // '\003'
            return null;
        }
        throw new IllegalStateException();
    }

    protected static String relativize(String uri, String baseUri)
    {
        URI theUri;
        URI theBaseUri;
        String uriPath;
        String basePath;
        String relPath;
        try
        {
            if(!$assertionsDisabled && uri == null)
                throw new AssertionError();
            if(baseUri == null)
                return uri;
        }
        catch(URISyntaxException e)
        {
            throw new InternalError((new StringBuilder()).append("Error escaping one of these uris:\n\t").append(uri).append("\n\t").append(baseUri).toString());
        }
        theUri = new URI(Util.escapeURI(uri));
        theBaseUri = new URI(Util.escapeURI(baseUri));
        if(theUri.isOpaque() || theBaseUri.isOpaque())
            return uri;
        if(!Util.equalsIgnoreCase(theUri.getScheme(), theBaseUri.getScheme()) || !Util.equal(theUri.getAuthority(), theBaseUri.getAuthority()))
            return uri;
        uriPath = theUri.getPath();
        basePath = theBaseUri.getPath();
        if(!basePath.endsWith("/"))
            basePath = Util.normalizeUriPath(basePath);
        if(uriPath.equals(basePath))
            return ".";
        relPath = calculateRelativePath(uriPath, basePath, fixNull(theUri.getScheme()).equals("file"));
        if(relPath == null)
            return uri;
        StringBuilder relUri = new StringBuilder();
        relUri.append(relPath);
        if(theUri.getQuery() != null)
            relUri.append('?').append(theUri.getQuery());
        if(theUri.getFragment() != null)
            relUri.append('#').append(theUri.getFragment());
        return relUri.toString();
    }

    private static String fixNull(String s)
    {
        if(s == null)
            return "";
        else
            return s;
    }

    private static String calculateRelativePath(String uri, String base, boolean fileUrl)
    {
        boolean onWindows = File.pathSeparatorChar == ';';
        if(base == null)
            return null;
        if(fileUrl && onWindows && startsWithIgnoreCase(uri, base) || uri.startsWith(base))
            return uri.substring(base.length());
        else
            return (new StringBuilder()).append("../").append(calculateRelativePath(uri, Util.getParentUriPath(base), fileUrl)).toString();
    }

    private static boolean startsWithIgnoreCase(String s, String t)
    {
        return s.toUpperCase().startsWith(t.toUpperCase());
    }

    private static final Logger logger = Util.getClassLogger();
    private final Map namespaces;
    private ErrorListener errorListener;
    private Navigator navigator;
    private final TypeInfoSet types;
    private final NonElement stringType;
    private final NonElement anyType;
    private final CollisionCheckStack collisionChecker = new CollisionCheckStack();
    private static final Comparator NAMESPACE_COMPARATOR = new Comparator() {

        public int compare(String lhs, String rhs)
        {
            return -lhs.compareTo(rhs);
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((String)obj, (String)obj1);
        }

    }
;
    private static final String newline = "\n";
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/schemagen/XmlSchemaGenerator.desiredAssertionStatus();











}

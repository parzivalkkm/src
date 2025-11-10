// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModelBuilder.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.WhiteSpaceProcessor;
import com.sun.xml.bind.util.Which;
import com.sun.xml.bind.v2.model.annotation.*;
import com.sun.xml.bind.v2.model.core.*;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.model.runtime.RuntimePropertyInfo;
import com.sun.xml.bind.v2.runtime.IllegalAnnotationException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.*;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            TypeInfoSetImpl, EnumLeafInfoImpl, ClassInfoImpl, ElementInfoImpl, 
//            ArrayInfoImpl, RegistryInfoImpl, ModelBuilderI, Messages, 
//            BuiltinLeafInfoImpl, SecureLoader

public class ModelBuilder
    implements ModelBuilderI
{

    public ModelBuilder(AnnotationReader reader, Navigator navigator, Map subclassReplacements, String defaultNamespaceRemap)
    {
        this.reader = reader;
        nav = navigator;
        this.subclassReplacements = subclassReplacements;
        if(defaultNamespaceRemap == null)
            defaultNamespaceRemap = "";
        defaultNsUri = defaultNamespaceRemap;
        reader.setErrorHandler(proxyErrorHandler);
    }

    protected TypeInfoSetImpl createTypeInfoSet()
    {
        return new TypeInfoSetImpl(nav, reader, BuiltinLeafInfoImpl.createLeaves(nav));
    }

    public NonElement getClassInfo(Object clazz, Locatable upstream)
    {
        return getClassInfo(clazz, false, upstream);
    }

    public NonElement getClassInfo(Object clazz, boolean searchForSuperClass, Locatable upstream)
    {
        if(!$assertionsDisabled && clazz == null)
            throw new AssertionError();
        NonElement r = typeInfoSet.getClassInfo(clazz);
        if(r != null)
            return r;
        if(nav.isEnum(clazz))
        {
            EnumLeafInfoImpl li = createEnumLeafInfo(clazz, upstream);
            typeInfoSet.add(li);
            r = li;
            addTypeName(r);
        } else
        {
            boolean isReplaced = subclassReplacements.containsKey(clazz);
            if(isReplaced && !searchForSuperClass)
                r = getClassInfo(subclassReplacements.get(clazz), upstream);
            else
            if(reader.hasClassAnnotation(clazz, javax/xml/bind/annotation/XmlTransient) || isReplaced)
            {
                r = getClassInfo(nav.getSuperClass(clazz), searchForSuperClass, ((Locatable) (new ClassLocatable(upstream, clazz, nav))));
            } else
            {
                ClassInfoImpl ci = createClassInfo(clazz, upstream);
                typeInfoSet.add(ci);
                for(Iterator iterator = ci.getProperties().iterator(); iterator.hasNext();)
                {
                    PropertyInfo p = (PropertyInfo)iterator.next();
                    if(p.kind() == PropertyKind.REFERENCE)
                    {
                        addToRegistry(clazz, (Locatable)p);
                        Class prmzdClasses[] = getParametrizedTypes(p);
                        if(prmzdClasses != null)
                        {
                            Class aclass[] = prmzdClasses;
                            int k = aclass.length;
                            for(int l = 0; l < k; l++)
                            {
                                Class prmzdClass = aclass[l];
                                if(prmzdClass != clazz)
                                    addToRegistry(prmzdClass, (Locatable)p);
                            }

                        }
                    }
                    Iterator iterator1 = p.ref().iterator();
                    TypeInfo typeinfo;
                    while(iterator1.hasNext()) 
                        typeinfo = (TypeInfo)iterator1.next();
                }

                ci.getBaseClass();
                r = ci;
                addTypeName(r);
            }
        }
        XmlSeeAlso sa = (XmlSeeAlso)reader.getClassAnnotation(javax/xml/bind/annotation/XmlSeeAlso, clazz, upstream);
        if(sa != null)
        {
            Object aobj[] = reader.getClassArrayValue(sa, "value");
            int i = aobj.length;
            for(int j = 0; j < i; j++)
            {
                Object t = aobj[j];
                getTypeInfo(t, (Locatable)sa);
            }

        }
        return r;
    }

    private void addToRegistry(Object clazz, Locatable p)
    {
        String pkg = nav.getPackageName(clazz);
        if(!registries.containsKey(pkg))
        {
            Object c = nav.loadObjectFactory(clazz, pkg);
            if(c != null)
                addRegistry(c, p);
        }
    }

    private Class[] getParametrizedTypes(PropertyInfo p)
    {
        try
        {
            Type pType = ((RuntimePropertyInfo)p).getIndividualType();
            if(pType instanceof ParameterizedType)
            {
                ParameterizedType prmzdType = (ParameterizedType)pType;
                if(prmzdType.getRawType() == javax/xml/bind/JAXBElement)
                {
                    Type actualTypes[] = prmzdType.getActualTypeArguments();
                    Class result[] = new Class[actualTypes.length];
                    for(int i = 0; i < actualTypes.length; i++)
                        result[i] = (Class)actualTypes[i];

                    return result;
                }
            }
        }
        catch(Exception e)
        {
            logger.log(Level.FINE, (new StringBuilder()).append("Error in ModelBuilder.getParametrizedTypes. ").append(e.getMessage()).toString());
        }
        return null;
    }

    private void addTypeName(NonElement r)
    {
        QName t = r.getTypeName();
        if(t == null)
            return;
        TypeInfo old = (TypeInfo)typeNames.put(t, r);
        if(old != null)
            reportError(new IllegalAnnotationException(Messages.CONFLICTING_XML_TYPE_MAPPING.format(new Object[] {
                r.getTypeName()
            }), old, r));
    }

    public NonElement getTypeInfo(Object t, Locatable upstream)
    {
        NonElement r = typeInfoSet.getTypeInfo(t);
        if(r != null)
            return r;
        if(nav.isArray(t))
        {
            ArrayInfoImpl ai = createArrayInfo(upstream, t);
            addTypeName(ai);
            typeInfoSet.add(ai);
            return ai;
        }
        Object c = nav.asDecl(t);
        if(!$assertionsDisabled && c == null)
            throw new AssertionError((new StringBuilder()).append(t.toString()).append(" must be a leaf, but we failed to recognize it.").toString());
        else
            return getClassInfo(c, upstream);
    }

    public NonElement getTypeInfo(Ref ref)
    {
        if(!$assertionsDisabled && ref.valueList)
            throw new AssertionError();
        Object c = nav.asDecl(ref.type);
        if(c != null && reader.getClassAnnotation(javax/xml/bind/annotation/XmlRegistry, c, null) != null)
        {
            if(!registries.containsKey(nav.getPackageName(c)))
                addRegistry(c, null);
            return null;
        } else
        {
            return getTypeInfo(ref.type, null);
        }
    }

    protected EnumLeafInfoImpl createEnumLeafInfo(Object clazz, Locatable upstream)
    {
        return new EnumLeafInfoImpl(this, upstream, clazz, nav.use(clazz));
    }

    protected ClassInfoImpl createClassInfo(Object clazz, Locatable upstream)
    {
        return new ClassInfoImpl(this, upstream, clazz);
    }

    protected ElementInfoImpl createElementInfo(RegistryInfoImpl registryInfo, Object m)
        throws IllegalAnnotationException
    {
        return new ElementInfoImpl(this, registryInfo, m);
    }

    protected ArrayInfoImpl createArrayInfo(Locatable upstream, Object arrayType)
    {
        return new ArrayInfoImpl(this, upstream, arrayType);
    }

    public RegistryInfo addRegistry(Object registryClass, Locatable upstream)
    {
        return new RegistryInfoImpl(this, upstream, registryClass);
    }

    public RegistryInfo getRegistry(String packageName)
    {
        return (RegistryInfo)registries.get(packageName);
    }

    public TypeInfoSet link()
    {
        if(!$assertionsDisabled && linked)
            throw new AssertionError();
        linked = true;
        ElementInfoImpl ei;
        for(Iterator iterator = typeInfoSet.getAllElements().iterator(); iterator.hasNext(); ei.link())
            ei = (ElementInfoImpl)iterator.next();

        ClassInfoImpl ci;
        for(Iterator iterator1 = typeInfoSet.beans().values().iterator(); iterator1.hasNext(); ci.link())
            ci = (ClassInfoImpl)iterator1.next();

        EnumLeafInfoImpl li;
        for(Iterator iterator2 = typeInfoSet.enums().values().iterator(); iterator2.hasNext(); li.link())
            li = (EnumLeafInfoImpl)iterator2.next();

        if(hadError)
            return null;
        else
            return typeInfoSet;
    }

    public void setErrorHandler(ErrorHandler errorHandler)
    {
        this.errorHandler = errorHandler;
    }

    public final void reportError(IllegalAnnotationException e)
    {
        hadError = true;
        if(errorHandler != null)
            errorHandler.error(e);
    }

    public boolean isReplaced(Object sc)
    {
        return subclassReplacements.containsKey(sc);
    }

    public Navigator getNavigator()
    {
        return nav;
    }

    public AnnotationReader getReader()
    {
        return reader;
    }

    private static final Logger logger = Logger.getLogger(com/sun/xml/bind/v2/model/impl/ModelBuilder.getName());
    final TypeInfoSetImpl typeInfoSet = createTypeInfoSet();
    public final AnnotationReader reader;
    public final Navigator nav;
    private final Map typeNames = new HashMap();
    public final String defaultNsUri;
    final Map registries = new HashMap();
    private final Map subclassReplacements;
    private ErrorHandler errorHandler;
    private boolean hadError;
    public boolean hasSwaRef;
    private final ErrorHandler proxyErrorHandler = new ErrorHandler() {

        public void error(IllegalAnnotationException e)
        {
            reportError(e);
        }

        final ModelBuilder this$0;

            
            {
                this.this$0 = ModelBuilder.this;
                super();
            }
    }
;
    private boolean linked;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/model/impl/ModelBuilder.desiredAssertionStatus();

    static 
    {
        try
        {
            XmlSchema s = null;
            s.location();
        }
        catch(NullPointerException nullpointerexception) { }
        catch(NoSuchMethodError e)
        {
            Messages res;
            if(SecureLoader.getClassClassLoader(javax/xml/bind/annotation/XmlSchema) == null)
                res = Messages.INCOMPATIBLE_API_VERSION_MUSTANG;
            else
                res = Messages.INCOMPATIBLE_API_VERSION;
            throw new LinkageError(res.format(new Object[] {
                Which.which(javax/xml/bind/annotation/XmlSchema), Which.which(com/sun/xml/bind/v2/model/impl/ModelBuilder)
            }));
        }
        try
        {
            WhiteSpaceProcessor.isWhiteSpace("xyz");
        }
        catch(NoSuchMethodError e)
        {
            throw new LinkageError(Messages.RUNNING_WITH_1_0_RUNTIME.format(new Object[] {
                Which.which(com/sun/xml/bind/WhiteSpaceProcessor), Which.which(com/sun/xml/bind/v2/model/impl/ModelBuilder)
            }));
        }
    }
}

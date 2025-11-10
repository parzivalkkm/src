// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeInfoSet.java

package com.sun.xml.bind.v2.model.core;

import com.sun.xml.bind.v2.model.nav.Navigator;
import java.util.Map;
import javax.xml.bind.JAXBException;
import javax.xml.bind.annotation.XmlNsForm;
import javax.xml.namespace.QName;
import javax.xml.transform.Result;

// Referenced classes of package com.sun.xml.bind.v2.model.core:
//            NonElement, ElementInfo, Ref

public interface TypeInfoSet
{

    public abstract Navigator getNavigator();

    public abstract NonElement getTypeInfo(Object obj);

    public abstract NonElement getAnyTypeInfo();

    public abstract NonElement getClassInfo(Object obj);

    public abstract Map arrays();

    public abstract Map beans();

    public abstract Map builtins();

    public abstract Map enums();

    public abstract ElementInfo getElementInfo(Object obj, QName qname);

    public abstract NonElement getTypeInfo(Ref ref);

    public abstract Map getElementMappings(Object obj);

    public abstract Iterable getAllElements();

    public abstract Map getXmlNs(String s);

    public abstract Map getSchemaLocations();

    public abstract XmlNsForm getElementFormDefault(String s);

    public abstract XmlNsForm getAttributeFormDefault(String s);

    public abstract void dump(Result result)
        throws JAXBException;
}

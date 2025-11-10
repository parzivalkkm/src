// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuiltinLeafInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.annotation.Locatable;
import com.sun.xml.bind.v2.model.core.BuiltinLeafInfo;
import com.sun.xml.bind.v2.model.core.Element;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.runtime.Location;
import java.util.*;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            LeafInfoImpl, RuntimeBuiltinLeafInfoImpl

public class BuiltinLeafInfoImpl extends LeafInfoImpl
    implements BuiltinLeafInfo
{

    protected transient BuiltinLeafInfoImpl(Object type, QName typeNames[])
    {
        super(type, typeNames.length <= 0 ? null : typeNames[0]);
        this.typeNames = typeNames;
    }

    public final QName[] getTypeNames()
    {
        return typeNames;
    }

    /**
     * @deprecated Method isElement is deprecated
     */

    public final boolean isElement()
    {
        return false;
    }

    /**
     * @deprecated Method getElementName is deprecated
     */

    public final QName getElementName()
    {
        return null;
    }

    /**
     * @deprecated Method asElement is deprecated
     */

    public final Element asElement()
    {
        return null;
    }

    public static Map createLeaves(Navigator nav)
    {
        Map leaves = new HashMap();
        RuntimeBuiltinLeafInfoImpl leaf;
        Object t;
        for(Iterator iterator = RuntimeBuiltinLeafInfoImpl.builtinBeanInfos.iterator(); iterator.hasNext(); leaves.put(t, new BuiltinLeafInfoImpl(t, leaf.getTypeNames())))
        {
            leaf = (RuntimeBuiltinLeafInfoImpl)iterator.next();
            t = nav.ref(leaf.getClazz());
        }

        return leaves;
    }

    public volatile String toString()
    {
        return super.toString();
    }

    public volatile boolean isSimpleType()
    {
        return super.isSimpleType();
    }

    public volatile Location getLocation()
    {
        return super.getLocation();
    }

    public volatile Locatable getUpstream()
    {
        return super.getUpstream();
    }

    public volatile QName getTypeName()
    {
        return super.getTypeName();
    }

    public volatile Object getType()
    {
        return super.getType();
    }

    private final QName typeNames[];
}

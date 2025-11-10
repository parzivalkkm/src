// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InternalAccessorFactory.java

package com.sun.xml.bind;

import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import java.lang.reflect.Field;
import javax.xml.bind.JAXBException;

// Referenced classes of package com.sun.xml.bind:
//            AccessorFactory

public interface InternalAccessorFactory
    extends AccessorFactory
{

    public abstract Accessor createFieldAccessor(Class class1, Field field, boolean flag, boolean flag1)
        throws JAXBException;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropertyInfo.java

package com.sun.xml.bind.v2.model.core;

import com.sun.xml.bind.v2.model.annotation.AnnotationSource;
import java.util.Collection;
import javax.activation.MimeType;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.core:
//            TypeInfo, PropertyKind, Adapter, ID

public interface PropertyInfo
    extends AnnotationSource
{

    public abstract TypeInfo parent();

    public abstract String getName();

    public abstract String displayName();

    public abstract boolean isCollection();

    public abstract Collection ref();

    public abstract PropertyKind kind();

    public abstract Adapter getAdapter();

    public abstract ID id();

    public abstract MimeType getExpectedMimeType();

    public abstract boolean inlineBinaryData();

    public abstract QName getSchemaType();
}

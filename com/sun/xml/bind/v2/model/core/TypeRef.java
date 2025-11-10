// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeRef.java

package com.sun.xml.bind.v2.model.core;

import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.core:
//            NonElementRef

public interface TypeRef
    extends NonElementRef
{

    public abstract QName getTagName();

    public abstract boolean isNillable();

    public abstract String getDefaultValue();
}

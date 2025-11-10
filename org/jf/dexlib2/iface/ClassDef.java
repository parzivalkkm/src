// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassDef.java

package org.jf.dexlib2.iface;

import java.util.List;
import java.util.Set;
import org.jf.dexlib2.iface.reference.TypeReference;

// Referenced classes of package org.jf.dexlib2.iface:
//            Annotatable

public interface ClassDef
    extends TypeReference, Annotatable
{

    public abstract String getType();

    public abstract int getAccessFlags();

    public abstract String getSuperclass();

    public abstract List getInterfaces();

    public abstract String getSourceFile();

    public abstract Set getAnnotations();

    public abstract Iterable getStaticFields();

    public abstract Iterable getInstanceFields();

    public abstract Iterable getFields();

    public abstract Iterable getDirectMethods();

    public abstract Iterable getVirtualMethods();

    public abstract Iterable getMethods();
}

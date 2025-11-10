// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CallSiteReference.java

package org.jf.dexlib2.iface.reference;

import java.util.List;

// Referenced classes of package org.jf.dexlib2.iface.reference:
//            Reference, MethodHandleReference, MethodProtoReference

public interface CallSiteReference
    extends Reference
{

    public abstract String getName();

    public abstract MethodHandleReference getMethodHandle();

    public abstract String getMethodName();

    public abstract MethodProtoReference getMethodProto();

    public abstract List getExtraArguments();

    public abstract int hashCode();

    public abstract boolean equals(Object obj);
}

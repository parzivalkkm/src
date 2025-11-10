// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Method.java

package org.jf.dexlib2.iface;

import java.util.List;
import java.util.Set;
import org.jf.dexlib2.iface.reference.MethodReference;

// Referenced classes of package org.jf.dexlib2.iface:
//            Member, MethodImplementation

public interface Method
    extends MethodReference, Member
{

    public abstract String getDefiningClass();

    public abstract String getName();

    public abstract List getParameters();

    public abstract String getReturnType();

    public abstract int getAccessFlags();

    public abstract Set getAnnotations();

    public abstract Set getHiddenApiRestrictions();

    public abstract MethodImplementation getImplementation();
}

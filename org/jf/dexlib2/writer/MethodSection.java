// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodSection.java

package org.jf.dexlib2.writer;

import org.jf.dexlib2.iface.reference.MethodProtoReference;
import org.jf.dexlib2.iface.reference.MethodReference;

// Referenced classes of package org.jf.dexlib2.writer:
//            IndexSection

public interface MethodSection
    extends IndexSection
{

    public abstract MethodReference getMethodReference(Object obj);

    public abstract Object getDefiningClass(MethodReference methodreference);

    public abstract MethodProtoReference getPrototype(MethodReference methodreference);

    public abstract MethodProtoReference getPrototype(Object obj);

    public abstract Object getName(MethodReference methodreference);

    public abstract int getMethodIndex(Object obj);
}

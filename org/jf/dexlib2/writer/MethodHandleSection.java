// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodHandleSection.java

package org.jf.dexlib2.writer;

import org.jf.dexlib2.iface.reference.*;

// Referenced classes of package org.jf.dexlib2.writer:
//            IndexSection

public interface MethodHandleSection
    extends IndexSection
{

    public abstract FieldReference getFieldReference(MethodHandleReference methodhandlereference);

    public abstract MethodReference getMethodReference(MethodHandleReference methodhandlereference);
}

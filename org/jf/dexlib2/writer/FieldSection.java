// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldSection.java

package org.jf.dexlib2.writer;

import org.jf.dexlib2.iface.reference.FieldReference;

// Referenced classes of package org.jf.dexlib2.writer:
//            IndexSection

public interface FieldSection
    extends IndexSection
{

    public abstract Object getDefiningClass(FieldReference fieldreference);

    public abstract Object getFieldType(FieldReference fieldreference);

    public abstract Object getName(FieldReference fieldreference);

    public abstract int getFieldIndex(Object obj);
}

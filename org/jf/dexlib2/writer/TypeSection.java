// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeSection.java

package org.jf.dexlib2.writer;

import org.jf.dexlib2.iface.reference.TypeReference;

// Referenced classes of package org.jf.dexlib2.writer:
//            NullableIndexSection

public interface TypeSection
    extends NullableIndexSection
{

    public abstract Object getString(Object obj);

    public abstract int getItemIndex(TypeReference typereference);
}

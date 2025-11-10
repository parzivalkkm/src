// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderStringReference.java

package org.jf.dexlib2.writer.builder;

import org.jf.dexlib2.base.reference.BaseStringReference;
import org.jf.dexlib2.writer.DexWriter;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BuilderReference

public class BuilderStringReference extends BaseStringReference
    implements BuilderReference
{

    BuilderStringReference(String string)
    {
        index = -1;
        this.string = string;
    }

    public String getString()
    {
        return string;
    }

    public int getIndex()
    {
        return index;
    }

    public void setIndex(int index)
    {
        this.index = index;
    }

    final String string;
    int index;
}

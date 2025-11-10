// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderFieldReference.java

package org.jf.dexlib2.writer.builder;

import org.jf.dexlib2.base.reference.BaseFieldReference;
import org.jf.dexlib2.writer.DexWriter;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BuilderReference, BuilderTypeReference, BuilderStringReference

public class BuilderFieldReference extends BaseFieldReference
    implements BuilderReference
{

    BuilderFieldReference(BuilderTypeReference definingClass, BuilderStringReference name, BuilderTypeReference fieldType)
    {
        index = -1;
        this.definingClass = definingClass;
        this.name = name;
        this.fieldType = fieldType;
    }

    public String getDefiningClass()
    {
        return definingClass.getType();
    }

    public String getName()
    {
        return name.getString();
    }

    public String getType()
    {
        return fieldType.getType();
    }

    public int getIndex()
    {
        return index;
    }

    public void setIndex(int index)
    {
        this.index = index;
    }

    final BuilderTypeReference definingClass;
    final BuilderStringReference name;
    final BuilderTypeReference fieldType;
    int index;
}

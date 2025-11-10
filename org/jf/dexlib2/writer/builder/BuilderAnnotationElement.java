// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderAnnotationElement.java

package org.jf.dexlib2.writer.builder;

import org.jf.dexlib2.base.BaseAnnotationElement;
import org.jf.dexlib2.iface.value.EncodedValue;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BuilderStringReference, BuilderEncodedValues

public class BuilderAnnotationElement extends BaseAnnotationElement
{

    public BuilderAnnotationElement(BuilderStringReference name, BuilderEncodedValues.BuilderEncodedValue value)
    {
        this.name = name;
        this.value = value;
    }

    public String getName()
    {
        return name.getString();
    }

    public EncodedValue getValue()
    {
        return value;
    }

    final BuilderStringReference name;
    final BuilderEncodedValues.BuilderEncodedValue value;
}

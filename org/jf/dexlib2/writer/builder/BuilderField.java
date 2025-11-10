// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderField.java

package org.jf.dexlib2.writer.builder;

import java.util.Set;
import org.jf.dexlib2.base.reference.BaseFieldReference;
import org.jf.dexlib2.iface.Field;
import org.jf.dexlib2.iface.value.EncodedValue;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BuilderFieldReference, BuilderTypeReference, BuilderStringReference, BuilderEncodedValues, 
//            BuilderAnnotationSet

public class BuilderField extends BaseFieldReference
    implements Field
{

    BuilderField(BuilderFieldReference fieldReference, int accessFlags, BuilderEncodedValues.BuilderEncodedValue initialValue, BuilderAnnotationSet annotations, Set hiddenApiRestrictions)
    {
        this.fieldReference = fieldReference;
        this.accessFlags = accessFlags;
        this.initialValue = initialValue;
        this.annotations = annotations;
        this.hiddenApiRestrictions = hiddenApiRestrictions;
    }

    public int getAccessFlags()
    {
        return accessFlags;
    }

    public BuilderEncodedValues.BuilderEncodedValue getInitialValue()
    {
        return initialValue;
    }

    public BuilderAnnotationSet getAnnotations()
    {
        return annotations;
    }

    public String getDefiningClass()
    {
        return fieldReference.definingClass.getType();
    }

    public String getName()
    {
        return fieldReference.name.getString();
    }

    public String getType()
    {
        return fieldReference.fieldType.getType();
    }

    public Set getHiddenApiRestrictions()
    {
        return hiddenApiRestrictions;
    }

    public volatile Set getAnnotations()
    {
        return getAnnotations();
    }

    public volatile EncodedValue getInitialValue()
    {
        return getInitialValue();
    }

    final BuilderFieldReference fieldReference;
    final int accessFlags;
    final BuilderEncodedValues.BuilderEncodedValue initialValue;
    final BuilderAnnotationSet annotations;
    Set hiddenApiRestrictions;
}

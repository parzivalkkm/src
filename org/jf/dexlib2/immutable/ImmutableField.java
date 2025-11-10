// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableField.java

package org.jf.dexlib2.immutable;

import com.google.common.collect.*;
import java.util.Collection;
import java.util.Set;
import org.jf.dexlib2.base.reference.BaseFieldReference;
import org.jf.dexlib2.iface.Field;
import org.jf.dexlib2.iface.value.EncodedValue;
import org.jf.dexlib2.immutable.value.ImmutableEncodedValue;
import org.jf.dexlib2.immutable.value.ImmutableEncodedValueFactory;
import org.jf.util.ImmutableConverter;
import org.jf.util.ImmutableUtils;

// Referenced classes of package org.jf.dexlib2.immutable:
//            ImmutableAnnotation

public class ImmutableField extends BaseFieldReference
    implements Field
{

    public ImmutableField(String definingClass, String name, String type, int accessFlags, EncodedValue initialValue, Collection annotations, Set hiddenApiRestrictions)
    {
        this.definingClass = definingClass;
        this.name = name;
        this.type = type;
        this.accessFlags = accessFlags;
        this.initialValue = ImmutableEncodedValueFactory.ofNullable(initialValue);
        this.annotations = ImmutableAnnotation.immutableSetOf(annotations);
        this.hiddenApiRestrictions = hiddenApiRestrictions != null ? ImmutableSet.copyOf(hiddenApiRestrictions) : ImmutableSet.of();
    }

    public ImmutableField(String definingClass, String name, String type, int accessFlags, ImmutableEncodedValue initialValue, ImmutableSet annotations, ImmutableSet hiddenApiRestrictions)
    {
        this.definingClass = definingClass;
        this.name = name;
        this.type = type;
        this.accessFlags = accessFlags;
        this.initialValue = initialValue;
        this.annotations = ImmutableUtils.nullToEmptySet(annotations);
        this.hiddenApiRestrictions = ImmutableUtils.nullToEmptySet(hiddenApiRestrictions);
    }

    public static ImmutableField of(Field field)
    {
        if(field instanceof ImmutableField)
            return (ImmutableField)field;
        else
            return new ImmutableField(field.getDefiningClass(), field.getName(), field.getType(), field.getAccessFlags(), field.getInitialValue(), field.getAnnotations(), field.getHiddenApiRestrictions());
    }

    public String getDefiningClass()
    {
        return definingClass;
    }

    public String getName()
    {
        return name;
    }

    public String getType()
    {
        return type;
    }

    public int getAccessFlags()
    {
        return accessFlags;
    }

    public EncodedValue getInitialValue()
    {
        return initialValue;
    }

    public ImmutableSet getAnnotations()
    {
        return annotations;
    }

    public Set getHiddenApiRestrictions()
    {
        return hiddenApiRestrictions;
    }

    public static ImmutableSortedSet immutableSetOf(Iterable list)
    {
        return CONVERTER.toSortedSet(Ordering.natural(), list);
    }

    public volatile Set getAnnotations()
    {
        return getAnnotations();
    }

    protected final String definingClass;
    protected final String name;
    protected final String type;
    protected final int accessFlags;
    protected final ImmutableEncodedValue initialValue;
    protected final ImmutableSet annotations;
    protected final ImmutableSet hiddenApiRestrictions;
    private static final ImmutableConverter CONVERTER = new ImmutableConverter() {

        protected boolean isImmutable(Field item)
        {
            return item instanceof ImmutableField;
        }

        protected ImmutableField makeImmutable(Field item)
        {
            return ImmutableField.of(item);
        }

        protected volatile Object makeImmutable(Object obj)
        {
            return makeImmutable((Field)obj);
        }

        protected volatile boolean isImmutable(Object obj)
        {
            return isImmutable((Field)obj);
        }

    }
;

}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableFieldReference.java

package org.jf.dexlib2.immutable.reference;

import org.jf.dexlib2.base.reference.BaseFieldReference;
import org.jf.dexlib2.iface.reference.FieldReference;

// Referenced classes of package org.jf.dexlib2.immutable.reference:
//            ImmutableReference

public class ImmutableFieldReference extends BaseFieldReference
    implements ImmutableReference
{

    public ImmutableFieldReference(String definingClass, String name, String type)
    {
        this.definingClass = definingClass;
        this.name = name;
        this.type = type;
    }

    public static ImmutableFieldReference of(FieldReference fieldReference)
    {
        if(fieldReference instanceof ImmutableFieldReference)
            return (ImmutableFieldReference)fieldReference;
        else
            return new ImmutableFieldReference(fieldReference.getDefiningClass(), fieldReference.getName(), fieldReference.getType());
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

    protected final String definingClass;
    protected final String name;
    protected final String type;
}

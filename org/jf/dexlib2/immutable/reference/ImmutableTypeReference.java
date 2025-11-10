// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableTypeReference.java

package org.jf.dexlib2.immutable.reference;

import com.google.common.collect.ImmutableList;
import java.util.List;
import org.jf.dexlib2.base.reference.BaseTypeReference;
import org.jf.dexlib2.iface.reference.TypeReference;
import org.jf.util.ImmutableConverter;

// Referenced classes of package org.jf.dexlib2.immutable.reference:
//            ImmutableReference

public class ImmutableTypeReference extends BaseTypeReference
    implements ImmutableReference
{

    public ImmutableTypeReference(String type)
    {
        this.type = type;
    }

    public static ImmutableTypeReference of(TypeReference typeReference)
    {
        if(typeReference instanceof ImmutableTypeReference)
            return (ImmutableTypeReference)typeReference;
        else
            return new ImmutableTypeReference(typeReference.getType());
    }

    public String getType()
    {
        return type;
    }

    public static ImmutableList immutableListOf(List list)
    {
        return CONVERTER.toList(list);
    }

    protected final String type;
    private static final ImmutableConverter CONVERTER = new ImmutableConverter() {

        protected boolean isImmutable(TypeReference item)
        {
            return item instanceof ImmutableTypeReference;
        }

        protected ImmutableTypeReference makeImmutable(TypeReference item)
        {
            return ImmutableTypeReference.of(item);
        }

        protected volatile Object makeImmutable(Object obj)
        {
            return makeImmutable((TypeReference)obj);
        }

        protected volatile boolean isImmutable(Object obj)
        {
            return isImmutable((TypeReference)obj);
        }

    }
;

}

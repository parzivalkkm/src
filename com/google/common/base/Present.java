// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Present.java

package com.google.common.base;

import java.util.Collections;
import java.util.Set;

// Referenced classes of package com.google.common.base:
//            Optional, Preconditions, Function, Supplier

final class Present extends Optional
{

    Present(Object reference)
    {
        this.reference = reference;
    }

    public boolean isPresent()
    {
        return true;
    }

    public Object get()
    {
        return reference;
    }

    public Object or(Object defaultValue)
    {
        Preconditions.checkNotNull(defaultValue, "use Optional.orNull() instead of Optional.or(null)");
        return reference;
    }

    public Optional or(Optional secondChoice)
    {
        Preconditions.checkNotNull(secondChoice);
        return this;
    }

    public Object or(Supplier supplier)
    {
        Preconditions.checkNotNull(supplier);
        return reference;
    }

    public Object orNull()
    {
        return reference;
    }

    public Set asSet()
    {
        return Collections.singleton(reference);
    }

    public Optional transform(Function function)
    {
        return new Present(Preconditions.checkNotNull(function.apply(reference), "the Function passed to Optional.transform() must not return null."));
    }

    public boolean equals(Object object)
    {
        if(object instanceof Present)
        {
            Present other = (Present)object;
            return reference.equals(other.reference);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return 0x598df91c + reference.hashCode();
    }

    public String toString()
    {
        return (new StringBuilder()).append("Optional.of(").append(reference).append(")").toString();
    }

    private final Object reference;
    private static final long serialVersionUID = 0L;
}

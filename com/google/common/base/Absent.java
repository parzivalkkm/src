// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Absent.java

package com.google.common.base;

import java.util.Collections;
import java.util.Set;

// Referenced classes of package com.google.common.base:
//            Optional, Preconditions, Supplier, Function

final class Absent extends Optional
{

    static Optional withType()
    {
        return INSTANCE;
    }

    private Absent()
    {
    }

    public boolean isPresent()
    {
        return false;
    }

    public Object get()
    {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    public Object or(Object defaultValue)
    {
        return Preconditions.checkNotNull(defaultValue, "use Optional.orNull() instead of Optional.or(null)");
    }

    public Optional or(Optional secondChoice)
    {
        return (Optional)Preconditions.checkNotNull(secondChoice);
    }

    public Object or(Supplier supplier)
    {
        return Preconditions.checkNotNull(supplier.get(), "use Optional.orNull() instead of a Supplier that returns null");
    }

    public Object orNull()
    {
        return null;
    }

    public Set asSet()
    {
        return Collections.emptySet();
    }

    public Optional transform(Function function)
    {
        Preconditions.checkNotNull(function);
        return Optional.absent();
    }

    public boolean equals(Object object)
    {
        return object == this;
    }

    public int hashCode()
    {
        return 0x79a31aac;
    }

    public String toString()
    {
        return "Optional.absent()";
    }

    private Object readResolve()
    {
        return INSTANCE;
    }

    static final Absent INSTANCE = new Absent();
    private static final long serialVersionUID = 0L;

}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Quick.java

package com.sun.xml.bind.v2.model.annotation;

import com.sun.xml.bind.v2.runtime.Location;
import java.lang.annotation.Annotation;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            Locatable

public abstract class Quick
    implements Annotation, Locatable, Location
{

    protected Quick(Locatable upstream)
    {
        this.upstream = upstream;
    }

    protected abstract Annotation getAnnotation();

    protected abstract Quick newInstance(Locatable locatable, Annotation annotation);

    public final Location getLocation()
    {
        return this;
    }

    public final Locatable getUpstream()
    {
        return upstream;
    }

    public final String toString()
    {
        return getAnnotation().toString();
    }

    private final Locatable upstream;
}

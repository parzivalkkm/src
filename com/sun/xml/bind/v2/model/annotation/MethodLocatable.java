// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodLocatable.java

package com.sun.xml.bind.v2.model.annotation;

import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.runtime.Location;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            Locatable

public class MethodLocatable
    implements Locatable
{

    public MethodLocatable(Locatable upstream, Object method, Navigator nav)
    {
        this.upstream = upstream;
        this.method = method;
        this.nav = nav;
    }

    public Locatable getUpstream()
    {
        return upstream;
    }

    public Location getLocation()
    {
        return nav.getMethodLocation(method);
    }

    private final Locatable upstream;
    private final Object method;
    private final Navigator nav;
}

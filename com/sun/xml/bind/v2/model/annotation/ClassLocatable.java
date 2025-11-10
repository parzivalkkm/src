// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassLocatable.java

package com.sun.xml.bind.v2.model.annotation;

import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.runtime.Location;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            Locatable

public class ClassLocatable
    implements Locatable
{

    public ClassLocatable(Locatable upstream, Object clazz, Navigator nav)
    {
        this.upstream = upstream;
        this.clazz = clazz;
        this.nav = nav;
    }

    public Locatable getUpstream()
    {
        return upstream;
    }

    public Location getLocation()
    {
        return nav.getClassLocation(clazz);
    }

    private final Locatable upstream;
    private final Object clazz;
    private final Navigator nav;
}

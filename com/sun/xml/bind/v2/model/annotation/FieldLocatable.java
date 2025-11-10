// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldLocatable.java

package com.sun.xml.bind.v2.model.annotation;

import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.runtime.Location;

// Referenced classes of package com.sun.xml.bind.v2.model.annotation:
//            Locatable

public class FieldLocatable
    implements Locatable
{

    public FieldLocatable(Locatable upstream, Object field, Navigator nav)
    {
        this.upstream = upstream;
        this.field = field;
        this.nav = nav;
    }

    public Locatable getUpstream()
    {
        return upstream;
    }

    public Location getLocation()
    {
        return nav.getFieldLocation(field);
    }

    private final Locatable upstream;
    private final Object field;
    private final Navigator nav;
}

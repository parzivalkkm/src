// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FrameworkMember.java

package org.junit.runners.model;

import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.List;

// Referenced classes of package org.junit.runners.model:
//            Annotatable

public abstract class FrameworkMember
    implements Annotatable
{

    public FrameworkMember()
    {
    }

    abstract boolean isShadowedBy(FrameworkMember frameworkmember);

    boolean isShadowedBy(List members)
    {
        for(Iterator i$ = members.iterator(); i$.hasNext();)
        {
            FrameworkMember each = (FrameworkMember)i$.next();
            if(isShadowedBy(each))
                return true;
        }

        return false;
    }

    protected abstract int getModifiers();

    public boolean isStatic()
    {
        return Modifier.isStatic(getModifiers());
    }

    public boolean isPublic()
    {
        return Modifier.isPublic(getModifiers());
    }

    public abstract String getName();

    public abstract Class getType();

    public abstract Class getDeclaringClass();
}

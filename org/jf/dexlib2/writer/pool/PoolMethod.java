// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PoolMethod.java

package org.jf.dexlib2.writer.pool;

import com.google.common.base.Function;
import java.util.List;
import java.util.Set;
import org.jf.dexlib2.base.reference.BaseMethodReference;
import org.jf.dexlib2.iface.Method;
import org.jf.dexlib2.iface.MethodImplementation;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            DexPool

class PoolMethod extends BaseMethodReference
    implements Method
{

    PoolMethod(Method method)
    {
        annotationSetRefListOffset = 0;
        codeItemOffset = 0;
        this.method = method;
    }

    public String getDefiningClass()
    {
        return method.getDefiningClass();
    }

    public String getName()
    {
        return method.getName();
    }

    public List getParameterTypes()
    {
        return method.getParameterTypes();
    }

    public List getParameters()
    {
        return method.getParameters();
    }

    public String getReturnType()
    {
        return method.getReturnType();
    }

    public int getAccessFlags()
    {
        return method.getAccessFlags();
    }

    public Set getAnnotations()
    {
        return method.getAnnotations();
    }

    public Set getHiddenApiRestrictions()
    {
        return method.getHiddenApiRestrictions();
    }

    public MethodImplementation getImplementation()
    {
        return method.getImplementation();
    }

    private final Method method;
    protected int annotationSetRefListOffset;
    protected int codeItemOffset;
    public static final Function TRANSFORM = new Function() {

        public PoolMethod apply(Method method)
        {
            return new PoolMethod(method);
        }

        public volatile Object apply(Object obj)
        {
            return apply((Method)obj);
        }

    }
;

}

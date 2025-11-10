// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootMethodRef.java

package soot;

import java.util.List;
import soot.util.NumberedString;

// Referenced classes of package soot:
//            SootMethodInterface, VoidType, SootClass, Type, 
//            SootMethod

public interface SootMethodRef
    extends SootMethodInterface
{

    /**
     * @deprecated Method declaringClass is deprecated
     */

    public abstract SootClass declaringClass();

    /**
     * @deprecated Method name is deprecated
     */

    public abstract String name();

    /**
     * @deprecated Method parameterTypes is deprecated
     */

    public abstract List parameterTypes();

    /**
     * @deprecated Method returnType is deprecated
     */

    public abstract Type returnType();

    /**
     * @deprecated Method parameterType is deprecated
     */

    public abstract Type parameterType(int i);

    public boolean isConstructor()
    {
        return getReturnType() == VoidType.v() && "<init>".equals(getName());
    }

    public abstract NumberedString getSubSignature();

    public abstract SootMethod resolve();

    public abstract SootMethod tryResolve();
}

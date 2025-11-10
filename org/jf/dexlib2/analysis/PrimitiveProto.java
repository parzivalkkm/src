// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrimitiveProto.java

package org.jf.dexlib2.analysis;

import org.jf.dexlib2.iface.Method;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.iface.reference.MethodReference;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.analysis:
//            TypeProto, ClassPath

public class PrimitiveProto
    implements TypeProto
{

    public PrimitiveProto(ClassPath classPath, String type)
    {
        this.classPath = classPath;
        this.type = type;
    }

    public String toString()
    {
        return type;
    }

    public ClassPath getClassPath()
    {
        return classPath;
    }

    public String getType()
    {
        return type;
    }

    public boolean isInterface()
    {
        return false;
    }

    public boolean implementsInterface(String iface)
    {
        return false;
    }

    public String getSuperclass()
    {
        return null;
    }

    public TypeProto getCommonSuperclass(TypeProto other)
    {
        throw new ExceptionWithContext("Cannot call getCommonSuperclass on PrimitiveProto", new Object[0]);
    }

    public FieldReference getFieldByOffset(int fieldOffset)
    {
        return null;
    }

    public Method getMethodByVtableIndex(int vtableIndex)
    {
        return null;
    }

    public int findMethodIndexInVtable(MethodReference method)
    {
        return -1;
    }

    protected final ClassPath classPath;
    protected final String type;
}

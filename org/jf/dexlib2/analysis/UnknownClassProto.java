// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnknownClassProto.java

package org.jf.dexlib2.analysis;

import org.jf.dexlib2.iface.Method;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.iface.reference.MethodReference;

// Referenced classes of package org.jf.dexlib2.analysis:
//            ArrayProto, TypeProto, ClassPath

public class UnknownClassProto
    implements TypeProto
{

    public UnknownClassProto(ClassPath classPath)
    {
        this.classPath = classPath;
    }

    public String toString()
    {
        return "Ujava/lang/Object;";
    }

    public ClassPath getClassPath()
    {
        return classPath;
    }

    public String getSuperclass()
    {
        return null;
    }

    public boolean isInterface()
    {
        return false;
    }

    public boolean implementsInterface(String iface)
    {
        return false;
    }

    public TypeProto getCommonSuperclass(TypeProto other)
    {
        if(other.getType().equals("Ljava/lang/Object;"))
            return other;
        if(other instanceof ArrayProto)
            return classPath.getClass("Ljava/lang/Object;");
        else
            return this;
    }

    public String getType()
    {
        return "Ujava/lang/Object;";
    }

    public FieldReference getFieldByOffset(int fieldOffset)
    {
        return classPath.getClass("Ljava/lang/Object;").getFieldByOffset(fieldOffset);
    }

    public Method getMethodByVtableIndex(int vtableIndex)
    {
        return classPath.getClass("Ljava/lang/Object;").getMethodByVtableIndex(vtableIndex);
    }

    public int findMethodIndexInVtable(MethodReference method)
    {
        return classPath.getClass("Ljava/lang/Object;").findMethodIndexInVtable(method);
    }

    protected final ClassPath classPath;
}

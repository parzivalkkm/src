// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeProto.java

package org.jf.dexlib2.analysis;

import org.jf.dexlib2.iface.Method;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.iface.reference.MethodReference;

// Referenced classes of package org.jf.dexlib2.analysis:
//            ClassPath

public interface TypeProto
{

    public abstract ClassPath getClassPath();

    public abstract String getType();

    public abstract boolean isInterface();

    public abstract boolean implementsInterface(String s);

    public abstract String getSuperclass();

    public abstract TypeProto getCommonSuperclass(TypeProto typeproto);

    public abstract FieldReference getFieldByOffset(int i);

    public abstract Method getMethodByVtableIndex(int i);

    public abstract int findMethodIndexInVtable(MethodReference methodreference);
}

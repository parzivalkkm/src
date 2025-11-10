// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnalyzedMethodUtil.java

package org.jf.dexlib2.analysis;

import org.jf.dexlib2.AccessFlags;
import org.jf.dexlib2.analysis.util.TypeProtoUtils;
import org.jf.dexlib2.iface.Method;
import org.jf.dexlib2.util.MethodUtil;
import org.jf.dexlib2.util.TypeUtils;

// Referenced classes of package org.jf.dexlib2.analysis:
//            TypeProto, ClassPath

public class AnalyzedMethodUtil
{

    public AnalyzedMethodUtil()
    {
    }

    public static boolean canAccess(TypeProto type, Method virtualMethod, boolean checkPackagePrivate, boolean checkProtected, boolean checkClass)
    {
        if(checkPackagePrivate && MethodUtil.isPackagePrivate(virtualMethod))
        {
            String otherPackage = TypeUtils.getPackage(virtualMethod.getDefiningClass());
            String thisPackage = TypeUtils.getPackage(type.getType());
            if(!otherPackage.equals(thisPackage))
                return false;
        }
        if(checkProtected && (virtualMethod.getAccessFlags() & AccessFlags.PROTECTED.getValue()) != 0 && !TypeProtoUtils.extendsFrom(type, virtualMethod.getDefiningClass()))
            return false;
        if(checkClass)
        {
            ClassPath classPath = type.getClassPath();
            org.jf.dexlib2.iface.ClassDef methodClassDef = classPath.getClassDef(virtualMethod.getDefiningClass());
            if(!TypeUtils.canAccessClass(type.getType(), methodClassDef))
                return false;
        }
        return true;
    }
}

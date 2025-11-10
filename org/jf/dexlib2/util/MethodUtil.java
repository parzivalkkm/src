// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodUtil.java

package org.jf.dexlib2.util;

import com.google.common.base.Predicate;
import java.util.Collection;
import java.util.Iterator;
import org.jf.dexlib2.AccessFlags;
import org.jf.dexlib2.iface.Method;
import org.jf.dexlib2.iface.reference.MethodReference;
import org.jf.util.CharSequenceUtils;

public final class MethodUtil
{

    public static boolean isDirect(Method method)
    {
        return (method.getAccessFlags() & directMask) != 0;
    }

    public static boolean isStatic(Method method)
    {
        return AccessFlags.STATIC.isSet(method.getAccessFlags());
    }

    public static boolean isConstructor(MethodReference methodReference)
    {
        return methodReference.getName().equals("<init>");
    }

    public static boolean isPackagePrivate(Method method)
    {
        return (method.getAccessFlags() & (AccessFlags.PRIVATE.getValue() | AccessFlags.PROTECTED.getValue() | AccessFlags.PUBLIC.getValue())) == 0;
    }

    public static int getParameterRegisterCount(Method method)
    {
        return getParameterRegisterCount(((MethodReference) (method)), isStatic(method));
    }

    public static int getParameterRegisterCount(MethodReference methodRef, boolean isStatic)
    {
        return getParameterRegisterCount(((Collection) (methodRef.getParameterTypes())), isStatic);
    }

    public static int getParameterRegisterCount(Collection parameterTypes, boolean isStatic)
    {
        int regCount = 0;
        for(Iterator iterator = parameterTypes.iterator(); iterator.hasNext();)
        {
            CharSequence paramType = (CharSequence)iterator.next();
            int firstChar = paramType.charAt(0);
            if(firstChar == 74 || firstChar == 68)
                regCount += 2;
            else
                regCount++;
        }

        if(!isStatic)
            regCount++;
        return regCount;
    }

    private static char getShortyType(CharSequence type)
    {
        if(type.length() > 1)
            return 'L';
        else
            return type.charAt(0);
    }

    public static String getShorty(Collection params, String returnType)
    {
        StringBuilder sb = new StringBuilder(params.size() + 1);
        sb.append(getShortyType(returnType));
        CharSequence typeRef;
        for(Iterator iterator = params.iterator(); iterator.hasNext(); sb.append(getShortyType(typeRef)))
            typeRef = (CharSequence)iterator.next();

        return sb.toString();
    }

    public static boolean methodSignaturesMatch(MethodReference a, MethodReference b)
    {
        return a.getName().equals(b.getName()) && a.getReturnType().equals(b.getReturnType()) && CharSequenceUtils.listEquals(a.getParameterTypes(), b.getParameterTypes());
    }

    private MethodUtil()
    {
    }

    private static int directMask;
    public static Predicate METHOD_IS_DIRECT = new Predicate() {

        public boolean apply(Method input)
        {
            return input != null && MethodUtil.isDirect(input);
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Method)obj);
        }

    }
;
    public static Predicate METHOD_IS_VIRTUAL = new Predicate() {

        public boolean apply(Method input)
        {
            return input != null && !MethodUtil.isDirect(input);
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Method)obj);
        }

    }
;

    static 
    {
        directMask = AccessFlags.STATIC.getValue() | AccessFlags.PRIVATE.getValue() | AccessFlags.CONSTRUCTOR.getValue();
    }
}

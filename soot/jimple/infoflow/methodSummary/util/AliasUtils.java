// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AliasUtils.java

package soot.jimple.infoflow.methodSummary.util;

import soot.*;
import soot.jimple.infoflow.data.AccessPath;

public class AliasUtils
{

    public AliasUtils()
    {
    }

    public static boolean canAccessPathHaveAliases(AccessPath ap)
    {
        Type lastType = ap.getLastFieldType();
        return (lastType instanceof RefType) && !((RefType)lastType).getSootClass().getName().equals("java.lang.String");
    }
}

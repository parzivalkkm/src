// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RemoveFullyQualifiedName.java

package soot.dava.toolkits.base.renamer;

import java.util.Iterator;
import soot.ArrayType;
import soot.Type;
import soot.util.IterableSet;

public class RemoveFullyQualifiedName
{

    public RemoveFullyQualifiedName()
    {
    }

    public static boolean containsMultiple(Iterator it, String qualifiedName, Type t)
    {
        if(t != null && (t instanceof ArrayType) && qualifiedName.indexOf('[') >= 0)
            qualifiedName = qualifiedName.substring(0, qualifiedName.indexOf('['));
        String className = getClassName(qualifiedName);
        int count = 0;
        do
        {
            if(!it.hasNext())
                break;
            String tempName = getClassName((String)it.next());
            if(tempName.equals(className))
                count++;
        } while(true);
        return count > 1;
    }

    public static String getClassName(String qualifiedName)
    {
        if(qualifiedName.lastIndexOf('.') > -1)
            return qualifiedName.substring(qualifiedName.lastIndexOf('.') + 1);
        else
            return qualifiedName;
    }

    public static String getReducedName(IterableSet importList, String qualifiedName, Type t)
    {
        if(!containsMultiple(importList.iterator(), qualifiedName, t))
            return getClassName(qualifiedName);
        else
            return qualifiedName;
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IInitialResolver.java

package soot.javaToJimple;

import java.util.*;
import soot.SootClass;

public interface IInitialResolver
{
    public static class Dependencies
    {

        public final Set typesToHierarchy;
        public final Set typesToSignature;

        public Dependencies()
        {
            typesToHierarchy = new HashSet();
            typesToSignature = new HashSet();
        }

        public Dependencies(Set typesToHierarchy, Set typesToSignature)
        {
            this.typesToHierarchy = ((Set) (typesToHierarchy != null ? typesToHierarchy : ((Set) (new HashSet()))));
            this.typesToSignature = ((Set) (typesToSignature != null ? typesToSignature : ((Set) (new HashSet()))));
        }
    }


    public abstract void formAst(String s, List list, String s1);

    public abstract Dependencies resolveFromJavaFile(SootClass sootclass);
}

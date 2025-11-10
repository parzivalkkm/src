// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PolymorphicMethodRef.java

package soot;

import java.util.*;
import soot.tagkit.AnnotationTag;
import soot.tagkit.Tag;
import soot.tagkit.VisibilityAnnotationTag;

// Referenced classes of package soot:
//            SootMethodRefImpl, SootMethod, SootClass, Type

public class PolymorphicMethodRef extends SootMethodRefImpl
{

    public static boolean handlesClass(SootClass declaringClass)
    {
        return handlesClass(declaringClass.getName());
    }

    public static boolean handlesClass(String declaringClassName)
    {
        return "java.lang.invoke.MethodHandle".equals(declaringClassName) || "java.lang.invoke.VarHandle".equals(declaringClassName);
    }

    public PolymorphicMethodRef(SootClass declaringClass, String name, List parameterTypes, Type returnType, boolean isStatic)
    {
        super(declaringClass, name, parameterTypes, returnType, isStatic);
    }

    public SootMethod resolve()
    {
        SootMethod method = getDeclaringClass().getMethodUnsafe(getName(), getParameterTypes(), getReturnType());
        if(method != null)
            return method;
        Iterator iterator = getDeclaringClass().getMethods().iterator();
        SootMethod candidateMethod;
label0:
        do
            if(iterator.hasNext())
            {
                candidateMethod = (SootMethod)iterator.next();
                if(!candidateMethod.getName().equals(getName()))
                    continue;
                Tag annotationsTag = candidateMethod.getTag("VisibilityAnnotationTag");
                if(annotationsTag == null)
                    continue;
                Iterator iterator1 = ((VisibilityAnnotationTag)annotationsTag).getAnnotations().iterator();
                AnnotationTag annotation;
                do
                {
                    if(!iterator1.hasNext())
                        continue label0;
                    annotation = (AnnotationTag)iterator1.next();
                } while(!"Ljava/lang/invoke/MethodHandle$PolymorphicSignature;".equals(annotation.getType()));
                break;
            } else
            {
                return super.resolve();
            }
        while(true);
        return addPolyMorphicMethod(candidateMethod);
    }

    private SootMethod addPolyMorphicMethod(SootMethod originalPolyMorphicMethod)
    {
        SootMethod newMethod = new SootMethod(getName(), getParameterTypes(), getReturnType(), originalPolyMorphicMethod.modifiers);
        getDeclaringClass().addMethod(newMethod);
        return newMethod;
    }

    public static final String METHODHANDLE_SIGNATURE = "java.lang.invoke.MethodHandle";
    public static final String VARHANDLE_SIGNATURE = "java.lang.invoke.VarHandle";
    public static final String POLYMORPHIC_SIGNATURE = "java/lang/invoke/MethodHandle$PolymorphicSignature";
}

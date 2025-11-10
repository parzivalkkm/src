// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DotnetFakeLdFtnType.java

package soot.dotnet.types;

import java.util.ArrayList;
import java.util.Set;
import soot.*;
import soot.javaToJimple.IInitialResolver;
import soot.jimple.Jimple;

// Referenced classes of package soot.dotnet.types:
//            DotnetBasicTypes, DotnetTypeFactory

public class DotnetFakeLdFtnType
{

    public DotnetFakeLdFtnType()
    {
    }

    public static soot.javaToJimple.IInitialResolver.Dependencies resolve(SootClass sootClass)
    {
        soot.javaToJimple.IInitialResolver.Dependencies deps = new soot.javaToJimple.IInitialResolver.Dependencies();
        SootClass superClass = SootResolver.v().makeClassRef("System.Object");
        deps.typesToHierarchy.add(superClass.getType());
        sootClass.setSuperclass(superClass);
        int classModifier = 0;
        classModifier |= 1;
        classModifier |= 8;
        sootClass.setModifiers(classModifier);
        int modifier = 0;
        modifier |= 1;
        modifier |= 8;
        modifier |= 0x100;
        soot.SootMethod m = Scene.v().makeSootMethod("FakeLdFtn", new ArrayList(), DotnetTypeFactory.toSootType("System.IntPtr"), modifier);
        sootClass.addMethod(m);
        return deps;
    }

    public static Value makeMethod()
    {
        SootClass clazz = Scene.v().getSootClass("Fake.LdFtn");
        java.util.List argsVariables = new ArrayList();
        java.util.List methodParams = new ArrayList();
        soot.SootMethodRef methodRef = Scene.v().makeMethodRef(clazz, "FakeLdFtn", methodParams, DotnetTypeFactory.toSootType("System.IntPtr"), true);
        return Jimple.v().newStaticInvokeExpr(methodRef, argsVariables);
    }

    private static final String FAKE_LDFTN_METHOD_NAME = "FakeLdFtn";
}

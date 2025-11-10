// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JavaUtilJarJarFileNative.java

package soot.jimple.toolkits.pointer.nativemethods;

import soot.SootMethod;
import soot.jimple.toolkits.pointer.representations.Environment;
import soot.jimple.toolkits.pointer.representations.ReferenceVariable;
import soot.jimple.toolkits.pointer.util.NativeHelper;

// Referenced classes of package soot.jimple.toolkits.pointer.nativemethods:
//            NativeMethodClass

public class JavaUtilJarJarFileNative extends NativeMethodClass
{

    public JavaUtilJarJarFileNative(NativeHelper helper)
    {
        super(helper);
    }

    public void simulateMethod(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        String subSignature = method.getSubSignature();
        if(subSignature.equals("java.lang.String[] getMetaInfoEntryNames()"))
        {
            java_util_jar_JarFile_getMetaInfoEntryNames(method, thisVar, returnVar, params);
            return;
        } else
        {
            defaultMethod(method, thisVar, returnVar, params);
            return;
        }
    }

    public void java_util_jar_JarFile_getMetaInfoEntryNames(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        helper.assignObjectTo(returnVar, Environment.v().getStringObject());
    }
}

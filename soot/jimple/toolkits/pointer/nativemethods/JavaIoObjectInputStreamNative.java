// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JavaIoObjectInputStreamNative.java

package soot.jimple.toolkits.pointer.nativemethods;

import soot.SootMethod;
import soot.jimple.toolkits.pointer.representations.Environment;
import soot.jimple.toolkits.pointer.representations.ReferenceVariable;
import soot.jimple.toolkits.pointer.util.NativeHelper;

// Referenced classes of package soot.jimple.toolkits.pointer.nativemethods:
//            NativeMethodClass, NativeMethodNotSupportedException

public class JavaIoObjectInputStreamNative extends NativeMethodClass
{

    public JavaIoObjectInputStreamNative(NativeHelper helper)
    {
        super(helper);
    }

    public void simulateMethod(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        String subSignature = method.getSubSignature();
        if(subSignature.equals("java.lang.ClassLoader latestUserDefinedLoader()"))
        {
            java_io_ObjectInputStream_latestUserDefinedLoader(method, thisVar, returnVar, params);
            return;
        }
        if(subSignature.equals("java.lang.Object allocateNewObject(java.lang.Class,java.lang.Class)"))
        {
            java_io_ObjectInputStream_allocateNewObject(method, thisVar, returnVar, params);
            return;
        }
        if(subSignature.equals("java.lang.Object allocateNewArray(java.lang.Class,int)"))
        {
            java_io_ObjectInputStream_allocateNewArray(method, thisVar, returnVar, params);
            return;
        } else
        {
            defaultMethod(method, thisVar, returnVar, params);
            return;
        }
    }

    public void java_io_ObjectInputStream_latestUserDefinedLoader(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        helper.assignObjectTo(returnVar, Environment.v().getClassLoaderObject());
    }

    public void java_io_ObjectInputStream_allocateNewObject(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        throw new NativeMethodNotSupportedException(method);
    }

    public void java_io_ObjectInputStream_allocateNewArray(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        throw new NativeMethodNotSupportedException(method);
    }
}

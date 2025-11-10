// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JavaSecurityAccessControllerNative.java

package soot.jimple.toolkits.pointer.nativemethods;

import soot.SootMethod;
import soot.jimple.toolkits.pointer.representations.Environment;
import soot.jimple.toolkits.pointer.representations.ReferenceVariable;
import soot.jimple.toolkits.pointer.util.NativeHelper;

// Referenced classes of package soot.jimple.toolkits.pointer.nativemethods:
//            NativeMethodClass

public class JavaSecurityAccessControllerNative extends NativeMethodClass
{

    public JavaSecurityAccessControllerNative(NativeHelper helper)
    {
        super(helper);
    }

    public void simulateMethod(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        String subSignature = method.getSubSignature();
        if(subSignature.equals("java.lang.Object doPrivileged(java.security.PrivilegedAction)"))
        {
            java_security_AccessController_doPrivileged(method, thisVar, returnVar, params);
            return;
        }
        if(subSignature.equals("java.lang.Object doPrivileged(java.security.PrivilegedExceptionAction)"))
        {
            java_security_AccessController_doPrivileged(method, thisVar, returnVar, params);
            return;
        }
        if(subSignature.equals("java.lang.Object doPrivileged(java.security.PrivilegedAction,java.security.AccessControlContext)"))
        {
            java_security_AccessController_doPrivileged(method, thisVar, returnVar, params);
            return;
        }
        if(subSignature.equals("java.lang.Object doPrivileged(java.security.PrivilegedExceptionAction,java.security.AccessControlContext)"))
        {
            java_security_AccessController_doPrivileged(method, thisVar, returnVar, params);
            return;
        }
        if(subSignature.equals("java.security.AccessControlContext getStackAccessControlContext()"))
        {
            java_security_AccessController_getStackAccessControlContext(method, thisVar, returnVar, params);
            return;
        }
        if(subSignature.equals("java.security.AccessControlContext getInheritedAccessControlContext()"))
        {
            java_security_AccessController_getInheritedAccessControlContext(method, thisVar, returnVar, params);
            return;
        } else
        {
            defaultMethod(method, thisVar, returnVar, params);
            return;
        }
    }

    public void java_security_AccessController_doPrivileged(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        helper.throwException(Environment.v().getPrivilegedActionExceptionObject());
    }

    public void java_security_AccessController_getStackAccessControlContext(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        helper.assignObjectTo(returnVar, Environment.v().getAccessControlContext());
    }

    public void java_security_AccessController_getInheritedAccessControlContext(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        helper.assignObjectTo(returnVar, Environment.v().getAccessControlContext());
    }
}

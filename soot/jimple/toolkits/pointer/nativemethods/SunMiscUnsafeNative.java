// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SunMiscUnsafeNative.java

package soot.jimple.toolkits.pointer.nativemethods;

import soot.SootMethod;
import soot.jimple.toolkits.pointer.representations.ReferenceVariable;
import soot.jimple.toolkits.pointer.util.NativeHelper;

// Referenced classes of package soot.jimple.toolkits.pointer.nativemethods:
//            NativeMethodClass

public class SunMiscUnsafeNative extends NativeMethodClass
{

    public SunMiscUnsafeNative(NativeHelper helper)
    {
        super(helper);
    }

    public void simulateMethod(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        String subSignature = method.getSubSignature();
        if(subSignature.equals("java.lang.Object allocateInstance(java.lang.Class)"))
        {
            sun_misc_Unsafe_allocateInstance(method, thisVar, returnVar, params);
            return;
        } else
        {
            defaultMethod(method, thisVar, returnVar, params);
            return;
        }
    }

    public void sun_misc_Unsafe_allocateInstance(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        ReferenceVariable instanceVar = helper.newInstanceOf(thisVar);
        helper.assign(returnVar, instanceVar);
    }
}

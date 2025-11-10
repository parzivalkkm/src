// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JavaLangSystemNative.java

package soot.jimple.toolkits.pointer.nativemethods;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.SootMethod;
import soot.jimple.toolkits.pointer.representations.Environment;
import soot.jimple.toolkits.pointer.representations.ReferenceVariable;
import soot.jimple.toolkits.pointer.util.NativeHelper;

// Referenced classes of package soot.jimple.toolkits.pointer.nativemethods:
//            NativeMethodClass

public class JavaLangSystemNative extends NativeMethodClass
{

    public JavaLangSystemNative(NativeHelper helper)
    {
        super(helper);
    }

    public void simulateMethod(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        String subSignature = method.getSubSignature();
        if(subSignature.equals("void arraycopy(java.lang.Object,int,java.lang.Object,int,int)"))
        {
            java_lang_System_arraycopy(method, thisVar, returnVar, params);
            return;
        }
        if(subSignature.equals("void setIn0(java.io.InputStream)"))
        {
            java_lang_System_setIn0(method, thisVar, returnVar, params);
            return;
        }
        if(subSignature.equals("void setOut0(java.io.PrintStream)"))
        {
            java_lang_System_setOut0(method, thisVar, returnVar, params);
            return;
        }
        if(subSignature.equals("void setErr0(java.io.PrintStream)"))
        {
            java_lang_System_setErr0(method, thisVar, returnVar, params);
            return;
        }
        if(subSignature.equals("java.util.Properties initProperties(java.util.Properties)"))
        {
            java_lang_System_initProperties(method, thisVar, returnVar, params);
            return;
        }
        if(subSignature.equals("java.lang.String mapLibraryName(java.lang.String)"))
        {
            java_lang_System_mapLibraryName(method, thisVar, returnVar, params);
            return;
        }
        if(subSignature.equals("java.lang.Class getCallerClass()"))
        {
            java_lang_System_getCallerClass(method, thisVar, returnVar, params);
            return;
        } else
        {
            defaultMethod(method, thisVar, returnVar, params);
            return;
        }
    }

    public void java_lang_System_arraycopy(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        ReferenceVariable srcElm = helper.arrayElementOf(params[0]);
        ReferenceVariable dstElm = helper.arrayElementOf(params[2]);
        ReferenceVariable tmpVar = helper.tempLocalVariable(method);
        helper.assign(tmpVar, srcElm);
        helper.assign(dstElm, tmpVar);
    }

    public void java_lang_System_setIn0(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        ReferenceVariable sysIn = helper.staticField("java.lang.System", "in");
        helper.assign(sysIn, params[0]);
    }

    public void java_lang_System_setOut0(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        ReferenceVariable sysOut = helper.staticField("java.lang.System", "out");
        helper.assign(sysOut, params[0]);
    }

    public void java_lang_System_setErr0(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        ReferenceVariable sysErr = helper.staticField("java.lang.System", "err");
        helper.assign(sysErr, params[0]);
    }

    public void java_lang_System_initProperties(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        ReferenceVariable sysProps = helper.staticField("java.lang.System", "props");
        helper.assign(returnVar, sysProps);
        helper.assign(sysProps, params[0]);
    }

    public void java_lang_System_mapLibraryName(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        helper.assignObjectTo(returnVar, Environment.v().getStringObject());
    }

    public void java_lang_System_getCallerClass(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        helper.assignObjectTo(returnVar, Environment.v().getClassObject());
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/pointer/nativemethods/JavaLangSystemNative);

}

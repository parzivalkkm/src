// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NativeMethodClass.java

package soot.jimple.toolkits.pointer.nativemethods;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.SootMethod;
import soot.jimple.toolkits.pointer.representations.ReferenceVariable;
import soot.jimple.toolkits.pointer.util.NativeHelper;

public abstract class NativeMethodClass
{

    public NativeMethodClass(NativeHelper helper)
    {
        this.helper = helper;
    }

    public static void defaultMethod(SootMethod sootmethod, ReferenceVariable referencevariable, ReferenceVariable referencevariable1, ReferenceVariable areferencevariable[])
    {
    }

    public abstract void simulateMethod(SootMethod sootmethod, ReferenceVariable referencevariable, ReferenceVariable referencevariable1, ReferenceVariable areferencevariable[]);

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/pointer/nativemethods/NativeMethodClass);
    private static final boolean DEBUG = false;
    protected NativeHelper helper;

}

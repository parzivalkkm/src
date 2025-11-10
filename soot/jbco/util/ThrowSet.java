// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThrowSet.java

package soot.jbco.util;

import soot.*;

// Referenced classes of package soot.jbco.util:
//            Rand

public class ThrowSet
{

    public ThrowSet()
    {
    }

    public static SootClass getRandomThrowable()
    {
        if(throwable == null)
            initThrowables();
        return throwable[Rand.getInt(throwable.length)];
    }

    private static void initThrowables()
    {
        Scene sc = Scene.v();
        throwable = new SootClass[10];
        throwable[0] = sc.getRefType("java.lang.RuntimeException").getSootClass();
        throwable[1] = sc.getRefType("java.lang.ArithmeticException").getSootClass();
        throwable[2] = sc.getRefType("java.lang.ArrayStoreException").getSootClass();
        throwable[3] = sc.getRefType("java.lang.ClassCastException").getSootClass();
        throwable[4] = sc.getRefType("java.lang.IllegalMonitorStateException").getSootClass();
        throwable[5] = sc.getRefType("java.lang.IndexOutOfBoundsException").getSootClass();
        throwable[6] = sc.getRefType("java.lang.ArrayIndexOutOfBoundsException").getSootClass();
        throwable[7] = sc.getRefType("java.lang.NegativeArraySizeException").getSootClass();
        throwable[8] = sc.getRefType("java.lang.NullPointerException").getSootClass();
        throwable[9] = sc.getRefType("java.lang.Throwable").getSootClass();
    }

    private static SootClass throwable[] = null;

}

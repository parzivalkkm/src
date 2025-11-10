// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlutterUtil.java

package org.flowdroid;

import java.util.Collection;
import java.util.Map;
import soot.SootMethod;

public class FlutterUtil
{

    public FlutterUtil()
    {
    }

    protected static Map flutterModules;
    protected static Collection flutterMethods;
    public static Boolean isFlutterModulesDetected = Boolean.valueOf(false);
    public static SootMethod flutterEntryMethod;

}

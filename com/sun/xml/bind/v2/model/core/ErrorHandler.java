// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ErrorHandler.java

package com.sun.xml.bind.v2.model.core;

import com.sun.xml.bind.v2.runtime.IllegalAnnotationException;

public interface ErrorHandler
{

    public abstract void error(IllegalAnnotationException illegalannotationexception);
}

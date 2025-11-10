// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ErrorListener.java

package com.sun.xml.bind.api;

import org.xml.sax.ErrorHandler;
import org.xml.sax.SAXParseException;

public interface ErrorListener
    extends ErrorHandler
{

    public abstract void error(SAXParseException saxparseexception);

    public abstract void fatalError(SAXParseException saxparseexception);

    public abstract void warning(SAXParseException saxparseexception);

    public abstract void info(SAXParseException saxparseexception);
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InlineMe.java

package com.google.protobuf;

import java.lang.annotation.Annotation;

interface InlineMe
    extends Annotation
{

    public abstract String replacement();

    public abstract String[] imports();

    public abstract String[] staticImports();
}

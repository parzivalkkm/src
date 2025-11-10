// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASMifierSupport.java

package org.objectweb.asm.util;

import java.util.Map;

public interface ASMifierSupport
{

    public abstract void asmify(StringBuilder stringbuilder, String s, Map map);
}

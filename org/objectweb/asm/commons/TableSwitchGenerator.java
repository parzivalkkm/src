// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TableSwitchGenerator.java

package org.objectweb.asm.commons;

import org.objectweb.asm.Label;

public interface TableSwitchGenerator
{

    public abstract void generateCase(int i, Label label);

    public abstract void generateDefault();
}

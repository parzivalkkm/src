// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LayoutControl.java

package soot.jimple.infoflow.resources.controls;

import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkDefinition;

public abstract class LayoutControl
{

    public LayoutControl()
    {
    }

    public boolean isSensitive()
    {
        return false;
    }

    public abstract ISourceSinkDefinition getSourceDefinition();
}

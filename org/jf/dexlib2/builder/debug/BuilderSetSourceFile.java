// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderSetSourceFile.java

package org.jf.dexlib2.builder.debug;

import org.jf.dexlib2.DebugItemType;
import org.jf.dexlib2.builder.BuilderDebugItem;
import org.jf.dexlib2.iface.debug.SetSourceFile;
import org.jf.dexlib2.iface.reference.StringReference;

public class BuilderSetSourceFile extends BuilderDebugItem
    implements SetSourceFile
{

    public BuilderSetSourceFile(StringReference sourceFile)
    {
        this.sourceFile = sourceFile;
    }

    public int getDebugItemType()
    {
        return 9;
    }

    public String getSourceFile()
    {
        return sourceFile != null ? sourceFile.getString() : null;
    }

    public StringReference getSourceFileReference()
    {
        return sourceFile;
    }

    private final StringReference sourceFile;
}

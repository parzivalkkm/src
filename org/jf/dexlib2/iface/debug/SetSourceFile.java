// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SetSourceFile.java

package org.jf.dexlib2.iface.debug;

import org.jf.dexlib2.iface.reference.StringReference;

// Referenced classes of package org.jf.dexlib2.iface.debug:
//            DebugItem

public interface SetSourceFile
    extends DebugItem
{

    public abstract String getSourceFile();

    public abstract StringReference getSourceFileReference();
}

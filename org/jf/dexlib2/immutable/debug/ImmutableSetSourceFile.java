// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableSetSourceFile.java

package org.jf.dexlib2.immutable.debug;

import org.jf.dexlib2.DebugItemType;
import org.jf.dexlib2.base.reference.BaseStringReference;
import org.jf.dexlib2.iface.debug.SetSourceFile;
import org.jf.dexlib2.iface.reference.StringReference;

// Referenced classes of package org.jf.dexlib2.immutable.debug:
//            ImmutableDebugItem

public class ImmutableSetSourceFile extends ImmutableDebugItem
    implements SetSourceFile
{

    public ImmutableSetSourceFile(int codeAddress, String sourceFile)
    {
        super(codeAddress);
        this.sourceFile = sourceFile;
    }

    public static ImmutableSetSourceFile of(SetSourceFile setSourceFile)
    {
        if(setSourceFile instanceof ImmutableSetSourceFile)
            return (ImmutableSetSourceFile)setSourceFile;
        else
            return new ImmutableSetSourceFile(setSourceFile.getCodeAddress(), setSourceFile.getSourceFile());
    }

    public String getSourceFile()
    {
        return sourceFile;
    }

    public StringReference getSourceFileReference()
    {
        return sourceFile != null ? new BaseStringReference() {

            public String getString()
            {
                return sourceFile;
            }

            final ImmutableSetSourceFile this$0;

            
            {
                this.this$0 = ImmutableSetSourceFile.this;
                super();
            }
        }
 : null;
    }

    public int getDebugItemType()
    {
        return 9;
    }

    protected final String sourceFile;
}

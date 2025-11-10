// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CanExecuteFileFilter.java

package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;

// Referenced classes of package org.apache.commons.io.filefilter:
//            AbstractFileFilter, NotFileFilter, IOFileFilter

public class CanExecuteFileFilter extends AbstractFileFilter
    implements Serializable
{

    protected CanExecuteFileFilter()
    {
    }

    public boolean accept(File file)
    {
        return file.canExecute();
    }

    private static final long serialVersionUID = 0x2c214a929094a84dL;
    public static final IOFileFilter CAN_EXECUTE;
    public static final IOFileFilter CANNOT_EXECUTE;

    static 
    {
        CAN_EXECUTE = new CanExecuteFileFilter();
        CANNOT_EXECUTE = new NotFileFilter(CAN_EXECUTE);
    }
}

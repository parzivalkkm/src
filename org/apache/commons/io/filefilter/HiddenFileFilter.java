// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HiddenFileFilter.java

package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;

// Referenced classes of package org.apache.commons.io.filefilter:
//            AbstractFileFilter, NotFileFilter, IOFileFilter

public class HiddenFileFilter extends AbstractFileFilter
    implements Serializable
{

    protected HiddenFileFilter()
    {
    }

    public boolean accept(File file)
    {
        return file.isHidden();
    }

    private static final long serialVersionUID = 0x7bf0b9c4d4ed8916L;
    public static final IOFileFilter HIDDEN;
    public static final IOFileFilter VISIBLE;

    static 
    {
        HIDDEN = new HiddenFileFilter();
        VISIBLE = new NotFileFilter(HIDDEN);
    }
}

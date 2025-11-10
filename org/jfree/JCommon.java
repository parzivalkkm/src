// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JCommon.java

package org.jfree;

import java.io.PrintStream;
import org.jfree.ui.about.ProjectInfo;

// Referenced classes of package org.jfree:
//            JCommonInfo

public final class JCommon
{

    private JCommon()
    {
    }

    public static void main(String args[])
    {
        System.out.println(INFO.toString());
    }

    public static final ProjectInfo INFO = JCommonInfo.getInstance();

}

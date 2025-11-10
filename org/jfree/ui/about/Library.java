// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Library.java

package org.jfree.ui.about;


// Referenced classes of package org.jfree.ui.about:
//            ProjectInfo

/**
 * @deprecated Class Library is deprecated
 */

public class Library extends org.jfree.base.Library
{

    public Library(String name, String version, String licence, String info)
    {
        super(name, version, licence, info);
    }

    public Library(ProjectInfo project)
    {
        this(project.getName(), project.getVersion(), project.getLicenceName(), project.getInfo());
    }
}

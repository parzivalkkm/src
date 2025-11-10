// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JCommonResources.java

package org.jfree.resources;

import java.util.ListResourceBundle;

public class JCommonResources extends ListResourceBundle
{

    public JCommonResources()
    {
    }

    public Object[][] getContents()
    {
        return CONTENTS;
    }

    private static final Object CONTENTS[][] = {
        {
            "project.name", "JCommon"
        }, {
            "project.version", "1.0.15"
        }, {
            "project.info", "http://www.jfree.org/jcommon/"
        }, {
            "project.copyright", "(C)opyright 2000-2008, by Object Refinery Limited and Contributors"
        }
    };

}

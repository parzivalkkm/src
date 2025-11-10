// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExtensionFileFilter.java

package org.jfree.ui;

import java.io.File;
import javax.swing.filechooser.FileFilter;

public class ExtensionFileFilter extends FileFilter
{

    public ExtensionFileFilter(String description, String extension)
    {
        this.description = description;
        this.extension = extension;
    }

    public boolean accept(File file)
    {
        if(file.isDirectory())
            return true;
        String name = file.getName().toLowerCase();
        return name.endsWith(extension);
    }

    public String getDescription()
    {
        return description;
    }

    private String description;
    private String extension;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileExistsPropertyDefiner.java

package ch.qos.logback.core.property;

import ch.qos.logback.core.PropertyDefinerBase;
import ch.qos.logback.core.util.OptionHelper;
import java.io.File;

public class FileExistsPropertyDefiner extends PropertyDefinerBase
{

    public FileExistsPropertyDefiner()
    {
    }

    public String getPath()
    {
        return path;
    }

    public void setPath(String path)
    {
        this.path = path;
    }

    public String getPropertyValue()
    {
        if(OptionHelper.isNullOrEmpty(path))
        {
            addError("The \"path\" property must be set.");
            return null;
        } else
        {
            File file = new File(path);
            return booleanAsStr(file.exists());
        }
    }

    String path;
}

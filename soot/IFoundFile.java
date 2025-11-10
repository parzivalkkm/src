// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IFoundFile.java

package soot;

import java.io.File;
import java.io.InputStream;
import java.util.zip.ZipFile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public interface IFoundFile
{

    /**
     * @deprecated Method getFilePath is deprecated
     */

    public abstract String getFilePath();

    public abstract boolean isZipFile();

    public abstract ZipFile getZipFile();

    public abstract File getFile();

    public abstract String getAbsolutePath();

    public abstract InputStream inputStream();

    public abstract void close();

    public void silentClose()
    {
        try
        {
            close();
        }
        catch(Exception e)
        {
            LoggerFactory.getLogger(getClass()).debug(e.getMessage(), e);
        }
    }
}

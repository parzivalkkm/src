// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractResourceParser.java

package soot.jimple.infoflow.android.resources;

import java.io.File;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot.jimple.infoflow.android.resources:
//            IResourceHandler

public abstract class AbstractResourceParser
{

    public AbstractResourceParser()
    {
    }

    protected void handleAndroidResourceFiles(String apk, Set fileNameFilter, IResourceHandler handler)
    {
        File apkF;
        apkF = new File(apk);
        if(!apkF.exists())
            throw new RuntimeException((new StringBuilder()).append("file '").append(apk).append("' does not exist!").toString());
        ZipFile archive;
        Throwable throwable;
        archive = new ZipFile(apkF);
        throwable = null;
        Enumeration entries = archive.entries();
_L2:
        String entryName;
        InputStream is;
        Throwable throwable3;
        if(!entries.hasMoreElements())
            break; /* Loop/switch isn't completed */
        ZipEntry entry = (ZipEntry)entries.nextElement();
        entryName = entry.getName();
        is = archive.getInputStream(entry);
        throwable3 = null;
        try
        {
            handler.handleResourceFile(entryName, fileNameFilter, is);
        }
        catch(Throwable throwable5)
        {
            throwable3 = throwable5;
            throw throwable5;
        }
        if(is != null)
            if(throwable3 != null)
                try
                {
                    is.close();
                }
                catch(Throwable throwable4)
                {
                    throwable3.addSuppressed(throwable4);
                }
            else
                is.close();
        if(true) goto _L2; else goto _L1
        Exception exception;
        exception;
        if(is != null)
            if(throwable3 != null)
                try
                {
                    is.close();
                }
                catch(Throwable throwable6)
                {
                    throwable3.addSuppressed(throwable6);
                }
            else
                is.close();
        throw exception;
_L1:
        if(archive != null)
            if(throwable != null)
                try
                {
                    archive.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                archive.close();
        break MISSING_BLOCK_LABEL_359;
        Throwable throwable2;
        throwable2;
        throwable = throwable2;
        throw throwable2;
        Exception exception1;
        exception1;
        if(archive != null)
            if(throwable != null)
                try
                {
                    archive.close();
                }
                catch(Throwable throwable7)
                {
                    throwable.addSuppressed(throwable7);
                }
            else
                archive.close();
        throw exception1;
        Exception e;
        e;
        logger.error((new StringBuilder()).append("Error when looking for XML resource files in apk ").append(apk).toString(), e);
        if(e instanceof RuntimeException)
            throw (RuntimeException)e;
        else
            throw new RuntimeException(e);
    }

    protected final Logger logger = LoggerFactory.getLogger(getClass());
}

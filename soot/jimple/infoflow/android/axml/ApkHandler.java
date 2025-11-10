// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ApkHandler.java

package soot.jimple.infoflow.android.axml;

import com.google.common.io.Files;
import java.io.*;
import java.util.*;
import java.util.zip.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ApkHandler
    implements AutoCloseable
{

    public ApkHandler(String path)
        throws ZipException, IOException
    {
        this(new File(path));
    }

    public ApkHandler(File apk)
        throws ZipException, IOException
    {
        logger = LoggerFactory.getLogger(getClass());
        this.apk = apk;
    }

    public String getAbsolutePath()
    {
        return apk.getAbsolutePath();
    }

    public String getPath()
    {
        return apk.getPath();
    }

    public String getFilename()
    {
        return apk.getName();
    }

    public InputStream getInputStream(String filename)
        throws IOException
    {
        InputStream is = null;
        if(zip == null)
            zip = new ZipFile(apk);
        Enumeration entries = zip.entries();
        do
        {
            if(!entries.hasMoreElements())
                break;
            ZipEntry entry = (ZipEntry)entries.nextElement();
            String entryName = entry.getName();
            if(!entryName.equals(filename))
                continue;
            is = zip.getInputStream(entry);
            break;
        } while(true);
        return is;
    }

    public void addFilesToApk(List files)
        throws IOException
    {
        addFilesToApk(files, ((Map) (new HashMap())));
    }

    public void addFilesToApk(List files, Map paths)
        throws IOException
    {
        File tempFile;
        byte buf[];
        if(zip != null)
        {
            zip.close();
            zip = null;
        }
        tempFile = files.iterator();
        do
        {
            if(!tempFile.hasNext())
                break;
            File file = (File)tempFile.next();
            if(!paths.containsKey(file.getPath()))
                paths.put(file.getPath(), file.getName());
        } while(true);
        tempFile = File.createTempFile(apk.getName(), null);
        tempFile.delete();
        boolean renameOk = apk.renameTo(tempFile);
        if(!renameOk)
            try
            {
                Files.move(apk, tempFile);
            }
            catch(IOException ex)
            {
                throw new IOException((new StringBuilder()).append("could not rename the file ").append(apk.getAbsolutePath()).append(" to ").append(tempFile.getAbsolutePath()).toString(), ex);
            }
        buf = new byte[1024];
        ZipInputStream zin;
        Throwable throwable;
        zin = new ZipInputStream(new FileInputStream(tempFile));
        throwable = null;
        ZipOutputStream out;
        Throwable throwable3;
        out = new ZipOutputStream(new FileOutputStream(apk));
        throwable3 = null;
        Iterator iterator1;
label0:
        do
        {
            ZipEntry entry;
            if((entry = zin.getNextEntry()) == null)
                break;
            for(Iterator iterator = paths.values().iterator(); iterator.hasNext();)
            {
                String path = (String)iterator.next();
                if(entry.getName().equals(path))
                    continue label0;
            }

            if(!entry.getName().startsWith("META-INF/") || !entry.getName().endsWith(".RSA") && !entry.getName().endsWith(".SF"))
            {
                ZipEntry ze = new ZipEntry(entry.getName());
                ze.setMethod(entry.getMethod());
                if(entry.getTime() != -1L)
                    ze.setTime(entry.getTime());
                if(entry.getSize() != -1L)
                    ze.setSize(entry.getSize());
                if(entry.getCrc() != -1L)
                    ze.setCrc(entry.getCrc());
                out.putNextEntry(ze);
                int len;
                while((len = zin.read(buf)) > 0) 
                    out.write(buf, 0, len);
                zin.closeEntry();
                out.closeEntry();
            }
        } while(true);
        iterator1 = files.iterator();
_L2:
        File file;
        InputStream in;
        Throwable throwable6;
        if(!iterator1.hasNext())
            break; /* Loop/switch isn't completed */
        file = (File)iterator1.next();
        in = new FileInputStream(file);
        throwable6 = null;
        try
        {
            out.putNextEntry(new ZipEntry((String)paths.get(file.getPath())));
            int len;
            while((len = in.read(buf)) > 0) 
                out.write(buf, 0, len);
            out.closeEntry();
        }
        catch(Throwable throwable8)
        {
            throwable6 = throwable8;
            throw throwable8;
        }
        if(in != null)
            if(throwable6 != null)
                try
                {
                    in.close();
                }
                catch(Throwable throwable7)
                {
                    throwable6.addSuppressed(throwable7);
                }
            else
                in.close();
        if(true) goto _L2; else goto _L1
        Exception exception;
        exception;
        if(in != null)
            if(throwable6 != null)
                try
                {
                    in.close();
                }
                catch(Throwable throwable9)
                {
                    throwable6.addSuppressed(throwable9);
                }
            else
                in.close();
        throw exception;
_L1:
        if(out != null)
            if(throwable3 != null)
                try
                {
                    out.close();
                }
                catch(Throwable throwable4)
                {
                    throwable3.addSuppressed(throwable4);
                }
            else
                out.close();
        break MISSING_BLOCK_LABEL_743;
        Throwable throwable5;
        throwable5;
        throwable3 = throwable5;
        throw throwable5;
        Exception exception1;
        exception1;
        if(out != null)
            if(throwable3 != null)
                try
                {
                    out.close();
                }
                catch(Throwable throwable10)
                {
                    throwable3.addSuppressed(throwable10);
                }
            else
                out.close();
        throw exception1;
        if(zin != null)
            if(throwable != null)
                try
                {
                    zin.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                zin.close();
        break MISSING_BLOCK_LABEL_830;
        Throwable throwable2;
        throwable2;
        throwable = throwable2;
        throw throwable2;
        Exception exception2;
        exception2;
        if(zin != null)
            if(throwable != null)
                try
                {
                    zin.close();
                }
                catch(Throwable throwable11)
                {
                    throwable.addSuppressed(throwable11);
                }
            else
                zin.close();
        throw exception2;
        if(tempFile != null && tempFile.exists())
            tempFile.delete();
        break MISSING_BLOCK_LABEL_870;
        Exception exception3;
        exception3;
        if(tempFile != null && tempFile.exists())
            tempFile.delete();
        throw exception3;
    }

    public void close()
    {
        if(zip != null)
        {
            try
            {
                zip.close();
            }
            catch(IOException e)
            {
                logger.error("Could not close apk file", e);
            }
            zip = null;
        }
    }

    private final Logger logger;
    protected File apk;
    protected ZipFile zip;
}

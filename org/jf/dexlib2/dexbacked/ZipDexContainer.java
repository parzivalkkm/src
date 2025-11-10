// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ZipDexContainer.java

package org.jf.dexlib2.dexbacked;

import com.google.common.collect.Lists;
import com.google.common.io.ByteStreams;
import java.io.*;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.iface.DexFile;
import org.jf.dexlib2.iface.MultiDexContainer;
import org.jf.dexlib2.util.DexUtil;

// Referenced classes of package org.jf.dexlib2.dexbacked:
//            DexBackedDexFile

public class ZipDexContainer
    implements MultiDexContainer
{
    public static class NotAZipFileException extends RuntimeException
    {

        public NotAZipFileException()
        {
        }
    }


    public ZipDexContainer(File zipFilePath, Opcodes opcodes)
    {
        this.zipFilePath = zipFilePath;
        this.opcodes = opcodes;
    }

    public List getDexEntryNames()
        throws IOException
    {
        List entryNames;
        ZipFile zipFile;
        entryNames = Lists.newArrayList();
        zipFile = getZipFile();
        List list;
        Enumeration entriesEnumeration = zipFile.entries();
        do
        {
            if(!entriesEnumeration.hasMoreElements())
                break;
            ZipEntry entry = (ZipEntry)entriesEnumeration.nextElement();
            if(isDex(zipFile, entry))
                entryNames.add(entry.getName());
        } while(true);
        list = entryNames;
        zipFile.close();
        return list;
        Exception exception;
        exception;
        zipFile.close();
        throw exception;
    }

    public org.jf.dexlib2.iface.MultiDexContainer.DexEntry getEntry(String entryName)
        throws IOException
    {
        ZipFile zipFile = getZipFile();
        ZipEntry entry;
        org.jf.dexlib2.iface.MultiDexContainer.DexEntry dexentry;
        entry = zipFile.getEntry(entryName);
        if(entry != null)
            break MISSING_BLOCK_LABEL_25;
        dexentry = null;
        zipFile.close();
        return dexentry;
        dexentry = loadEntry(zipFile, entry);
        zipFile.close();
        return dexentry;
        Exception exception;
        exception;
        zipFile.close();
        throw exception;
    }

    public boolean isZipFile()
    {
        ZipFile zipFile = null;
        boolean flag;
        zipFile = getZipFile();
        flag = true;
        if(zipFile != null)
            try
            {
                zipFile.close();
            }
            catch(IOException ioexception) { }
        return flag;
        IOException ex;
        ex;
        boolean flag1 = false;
        if(zipFile != null)
            try
            {
                zipFile.close();
            }
            catch(IOException ioexception1) { }
        return flag1;
        ex;
        flag1 = false;
        if(zipFile != null)
            try
            {
                zipFile.close();
            }
            catch(IOException ioexception2) { }
        return flag1;
        Exception exception;
        exception;
        if(zipFile != null)
            try
            {
                zipFile.close();
            }
            catch(IOException ioexception3) { }
        throw exception;
    }

    protected boolean isDex(ZipFile zipFile, ZipEntry zipEntry)
        throws IOException
    {
        InputStream inputStream = new BufferedInputStream(zipFile.getInputStream(zipEntry));
        DexUtil.verifyDexHeader(inputStream);
        inputStream.close();
        break MISSING_BLOCK_LABEL_70;
        DexBackedDexFile.NotADexFile ex;
        ex;
        boolean flag = false;
        inputStream.close();
        return flag;
        ex;
        flag = false;
        inputStream.close();
        return flag;
        ex;
        flag = false;
        inputStream.close();
        return flag;
        Exception exception;
        exception;
        inputStream.close();
        throw exception;
        return true;
    }

    protected ZipFile getZipFile()
        throws IOException
    {
        try
        {
            return new ZipFile(zipFilePath);
        }
        catch(IOException ex)
        {
            throw new NotAZipFileException();
        }
    }

    protected org.jf.dexlib2.iface.MultiDexContainer.DexEntry loadEntry(ZipFile zipFile, final ZipEntry zipEntry)
        throws IOException
    {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        org.jf.dexlib2.iface.MultiDexContainer.DexEntry dexentry;
        final byte buf[] = ByteStreams.toByteArray(inputStream);
        dexentry = new org.jf.dexlib2.iface.MultiDexContainer.DexEntry() {

            public String getEntryName()
            {
                return zipEntry.getName();
            }

            public DexFile getDexFile()
            {
                return new DexBackedDexFile(opcodes, buf);
            }

            public MultiDexContainer getContainer()
            {
                return ZipDexContainer.this;
            }

            final ZipEntry val$zipEntry;
            final byte val$buf[];
            final ZipDexContainer this$0;

            
            {
                this.this$0 = ZipDexContainer.this;
                zipEntry = zipentry;
                buf = abyte0;
                super();
            }
        }
;
        inputStream.close();
        return dexentry;
        Exception exception;
        exception;
        inputStream.close();
        throw exception;
    }

    private final File zipFilePath;
    private final Opcodes opcodes;

}

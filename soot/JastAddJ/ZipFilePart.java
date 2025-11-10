// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ZipFilePart.java

package soot.JastAddJ;

import java.io.*;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

// Referenced classes of package soot.JastAddJ:
//            PathPart

public class ZipFilePart extends PathPart
{
    public static class ZipEntryInputStreamWrapper extends InputStream
    {

        public int read()
            throws IOException
        {
            return entryInputStream.read();
        }

        public int read(byte b[])
            throws IOException
        {
            return entryInputStream.read(b);
        }

        public int read(byte b[], int off, int len)
            throws IOException
        {
            return entryInputStream.read(b, off, len);
        }

        public long skip(long n)
            throws IOException
        {
            return entryInputStream.skip(n);
        }

        public int available()
            throws IOException
        {
            return entryInputStream.available();
        }

        public void close()
            throws IOException
        {
            entryInputStream.close();
            if(zipFile != null)
            {
                zipFile.close();
                zipFile = null;
            }
            break MISSING_BLOCK_LABEL_51;
            Exception exception;
            exception;
            if(zipFile != null)
            {
                zipFile.close();
                zipFile = null;
            }
            throw exception;
        }

        public synchronized void mark(int readlimit)
        {
            entryInputStream.mark(readlimit);
        }

        public synchronized void reset()
            throws IOException
        {
            entryInputStream.reset();
        }

        public boolean markSupported()
        {
            return entryInputStream.markSupported();
        }

        private ZipFile zipFile;
        private InputStream entryInputStream;

        public ZipEntryInputStreamWrapper(ZipFile zipFile, ZipEntry zipEntry)
            throws IOException
        {
            this.zipFile = zipFile;
            entryInputStream = zipFile.getInputStream(zipEntry);
        }
    }


    public boolean hasPackage(String name)
    {
        return set.contains(name);
    }

    public ZipFilePart(File file)
        throws IOException
    {
        ZipFile zipFile;
        set = new HashSet();
        this.file = file;
        zipFile = null;
        zipFile = new ZipFile(file);
        ZipEntry entry;
        for(Enumeration e = zipFile.entries(); e.hasMoreElements(); set.add(entry.getName()))
        {
            entry = (ZipEntry)e.nextElement();
            String pathName = (new File(entry.getName())).getParent();
            if(pathName != null)
                pathName = pathName.replace(File.separatorChar, '.');
            if(set.contains(pathName))
                continue;
            int pos = 0;
            do
            {
                if(pathName == null || -1 == (pos = pathName.indexOf('.', pos + 1)))
                    break;
                String n = pathName.substring(0, pos);
                if(!set.contains(n))
                    set.add(n);
            } while(true);
            set.add(pathName);
        }

        if(zipFile != null)
            zipFile.close();
        break MISSING_BLOCK_LABEL_223;
        Exception exception;
        exception;
        if(zipFile != null)
            zipFile.close();
        throw exception;
    }

    public boolean selectCompilationUnit(String canonicalName)
        throws IOException
    {
        ZipFile zipFile;
        boolean success;
        zipFile = null;
        success = false;
        zipFile = new ZipFile(file);
        String name = canonicalName.replace('.', '/');
        name = (new StringBuilder()).append(name).append(fileSuffix()).toString();
        if(set.contains(name))
        {
            ZipEntry zipEntry = zipFile.getEntry(name);
            if(zipEntry != null && !zipEntry.isDirectory())
            {
                is = new ZipEntryInputStreamWrapper(zipFile, zipEntry);
                age = zipEntry.getTime();
                pathName = zipFile.getName();
                relativeName = (new StringBuilder()).append(name).append(fileSuffix()).toString();
                fullName = canonicalName;
                success = true;
            }
        }
        if(zipFile != null && !success)
            zipFile.close();
        break MISSING_BLOCK_LABEL_181;
        Exception exception;
        exception;
        if(zipFile != null && !success)
            zipFile.close();
        throw exception;
        return success;
    }

    private Set set;
    private File file;
}

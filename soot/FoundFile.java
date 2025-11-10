// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FoundFile.java

package soot;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.util.SharedCloseable;

// Referenced classes of package soot:
//            IFoundFile, SourceLocator

public class FoundFile
    implements IFoundFile
{

    public FoundFile(String archivePath, String entryName)
    {
        openedInputStreams = new ArrayList();
        if(archivePath == null || entryName == null)
        {
            throw new IllegalArgumentException("Error: The archive path and entry name cannot be null.");
        } else
        {
            file = new File(archivePath);
            this.entryName = entryName;
            return;
        }
    }

    public FoundFile(File file)
    {
        openedInputStreams = new ArrayList();
        if(file == null)
        {
            throw new IllegalArgumentException("Error: The file cannot be null.");
        } else
        {
            this.file = file;
            entryName = null;
            return;
        }
    }

    public FoundFile(Path path)
    {
        openedInputStreams = new ArrayList();
        this.path = path;
    }

    public String getFilePath()
    {
        if(file == null)
        {
            if(path != null)
            {
                File f = path.toFile();
                if(f != null)
                    return f.getPath();
            }
            return null;
        } else
        {
            return file.getPath();
        }
    }

    public boolean isZipFile()
    {
        return entryName != null;
    }

    public ZipFile getZipFile()
    {
        return zipFile == null ? null : (ZipFile)zipFile.get();
    }

    public File getFile()
    {
        return file;
    }

    public String getAbsolutePath()
    {
        try
        {
            return file == null ? path.toRealPath(new LinkOption[0]).toString() : file.getCanonicalPath();
        }
        catch(IOException ex)
        {
            return file == null ? path.toAbsolutePath().toString() : file.getAbsolutePath();
        }
    }

    public InputStream inputStream()
    {
        InputStream ret;
        Exception e;
        ret = null;
        if(path != null)
        {
            try
            {
                ret = Files.newInputStream(path, new OpenOption[0]);
            }
            // Misplaced declaration of an exception variable
            catch(Exception e)
            {
                throw new RuntimeException((new StringBuilder()).append("Error: Failed to open a InputStream for the file at path '").append(path.toAbsolutePath().toString()).append("'.").toString(), e);
            }
            break MISSING_BLOCK_LABEL_473;
        }
        if(!isZipFile())
        {
            try
            {
                ret = new FileInputStream(file);
            }
            // Misplaced declaration of an exception variable
            catch(Exception e)
            {
                throw new RuntimeException((new StringBuilder()).append("Error: Failed to open a InputStream for the file at path '").append(file.getPath()).append("'.").toString(), e);
            }
            break MISSING_BLOCK_LABEL_473;
        }
        if(zipFile == null)
            try
            {
                zipFile = SourceLocator.v().archivePathToZip.getRef(file.getPath());
                zipEntry = ((ZipFile)zipFile.get()).getEntry(entryName);
                if(zipEntry == null)
                {
                    silentClose();
                    throw new RuntimeException((new StringBuilder()).append("Error: Failed to find entry '").append(entryName).append("' in the archive file at path '").append(file.getPath()).append("'.").toString());
                }
            }
            // Misplaced declaration of an exception variable
            catch(Exception e)
            {
                silentClose();
                throw new RuntimeException((new StringBuilder()).append("Error: Failed to open the archive file at path '").append(file.getPath()).append("' for entry '").append(entryName).append("'.").toString(), e);
            }
        InputStream stream;
        Throwable throwable;
        stream = ((ZipFile)zipFile.get()).getInputStream(zipEntry);
        throwable = null;
        try
        {
            ret = doJDKBugWorkaround(stream, zipEntry.getSize());
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(stream != null)
            if(throwable != null)
                try
                {
                    stream.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                stream.close();
        break MISSING_BLOCK_LABEL_473;
        Exception exception;
        exception;
        if(stream != null)
            if(throwable != null)
                try
                {
                    stream.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                stream.close();
        throw exception;
        stream;
        throw new RuntimeException((new StringBuilder()).append("Error: Failed to open a InputStream for the entry '").append(zipEntry.getName()).append("' of the archive at path '").append(((ZipFile)zipFile.get()).getName()).append("'.").toString(), stream);
        ret = new BufferedInputStream(ret);
        openedInputStreams.add(ret);
        return ret;
    }

    public void close()
    {
        List errs;
        String msg;
        ByteArrayOutputStream baos;
        errs = new ArrayList(0);
        for(Iterator iterator = openedInputStreams.iterator(); iterator.hasNext();)
        {
            InputStream is = (InputStream)iterator.next();
            try
            {
                is.close();
            }
            catch(Exception e)
            {
                errs.add(e);
            }
        }

        openedInputStreams.clear();
        closeZipFile(errs);
        if(errs.isEmpty())
            break MISSING_BLOCK_LABEL_306;
        msg = null;
        baos = new ByteArrayOutputStream();
        PrintStream ps;
        Throwable throwable;
        ps = new PrintStream(baos, true, "utf-8");
        throwable = null;
        try
        {
            ps.println("Error: Failed to close all opened resources. The following exceptions were thrown in the process: ");
            int i = 0;
            Throwable t;
            for(Iterator iterator1 = errs.iterator(); iterator1.hasNext(); logger.error(t.getMessage(), t))
            {
                t = (Throwable)iterator1.next();
                ps.print("Exception ");
                ps.print(i++);
                ps.print(": ");
            }

            msg = new String(baos.toByteArray(), StandardCharsets.UTF_8);
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(ps != null)
            if(throwable != null)
                try
                {
                    ps.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                ps.close();
        break MISSING_BLOCK_LABEL_297;
        Exception exception1;
        exception1;
        if(ps != null)
            if(throwable != null)
                try
                {
                    ps.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                ps.close();
        throw exception1;
        Exception exception;
        exception;
        throw new RuntimeException(msg);
    }

    protected void closeZipFile(List errs)
    {
        if(zipFile != null)
        {
            try
            {
                zipFile.close();
                errs.clear();
            }
            catch(Exception e)
            {
                errs.add(e);
            }
            zipFile = null;
            zipEntry = null;
        }
    }

    private static InputStream doJDKBugWorkaround(InputStream is, long size)
        throws IOException
    {
        int sz = (int)size;
        byte buf[] = new byte[sz];
        int N = 1024;
        int ln = 0;
        int count = 0;
        for(; sz > 0 && (ln = is.read(buf, count, Math.min(1024, sz))) != -1; sz -= ln)
            count += ln;

        return new ByteArrayInputStream(buf);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/FoundFile);
    protected final List openedInputStreams;
    protected Path path;
    protected File file;
    protected String entryName;
    protected SharedCloseable zipFile;
    protected ZipEntry zipEntry;

}

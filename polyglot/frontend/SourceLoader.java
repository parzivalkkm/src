// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceLoader.java

package polyglot.frontend;

import java.io.*;
import java.util.*;
import polyglot.main.Report;
import polyglot.util.InternalCompilerError;

// Referenced classes of package polyglot.frontend:
//            FileSource, ExtensionInfo

public class SourceLoader
{

    public SourceLoader(ExtensionInfo sourceExt, Collection sourcePath)
    {
        this.sourcePath = sourcePath;
        this.sourceExt = sourceExt;
        directoryContentsCache = new HashMap();
        caseInsensitive = 0;
        loadedSources = new HashSet();
    }

    public FileSource fileSource(String fileName)
        throws IOException
    {
        setCaseInsensitive(fileName);
        File sourceFile = new File(fileName);
        if(!sourceFile.exists())
            throw new FileNotFoundException(fileName);
        if(loadedSources.contains(fileKey(sourceFile)))
            throw new FileNotFoundException(fileName);
        loadedSources.add(fileKey(sourceFile));
        String exts[] = sourceExt.fileExtensions();
        boolean ok = false;
        int i = 0;
        do
        {
            if(i >= exts.length)
                break;
            String ext = exts[i];
            if(fileName.endsWith("." + ext))
            {
                ok = true;
                break;
            }
            i++;
        } while(true);
        if(!ok)
        {
            String extString = "";
            for(int i = 0; i < exts.length; i++)
            {
                if(exts.length == 2 && i == exts.length - 1)
                    extString = extString + " or ";
                else
                if(exts.length != 1 && i == exts.length - 1)
                    extString = extString + ", or ";
                else
                if(i != 0)
                    extString = extString + ", ";
                extString = extString + "\"." + exts[i] + "\"";
            }

            if(exts.length == 1)
                throw new IOException("Source \"" + fileName + "\" does not have the extension " + extString + ".");
            else
                throw new IOException("Source \"" + fileName + "\" does not have any of the extensions " + extString + ".");
        }
        if(Report.should_report("frontend", 2))
            Report.report(2, "Loading class from " + sourceFile);
        return new FileSource(sourceFile);
    }

    protected static File current_dir()
    {
        if(current_dir == null)
            current_dir = new File(System.getProperty("user.dir"));
        return current_dir;
    }

    public boolean packageExists(String name)
    {
        String fileName = name.replace('.', File.separatorChar);
        for(Iterator i = sourcePath.iterator(); i.hasNext();)
        {
            File directory = (File)i.next();
            File f = new File(directory, fileName);
            if(f.exists() && f.isDirectory())
                return true;
        }

        return false;
    }

    public FileSource classSource(String className)
    {
        String exts[];
        int k;
        exts = sourceExt.fileExtensions();
        k = 0;
_L5:
        if(k >= exts.length) goto _L2; else goto _L1
_L1:
        String fileName;
        Iterator i;
        fileName = className.replace('.', File.separatorChar) + "." + exts[k];
        i = sourcePath.iterator();
_L4:
        File sourceFile;
        if(!i.hasNext())
            continue; /* Loop/switch isn't completed */
        File directory = (File)i.next();
        Set dirContents = (Set)directoryContentsCache.get(directory);
        if(dirContents == null)
        {
            dirContents = new HashSet();
            directoryContentsCache.put(directory, dirContents);
            if(directory.exists())
            {
                String contents[] = directory.list();
                for(int j = 0; j < contents.length; j++)
                    dirContents.add(contents[j]);

            }
        }
        int index = fileName.indexOf(File.separatorChar);
        if(index < 0)
            index = fileName.length();
        String firstPart = fileName.substring(0, index);
        if(!dirContents.contains(firstPart))
            continue; /* Loop/switch isn't completed */
        if(directory != null && directory.equals(current_dir()))
            sourceFile = new File(fileName);
        else
            sourceFile = new File(directory, fileName);
        if(loadedSources.contains(fileKey(sourceFile)))
            continue; /* Loop/switch isn't completed */
        FileSource s;
        if(Report.should_report("frontend", 2))
            Report.report(2, "Loading " + className + " from " + sourceFile);
        s = new FileSource(sourceFile);
        loadedSources.add(fileKey(sourceFile));
        return s;
        IOException e;
        e;
        if(true) goto _L4; else goto _L3
_L3:
        k++;
          goto _L5
_L2:
        return null;
    }

    public Object fileKey(File file)
    {
        setCaseInsensitive(file.getAbsolutePath());
        if(caseInsensitive())
            return file.getAbsolutePath().toLowerCase();
        else
            return file.getAbsolutePath();
    }

    public boolean caseInsensitive()
    {
        if(caseInsensitive == 0)
            throw new InternalCompilerError("unknown case sensitivity");
        else
            return caseInsensitive == 1;
    }

    protected void setCaseInsensitive(String fileName)
    {
        if(caseInsensitive != 0)
            return;
        File f1 = new File(fileName.toUpperCase());
        File f2 = new File(fileName.toLowerCase());
        if(f1.equals(f2))
            caseInsensitive = 1;
        else
        if(f1.exists() && f2.exists())
        {
            boolean f1Exists = false;
            boolean f2Exists = false;
            File dir;
            if(f1.getParent() != null)
                dir = new File(f1.getParent());
            else
                dir = current_dir();
            File ls[] = dir.listFiles();
            for(int i = 0; i < ls.length; i++)
            {
                if(f1.equals(ls[i]))
                    f1Exists = true;
                if(f2.equals(ls[i]))
                    f2Exists = true;
            }

            if(!f1Exists || !f2Exists)
                caseInsensitive = 1;
            else
                caseInsensitive = -1;
        } else
        {
            caseInsensitive = -1;
        }
    }

    protected String canonicalize(String fileName)
    {
        return fileName;
    }

    protected ExtensionInfo sourceExt;
    protected Collection sourcePath;
    protected int caseInsensitive;
    protected Set loadedSources;
    protected Map directoryContentsCache;
    static File current_dir = null;

}

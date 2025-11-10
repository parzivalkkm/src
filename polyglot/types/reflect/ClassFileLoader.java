// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassFileLoader.java

package polyglot.types.reflect;

import java.io.*;
import java.util.*;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import polyglot.frontend.ExtensionInfo;
import polyglot.main.Report;
import polyglot.util.InternalCompilerError;

// Referenced classes of package polyglot.types.reflect:
//            ClassFile

public class ClassFileLoader
{

    public ClassFileLoader(ExtensionInfo ext)
    {
        zipCache = new HashMap();
        dirContentsCache = new HashMap();
        packageCache = new HashSet();
        extensionInfo = ext;
    }

    public boolean packageExists(File dir, String name)
    {
        if(Report.should_report(verbose, 3))
            Report.report(3, "looking in " + dir + " for " + name.replace('.', File.separatorChar));
        String entryName;
        if(!dir.getName().endsWith(".jar") && !dir.getName().endsWith(".zip"))
            break MISSING_BLOCK_LABEL_115;
        entryName = name.replace('.', '/');
        if(packageCache.contains(entryName))
            return true;
        loadZip(dir);
        return packageCache.contains(entryName);
        File f;
        entryName = name.replace('.', File.separatorChar);
        f = new File(dir, entryName);
        return f.exists() && f.isDirectory();
        FileNotFoundException e;
        e;
        break MISSING_BLOCK_LABEL_172;
        e;
        throw new InternalCompilerError(e);
        return false;
    }

    public ClassFile loadClass(File dir, String name)
    {
        if(Report.should_report(verbose, 3))
            Report.report(3, "looking in " + dir + " for " + name.replace('.', File.separatorChar) + ".class");
        ZipFile zip;
        String entryName;
        if(!dir.getName().endsWith(".jar") && !dir.getName().endsWith(".zip"))
            break MISSING_BLOCK_LABEL_122;
        zip = loadZip(dir);
        entryName = name.replace('.', '/') + ".class";
        return loadFromZip(dir, zip, entryName);
        return loadFromFile(name, dir);
        FileNotFoundException e;
        e;
        break MISSING_BLOCK_LABEL_143;
        e;
        throw new InternalCompilerError(e);
        return null;
    }

    ZipFile loadZip(File dir)
        throws IOException
    {
        Object o = zipCache.get(dir);
        if(o != not_found)
        {
            ZipFile zip = (ZipFile)o;
            if(zip != null)
                return zip;
            if(!dir.exists())
            {
                zipCache.put(dir, not_found);
            } else
            {
                if(Report.should_report(verbose, 2))
                    Report.report(2, "Opening zip " + dir);
                if(dir.getName().endsWith(".jar"))
                    zip = new JarFile(dir);
                else
                    zip = new ZipFile(dir);
                zipCache.put(dir, zip);
                for(Enumeration i = zip.entries(); i.hasMoreElements();)
                {
                    ZipEntry ei = (ZipEntry)i.nextElement();
                    String n = ei.getName();
                    int index = n.indexOf('/');
                    while(index >= 0) 
                    {
                        packageCache.add(n.substring(0, index));
                        index = n.indexOf('/', index + 1);
                    }
                }

                return zip;
            }
        }
        throw new FileNotFoundException(dir.getAbsolutePath());
    }

    ClassFile loadFromZip(File source, ZipFile zip, String entryName)
        throws IOException
    {
        if(Report.should_report(verbose, 2))
            Report.report(2, "Looking for " + entryName + " in " + zip.getName());
        if(zip != null)
        {
            ZipEntry entry = zip.getEntry(entryName);
            if(entry != null)
            {
                if(Report.should_report(verbose, 3))
                    Report.report(3, "found zip entry " + entry);
                InputStream in = zip.getInputStream(entry);
                ClassFile c = loadFromStream(source, in, entryName);
                in.close();
                return c;
            }
        }
        return null;
    }

    ClassFile loadFromFile(String name, File dir)
        throws IOException
    {
        Set dirContents = (Set)dirContentsCache.get(dir);
        if(dirContents == null)
        {
            dirContents = new HashSet();
            dirContentsCache.put(dir, dirContents);
            if(dir.exists() && dir.isDirectory())
            {
                String contents[] = dir.list();
                for(int j = 0; j < contents.length; j++)
                    dirContents.add(contents[j]);

            }
        }
        StringBuffer filenameSB = new StringBuffer(name.length() + 8);
        int firstSeparator = -1;
        filenameSB.append(name);
        for(int i = 0; i < filenameSB.length(); i++)
        {
            if(filenameSB.charAt(i) != '.')
                continue;
            filenameSB.setCharAt(i, File.separatorChar);
            if(firstSeparator == -1)
                firstSeparator = i;
        }

        filenameSB.append(".class");
        String filename = filenameSB.toString();
        String firstPart = firstSeparator != -1 ? filename.substring(0, firstSeparator) : filename;
        if(!dirContents.contains(firstPart))
            return null;
        File file = new File(dir, filename);
        FileInputStream in = new FileInputStream(file);
        if(Report.should_report(verbose, 3))
            Report.report(3, "found " + file);
        ClassFile c = loadFromStream(file, in, name);
        in.close();
        return c;
    }

    ClassFile loadFromStream(File source, InputStream in, String name)
        throws IOException
    {
        byte bytecode[];
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte buf[] = new byte[4096];
        int n = 0;
        do
        {
            n = in.read(buf);
            if(n >= 0)
                out.write(buf, 0, n);
        } while(n >= 0);
        bytecode = out.toByteArray();
        if(Report.should_report(verbose, 3))
            Report.report(3, "defining class " + name);
        return extensionInfo.createClassFile(source, bytecode);
        ClassFormatError e;
        e;
        throw new IOException(e.getMessage());
    }

    private ExtensionInfo extensionInfo;
    Map zipCache;
    Set packageCache;
    Map dirContentsCache;
    static final Object not_found = new Object();
    static Collection verbose;

    static 
    {
        verbose = new HashSet();
        verbose.add("loader");
    }
}

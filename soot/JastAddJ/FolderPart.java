// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FolderPart.java

package soot.JastAddJ;

import java.io.*;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            PathPart

public class FolderPart extends PathPart
{

    public FolderPart(File folder)
    {
        packageMap = new HashMap();
        this.folder = folder;
    }

    public boolean hasPackage(String name)
    {
        return !filesInPackage(name).isEmpty();
    }

    public boolean hasCompilationUnit(String canonicalName)
    {
        int index = canonicalName.lastIndexOf('.');
        String packageName = index != -1 ? canonicalName.substring(0, index) : "";
        String typeName = canonicalName.substring(index + 1, canonicalName.length());
        String fileName = (new StringBuilder()).append(typeName).append(fileSuffix()).toString();
        return filesInPackage(packageName).contains(fileName);
    }

    private Collection filesInPackage(String packageName)
    {
        if(!packageMap.containsKey(packageName))
        {
            int index = packageName.lastIndexOf('.');
            String name = packageName.substring(index != -1 ? index + 1 : 0);
            String folderName = packageName.replace('.', File.separatorChar);
            File pkgFolder = new File(folder, folderName);
            Collection fileSet = Collections.emptyList();
            try
            {
                File canonical = pkgFolder.getCanonicalFile();
                if(canonical.isDirectory() && (packageName.isEmpty() || canonical.getName().equals(name)))
                {
                    String files[] = canonical.list();
                    if(files.length > 0)
                    {
                        fileSet = new HashSet();
                        String as[] = files;
                        int i = as.length;
                        for(int j = 0; j < i; j++)
                        {
                            String file = as[j];
                            fileSet.add(file);
                        }

                    }
                }
            }
            catch(Exception exception) { }
            packageMap.put(packageName, fileSet);
        }
        return (Collection)packageMap.get(packageName);
    }

    public boolean selectCompilationUnit(String canonicalName)
        throws IOException
    {
        if(hasCompilationUnit(canonicalName))
        {
            String typeName = canonicalName.replace('.', File.separatorChar);
            String fileName = (new StringBuilder()).append(typeName).append(fileSuffix()).toString();
            File classFile = new File(folder, fileName);
            if(classFile.isFile())
            {
                is = new FileInputStream(classFile);
                age = classFile.lastModified();
                pathName = classFile.getPath();
                relativeName = (new StringBuilder()).append(fileName).append(fileSuffix()).toString();
                fullName = canonicalName;
                return true;
            }
        }
        return false;
    }

    public String toString()
    {
        return folder.toString();
    }

    private Map packageMap;
    private final File folder;
}

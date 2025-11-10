// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileNamesPart.java

package soot.JastAddJ;

import java.io.*;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            PathPart, CompilationUnit, Program

public class FileNamesPart extends PathPart
{

    public FileNamesPart(Program p)
    {
        sourceFiles = new HashMap();
        packages = new HashSet();
        isSource = true;
        program = p;
    }

    public boolean hasPackage(String name)
    {
        return packages.contains(name);
    }

    public boolean isEmpty()
    {
        return sourceFiles.isEmpty();
    }

    public Collection keySet()
    {
        return sourceFiles.keySet();
    }

    public boolean selectCompilationUnit(String canonicalName)
        throws IOException
    {
        if(sourceFiles.containsKey(canonicalName))
        {
            String f = (String)sourceFiles.get(canonicalName);
            File classFile = new File(f);
            if(classFile.isFile())
            {
                is = new FileInputStream(classFile);
                pathName = classFile.getPath();
                relativeName = f;
                fullName = canonicalName;
                sourceFiles.remove(canonicalName);
                return true;
            }
        }
        return false;
    }

    public CompilationUnit addSourceFile(String name)
    {
        try
        {
            File classFile = new File(name);
            if(classFile.isFile())
            {
                is = new FileInputStream(classFile);
                pathName = classFile.getPath();
                relativeName = name;
                fullName = name;
                CompilationUnit u = getCompilationUnit();
                if(u != null)
                {
                    program.addCompilationUnit(u);
                    String packageName = u.getPackageDecl();
                    if(packageName != null && !packages.contains(packageName))
                    {
                        packages.add(packageName);
                        int pos = 0;
                        do
                        {
                            if(packageName == null || -1 == (pos = packageName.indexOf('.', pos + 1)))
                                break;
                            String n = packageName.substring(0, pos);
                            if(!packages.contains(n))
                                packages.add(n);
                        } while(true);
                    }
                }
                return u;
            }
        }
        catch(IOException ioexception) { }
        return null;
    }

    private HashMap sourceFiles;
    private HashSet packages;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PathPart.java

package soot.JastAddJ;

import java.io.*;

// Referenced classes of package soot.JastAddJ:
//            FolderPart, ZipFilePart, CompilationUnit, Program, 
//            Options, BytecodeReader, JavaParser

public class PathPart
{

    protected PathPart()
    {
    }

    protected String fileSuffix()
    {
        return isSource ? ".java" : ".class";
    }

    public static PathPart createSourcePath(String fileName, Program program)
    {
        PathPart p = createPathPart(fileName);
        if(p != null)
        {
            p.isSource = true;
            p.program = program;
        }
        return p;
    }

    public static PathPart createClassPath(String fileName, Program program)
    {
        PathPart p = createPathPart(fileName);
        if(p != null)
        {
            p.isSource = false;
            p.program = program;
        }
        return p;
    }

    private static PathPart createPathPart(String s)
    {
        File f;
        f = new File(s);
        if(f.isDirectory())
            return new FolderPart(f);
        try
        {
            if(f.isFile())
                return new ZipFilePart(f);
        }
        catch(IOException ioexception) { }
        return null;
    }

    public InputStream getInputStream()
    {
        return is;
    }

    public long getAge()
    {
        return age;
    }

    public Program getProgram()
    {
        return program;
    }

    public void setProgram(Program program)
    {
        this.program = program;
    }

    public boolean hasPackage(String name)
    {
        return false;
    }

    public boolean selectCompilationUnit(String canonicalName)
        throws IOException
    {
        return false;
    }

    public CompilationUnit getCompilationUnit()
    {
        long startTime = System.currentTimeMillis();
        CompilationUnit compilationunit;
        if(isSource)
            break MISSING_BLOCK_LABEL_229;
        if(program.options().verbose())
            System.out.print((new StringBuilder()).append("Loading .class file: ").append(fullName).append(" ").toString());
        CompilationUnit u = program.bytecodeReader.read(is, fullName, program);
        u.setPathName(pathName);
        u.setRelativeName(relativeName);
        u.setFromSource(false);
        if(program.options().verbose())
            System.out.println((new StringBuilder()).append("from ").append(pathName).append(" in ").append(System.currentTimeMillis() - startTime).append(" ms").toString());
        compilationunit = u;
        try
        {
            if(is != null)
            {
                is.close();
                is = null;
            }
        }
        catch(Exception e)
        {
            throw new Error((new StringBuilder()).append("Error: Failed to close input stream for ").append(fullName).append(".").toString(), e);
        }
        return compilationunit;
        CompilationUnit compilationunit1;
        try
        {
            if(program.options().verbose())
                System.out.print((new StringBuilder()).append("Loading .java file: ").append(fullName).append(" ").toString());
            CompilationUnit u = program.javaParser.parse(is, fullName);
            u.setPathName(pathName);
            u.setRelativeName(relativeName);
            u.setFromSource(true);
            if(program.options().verbose())
                System.out.println((new StringBuilder()).append("in ").append(System.currentTimeMillis() - startTime).append(" ms").toString());
            compilationunit1 = u;
        }
        catch(Exception e)
        {
            throw new Error((new StringBuilder()).append("Error: Failed to load ").append(fullName).append(".").toString(), e);
        }
        try
        {
            if(is != null)
            {
                is.close();
                is = null;
            }
        }
        catch(Exception e)
        {
            throw new Error((new StringBuilder()).append("Error: Failed to close input stream for ").append(fullName).append(".").toString(), e);
        }
        return compilationunit1;
        Exception exception;
        exception;
        try
        {
            if(is != null)
            {
                is.close();
                is = null;
            }
        }
        catch(Exception e)
        {
            throw new Error((new StringBuilder()).append("Error: Failed to close input stream for ").append(fullName).append(".").toString(), e);
        }
        throw exception;
    }

    protected InputStream is;
    protected String pathName;
    protected String relativeName;
    protected String fullName;
    protected long age;
    protected Program program;
    protected boolean isSource;
}

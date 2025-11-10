// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TargetFactory.java

package polyglot.frontend;

import java.io.*;
import polyglot.main.Report;
import polyglot.util.InternalCompilerError;
import polyglot.util.UnicodeWriter;

// Referenced classes of package polyglot.frontend:
//            Source

public class TargetFactory
{

    public TargetFactory(File outDir, String outExt, boolean so)
    {
        outputDirectory = outDir;
        outputExtension = outExt;
        outputStdout = so;
    }

    public File getOutputDirectory()
    {
        return outputDirectory;
    }

    public Writer outputWriter(String packageName, String className, Source source)
        throws IOException
    {
        return outputWriter(outputFile(packageName, className, source));
    }

    public Writer outputWriter(File outputFile)
        throws IOException
    {
        if(Report.should_report("frontend", 2))
            Report.report(2, "Opening " + outputFile + " for output.");
        if(outputStdout)
            return new UnicodeWriter(new PrintWriter(System.out));
        if(!outputFile.getParentFile().exists())
        {
            File parent = outputFile.getParentFile();
            parent.mkdirs();
        }
        return new UnicodeWriter(new FileWriter(outputFile));
    }

    public File outputFile(String packageName, Source source)
    {
        String name = (new File(source.name())).getName();
        name = name.substring(0, name.lastIndexOf('.'));
        return outputFile(packageName, name, source);
    }

    public File outputFile(String packageName, String className, Source source)
    {
        if(outputDirectory == null)
            throw new InternalCompilerError("Output directory not set.");
        if(packageName == null)
            packageName = "";
        File outputFile = new File(outputDirectory, packageName.replace('.', File.separatorChar) + File.separatorChar + className + "." + outputExtension);
        if(source != null && outputFile.getPath().equals(source.path()))
            throw new InternalCompilerError("The output file is the same as the source file");
        else
            return outputFile;
    }

    public String headerNameForFileName(String filename)
    {
        String s = null;
        int dotIdx = filename.lastIndexOf(".");
        if(dotIdx < 0)
            s = filename + ".h";
        else
            s = filename.substring(0, dotIdx + 1) + "h";
        return s;
    }

    File outputDirectory;
    String outputExtension;
    boolean outputStdout;
}

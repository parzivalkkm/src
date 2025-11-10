// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Main.java

package jasmin;

import jas.jasError;
import java.io.*;

// Referenced classes of package jasmin:
//            ClassFile, ScannerUtils

public class Main
{

    public Main()
    {
    }

    public static void assemble(InputStream in, OutputStream out, boolean number_lines)
    {
        ClassFile classFile = new ClassFile();
        InputStream inp = new BufferedInputStream(in);
        classFile.readJasmin(inp, "Jasmin", number_lines);
        inp.close();
        if(classFile.errorCount() > 0)
        {
            System.err.println((new StringBuilder()).append("Jasmin: Found ").append(classFile.errorCount()).append(" errors").toString());
            return;
        }
        try
        {
            classFile.write(out);
            out.flush();
        }
        catch(FileNotFoundException e)
        {
            System.err.println("Jasmin: file not found");
            System.exit(-1);
        }
        catch(jasError e)
        {
            classFile.report_error((new StringBuilder()).append("JAS Error ").append(e.getMessage()).toString());
            e.printStackTrace();
        }
        catch(Exception e)
        {
            classFile.report_error((new StringBuilder()).append("Jasmin: exception - <").append(e.getClass().getName()).append("> ").append(e.getMessage()).append(".").toString());
            e.printStackTrace();
        }
        if(classFile.errorCount() > 0)
            System.err.println((new StringBuilder()).append("Jasmin: Found ").append(classFile.errorCount()).append(" errors").toString());
        return;
    }

    public static void assemble(String dest_dir, String fname, boolean number_lines)
    {
        File file;
        ClassFile classFile;
        file = new File(fname);
        File out_file = null;
        classFile = new ClassFile();
        InputStream inp = new BufferedInputStream(new FileInputStream(fname));
        classFile.readJasmin(inp, file.getName(), number_lines);
        inp.close();
        if(classFile.errorCount() > 0)
        {
            System.err.println((new StringBuilder()).append(fname).append(": Found ").append(classFile.errorCount()).append(" errors").toString());
            return;
        }
        try
        {
            String class_path[] = ScannerUtils.splitClassField(classFile.getClassName());
            String class_name = class_path[1];
            if(class_path[0] != null)
            {
                String class_dir = ScannerUtils.convertChars(class_path[0], "./", File.separatorChar);
                if(dest_dir != null)
                    dest_dir = (new StringBuilder()).append(dest_dir).append(File.separator).append(class_dir).toString();
                else
                    dest_dir = class_dir;
            }
            File out_file;
            if(dest_dir == null)
            {
                out_file = new File((new StringBuilder()).append(class_name).append(".class").toString());
            } else
            {
                out_file = new File(dest_dir, (new StringBuilder()).append(class_name).append(".class").toString());
                File dest = new File(dest_dir);
                if(!dest.exists())
                    dest.mkdirs();
                if(!dest.isDirectory())
                    throw new IOException("Cannot create directory");
            }
            FileOutputStream outp = new FileOutputStream(out_file);
            classFile.write(outp);
            outp.close();
        }
        catch(FileNotFoundException e)
        {
            System.err.println((new StringBuilder()).append(fname).append(": file not found").toString());
            System.exit(-1);
        }
        catch(jasError e)
        {
            classFile.report_error((new StringBuilder()).append("JAS Error ").append(e.getMessage()).toString());
            e.printStackTrace();
        }
        catch(Exception e)
        {
            classFile.report_error((new StringBuilder()).append(fname).append(": exception - <").append(e.getClass().getName()).append("> ").append(e.getMessage()).append(".").toString());
            e.printStackTrace();
        }
        if(classFile.errorCount() > 0)
            System.err.println((new StringBuilder()).append(fname).append(": Found ").append(classFile.errorCount()).append(" errors").toString());
        return;
    }

    public static void main(String args[])
    {
        String dest_dir = null;
        boolean debug = false;
        String files[] = new String[args.length];
        int num_files = 0;
        if(args.length == 0)
        {
            System.err.println("usage: jasmin [-d <directory>] [-version] <file> [<file> ...]");
            System.exit(-1);
        }
        for(int i = 0; i < args.length; i++)
        {
            if(args[i].equals("-d"))
            {
                dest_dir = args[i + 1];
                i++;
                continue;
            }
            if(args[i].equals("-g"))
            {
                debug = true;
                continue;
            }
            if(args[i].equals("-version"))
            {
                System.out.println((new StringBuilder()).append("Jasmin version: ").append(version).toString());
                System.exit(0);
            } else
            {
                files[num_files++] = args[i];
            }
        }

        for(int i = 0; i < num_files; i++)
            assemble(dest_dir, files[i], debug);

    }

    public static final String version = jasmin/Main.getPackage() != null && jasmin/Main.getPackage().getImplementationVersion() != null ? jasmin/Main.getPackage().getImplementationVersion() : "trunk";

}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.tools;

import java.io.*;
import javax.xml.transform.*;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

public class BuildTutorial
{

    public BuildTutorial()
    {
    }

    public static void main(String args[])
    {
        if(args.length == 4)
        {
            File file = new File(args[0]);
            File file1 = new File(args[1]);
            File file2 = new File(file, args[2]);
            File file3 = new File(file, args[3]);
            try
            {
                System.out.print("Building tutorial: ");
                root = (new File(args[1], file.getName())).getCanonicalPath();
                System.out.println(root);
                build = new FileWriter(new File(root, "build.xml"));
                build.write("<project name=\"tutorial\" default=\"all\" basedir=\".\">\n");
                build.write("<target name=\"all\">\n");
                action(file, file1, file2, file3);
                build.write("</target>\n</project>");
                build.flush();
                build.close();
            }
            catch(IOException ioexception)
            {
                ioexception.printStackTrace();
            }
        } else
        {
            System.err.println("Wrong number of parameters.\nUsage: BuildSite srcdr destdir xsl_examples xsl_site");
        }
    }

    public static void action(File file, File file1, File file2, File file3)
        throws IOException
    {
        if(".svn".equals(file.getName()))
            return;
        System.out.print(file.getName());
        if(file.isDirectory())
        {
            System.out.print(" ");
            System.out.println(file.getCanonicalPath());
            File file4 = new File(file1, file.getName());
            file4.mkdir();
            File afile[] = file.listFiles();
            if(afile != null)
            {
                for(int i = 0; i < afile.length; i++)
                {
                    File file6 = afile[i];
                    action(file6, file4, file2, file3);
                }

            } else
            {
                System.out.println("... skipped");
            }
        } else
        if(file.getName().equals("index.xml"))
        {
            System.out.println("... transformed");
            convert(file, file3, new File(file1, "index.php"));
            File file5 = new File(file1, "build.xml");
            String s = file5.getCanonicalPath().substring(root.length());
            s = s.replace(File.separatorChar, '/');
            if("/build.xml".equals(s))
                return;
            convert(file, file2, file5);
            build.write("\t<ant antfile=\"${basedir}");
            build.write(s);
            build.write("\" target=\"install\" inheritAll=\"false\" />\n");
        } else
        {
            System.out.println("... skipped");
        }
    }

    public static void convert(File file, File file1, File file2)
    {
        try
        {
            TransformerFactory transformerfactory = TransformerFactory.newInstance();
            Templates templates = transformerfactory.newTemplates(new StreamSource(new FileInputStream(file1)));
            Transformer transformer = templates.newTransformer();
            String s = file2.getParentFile().getCanonicalPath().substring(root.length());
            s = s.replace(File.separatorChar, '/');
            StringBuffer stringbuffer = new StringBuffer();
            for(int i = 0; i < s.length(); i++)
                if(s.charAt(i) == '/')
                    stringbuffer.append("/..");

            transformer.setParameter("branch", s);
            transformer.setParameter("root", stringbuffer.toString());
            StreamSource streamsource = new StreamSource(new FileInputStream(file));
            StreamResult streamresult = new StreamResult(new FileOutputStream(file2));
            transformer.transform(streamsource, streamresult);
        }
        catch(Exception exception)
        {
            exception.printStackTrace();
        }
    }

    static String root;
    static FileWriter build;
}

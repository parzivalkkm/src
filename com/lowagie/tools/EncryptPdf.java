// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.tools;

import com.lowagie.text.pdf.PdfEncryptor;
import com.lowagie.text.pdf.PdfReader;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.HashMap;

public class EncryptPdf
{

    public EncryptPdf()
    {
    }

    private static void usage()
    {
        System.out.println("usage: input_file output_file user_password owner_password permissions 128|40 [new info string pairs]");
        System.out.println("permissions is 8 digit long 0 or 1. Each digit has a particular security function:");
        System.out.println();
        System.out.println("AllowPrinting");
        System.out.println("AllowModifyContents");
        System.out.println("AllowCopy");
        System.out.println("AllowModifyAnnotations");
        System.out.println("AllowFillIn (128 bit only)");
        System.out.println("AllowScreenReaders (128 bit only)");
        System.out.println("AllowAssembly (128 bit only)");
        System.out.println("AllowDegradedPrinting (128 bit only)");
        System.out.println("Example permissions to copy and print would be: 10100000");
    }

    public static void main(String args[])
    {
        System.out.println("PDF document encryptor");
        if(args.length <= 5 || args[4].length() != 8)
        {
            usage();
            return;
        }
        try
        {
            int i = 0;
            String s = args[4];
            for(int j = 0; j < s.length(); j++)
                i |= s.charAt(j) != '0' ? permit[j] : 0;

            System.out.println("Reading " + args[0]);
            PdfReader pdfreader = new PdfReader(args[0]);
            System.out.println("Writing " + args[1]);
            HashMap hashmap = new HashMap();
            for(int k = 6; k < args.length - 1; k += 2)
                hashmap.put(args[k], args[k + 1]);

            PdfEncryptor.encrypt(pdfreader, new FileOutputStream(args[1]), args[2].getBytes(), args[3].getBytes(), i, args[5].equals("128"), hashmap);
            System.out.println("Done.");
        }
        catch(Exception exception)
        {
            exception.printStackTrace();
        }
    }

    private static final int INPUT_FILE = 0;
    private static final int OUTPUT_FILE = 1;
    private static final int USER_PASSWORD = 2;
    private static final int OWNER_PASSWORD = 3;
    private static final int PERMISSIONS = 4;
    private static final int STRENGTH = 5;
    private static final int MOREINFO = 6;
    private static final int permit[] = {
        2052, 8, 16, 32, 256, 512, 1024, 4
    };

}

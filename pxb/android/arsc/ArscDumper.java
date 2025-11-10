// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArscDumper.java

package pxb.android.arsc;

import java.io.*;
import java.util.*;
import pxb.android.axml.Util;

// Referenced classes of package pxb.android.arsc:
//            Pkg, Type, Config, ResEntry, 
//            ArscParser, ResSpec

public class ArscDumper
{

    public ArscDumper()
    {
    }

    public static void dump(List pkgs)
    {
        for(int x = 0; x < pkgs.size(); x++)
        {
            Pkg pkg = (Pkg)pkgs.get(x);
            System.out.println(String.format("  Package %d id=%d name=%s typeCount=%d", new Object[] {
                Integer.valueOf(x), Integer.valueOf(pkg.id), pkg.name, Integer.valueOf(pkg.types.size())
            }));
            for(Iterator iterator = pkg.types.values().iterator(); iterator.hasNext();)
            {
                Type type = (Type)iterator.next();
                System.out.println(String.format("    type %d %s", new Object[] {
                    Integer.valueOf(type.id - 1), type.name
                }));
                int resPrefix = pkg.id << 24 | type.id << 16;
                int i;
                for(i = 0; i < type.specs.length; i++)
                {
                    ResSpec spec = type.getSpec(i);
                    System.out.println(String.format("      spec 0x%08x 0x%08x %s", new Object[] {
                        Integer.valueOf(resPrefix | spec.id), Integer.valueOf(spec.flags), spec.name
                    }));
                }

                i = 0;
                while(i < type.configs.size()) 
                {
                    Config config = (Config)type.configs.get(i);
                    System.out.println("      config");
                    List entries = new ArrayList(config.resources.values());
                    for(int j = 0; j < entries.size(); j++)
                    {
                        ResEntry entry = (ResEntry)entries.get(j);
                        System.out.println(String.format("        resource 0x%08x %-20s: %s", new Object[] {
                            Integer.valueOf(resPrefix | entry.spec.id), entry.spec.name, entry.value
                        }));
                    }

                    i++;
                }
            }

        }

    }

    public static transient void main(String args[])
        throws IOException
    {
        if(args.length == 0)
        {
            System.err.println("asrc-dump file.arsc");
            return;
        } else
        {
            byte data[] = Util.readFile(new File(args[0]));
            List pkgs = (new ArscParser(data)).parse();
            dump(pkgs);
            return;
        }
    }
}

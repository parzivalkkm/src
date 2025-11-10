// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExtensionInfo.java

package soot.javaToJimple.jj;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import polyglot.ast.NodeFactory;
import polyglot.frontend.Job;
import polyglot.main.Options;
import polyglot.types.TypeSystem;
import soot.javaToJimple.jj.ast.JjNodeFactory_c;
import soot.javaToJimple.jj.types.JjTypeSystem_c;

// Referenced classes of package soot.javaToJimple.jj:
//            Topics

public class ExtensionInfo extends polyglot.ext.jl.ExtensionInfo
{

    public ExtensionInfo()
    {
    }

    public String defaultFileExtension()
    {
        return "jj";
    }

    public String compilerName()
    {
        return "jjc";
    }

    protected NodeFactory createNodeFactory()
    {
        return new JjNodeFactory_c();
    }

    protected TypeSystem createTypeSystem()
    {
        return new JjTypeSystem_c();
    }

    public List passes(Job job)
    {
        List passes = super.passes(job);
        return passes;
    }

    public HashMap sourceJobMap()
    {
        return sourceJobMap;
    }

    public void sourceJobMap(HashMap map)
    {
        sourceJobMap = map;
    }

    protected Options createOptions()
    {
        return new Options(this) {

            public String constructFullClasspath()
            {
                String cp = super.constructFullClasspath();
                cp = (new StringBuilder()).append(cp).append(File.pathSeparator).append(soot.options.Options.v().soot_classpath()).toString();
                return cp;
            }

            final ExtensionInfo this$0;

            
            {
                this.this$0 = ExtensionInfo.this;
                super(x0);
            }
        }
;
    }

    private HashMap sourceJobMap;

    static 
    {
        new Topics();
    }
}

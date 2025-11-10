// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Topics.java

package polyglot.ext.jl;

import java.util.Collection;
import polyglot.main.Report;

public class Topics
{

    public Topics()
    {
    }

    public static final String jl = "jl";
    public static final String qq = "qq";

    static 
    {
        Report.topics.add("jl");
        Report.topics.add("qq");
    }
}

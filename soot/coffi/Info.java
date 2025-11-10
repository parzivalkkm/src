// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Info.java

package soot.coffi;

import java.io.PrintStream;

// Referenced classes of package soot.coffi:
//            ClassFile

class Info
{

    public Info(ClassFile newcf)
    {
        cf = newcf;
    }

    public void verboseReport(PrintStream ps)
    {
        ps.println((new StringBuilder()).append("<INFO> -- Debigulation Report on ").append(cf.fn).append(" --").toString());
        ps.println((new StringBuilder()).append("<INFO>   Length: ").append(flength).toString());
        ps.println((new StringBuilder()).append("<INFO>       CP: ").append(cp).append(" reduced to ").append(cf.constant_pool_count).toString());
        ps.println((new StringBuilder()).append("<INFO>   Fields: ").append(fields).append(" (").append(pfields).append(" private) reduced to ").append(cf.fields_count).toString());
        ps.println((new StringBuilder()).append("<INFO>  Methods: ").append(methods).append(" (").append(pmethods).append(" private) reduced to ").append(cf.methods_count).toString());
        int total = attribsave + attribcpsave + psave;
        if(total > 0)
        {
            ps.println("<INFO> -- Savings through debigulation --");
            if(attribsave > 0)
                ps.println((new StringBuilder()).append("<INFO>         Attributes: ").append(attribsave).toString());
            if(attribcpsave > 0)
                ps.println((new StringBuilder()).append("<INFO>     CP Compression: ").append(attribcpsave).toString());
            if(psave > 0)
                ps.println((new StringBuilder()).append("<INFO>   Private renaming: ").append(psave).toString());
            ps.println((new StringBuilder()).append("<INFO>  Total savings: ").append(total).toString());
            double d = ((double)total * 100000D) / (double)flength;
            int x = (int)d;
            d = (double)x / 1000D;
            ps.println((new StringBuilder()).append("<INFO>          ratio: ").append(d).append("%").toString());
        }
    }

    public ClassFile cf;
    public long flength;
    public int cp;
    public int fields;
    public int methods;
    public int pfields;
    public int pmethods;
    public int attribsave;
    public int attribcpsave;
    public int psave;
}

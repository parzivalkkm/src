// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PAG2HTML.java

package soot.jimple.spark.pag;

import java.io.*;
import java.util.Iterator;
import java.util.Set;
import java.util.jar.JarOutputStream;
import java.util.zip.ZipEntry;
import soot.SootMethod;
import soot.Type;
import soot.jimple.spark.sets.P2SetVisitor;
import soot.jimple.spark.sets.PointsToSetInternal;
import soot.util.*;

// Referenced classes of package soot.jimple.spark.pag:
//            VarNode, LocalVarNode, PAG, Node

public class PAG2HTML
{

    public PAG2HTML(PAG pag, String output_dir)
    {
        mergedNodes = new HashMultiMap();
        methodToNodes = new HashMultiMap();
        this.pag = pag;
        this.output_dir = output_dir;
    }

    public void dump()
    {
        Iterator vIt = pag.getVarNodeNumberer().iterator();
        do
        {
            if(!vIt.hasNext())
                break;
            VarNode v = (VarNode)vIt.next();
            mergedNodes.put(v.getReplacement(), v);
            if(v instanceof LocalVarNode)
            {
                SootMethod m = ((LocalVarNode)v).getMethod();
                if(m != null)
                    methodToNodes.put(m, v);
            }
        } while(true);
        try
        {
            JarOutputStream jarOut = new JarOutputStream(new FileOutputStream(new File(output_dir, "pag.jar")));
            VarNode v;
            for(Iterator vIt = mergedNodes.keySet().iterator(); vIt.hasNext(); dumpVarNode(v, jarOut))
                v = (VarNode)vIt.next();

            SootMethod m;
            for(Iterator mIt = methodToNodes.keySet().iterator(); mIt.hasNext(); dumpMethod(m, jarOut))
                m = (SootMethod)mIt.next();

            addSymLinks(pag.getVarNodeNumberer().iterator(), jarOut);
            jarOut.close();
        }
        catch(IOException e)
        {
            throw new RuntimeException((new StringBuilder()).append("Couldn't dump html").append(e).toString());
        }
    }

    protected void dumpVarNode(VarNode v, JarOutputStream jarOut)
        throws IOException
    {
        jarOut.putNextEntry(new ZipEntry((new StringBuilder()).append("nodes/n").append(v.getNumber()).append(".html").toString()));
        final PrintWriter out = new PrintWriter(jarOut);
        out.println("<html>");
        out.println("Green node for:");
        out.println(varNodeReps(v));
        out.println((new StringBuilder()).append("Declared type: ").append(v.getType()).toString());
        out.println("<hr>Reaching blue nodes:");
        out.println("<ul>");
        v.getP2Set().forall(new P2SetVisitor() {

            public final void visit(Node n)
            {
                out.println((new StringBuilder()).append("<li>").append(PAG2HTML.htmlify(n.toString())).toString());
            }

            final PrintWriter val$out;
            final PAG2HTML this$0;

            
            {
                this.this$0 = PAG2HTML.this;
                out = printwriter;
                super();
            }
        }
);
        out.println("</ul>");
        out.println("<hr>Outgoing edges:");
        Node succs[] = pag.simpleLookup(v);
        Node anode[] = succs;
        int i = anode.length;
        for(int j = 0; j < i; j++)
        {
            Node element = anode[j];
            VarNode succ = (VarNode)element;
            out.println(varNodeReps(succ));
        }

        out.println("<hr>Incoming edges: ");
        succs = pag.simpleInvLookup(v);
        anode = succs;
        i = anode.length;
        for(int k = 0; k < i; k++)
        {
            Node element = anode[k];
            VarNode succ = (VarNode)element;
            out.println(varNodeReps(succ));
        }

        out.println("</html>");
        out.flush();
    }

    protected String varNodeReps(VarNode v)
    {
        StringBuffer ret = new StringBuffer();
        ret.append("<ul>\n");
        VarNode vv;
        for(Iterator vvIt = mergedNodes.get(v).iterator(); vvIt.hasNext(); ret.append(varNode("", vv)))
            vv = (VarNode)vvIt.next();

        ret.append("</ul>\n");
        return ret.toString();
    }

    protected String varNode(String dirPrefix, VarNode vv)
    {
        StringBuffer ret = new StringBuffer();
        ret.append((new StringBuilder()).append("<li><a href=\"").append(dirPrefix).append("n").append(vv.getNumber()).append(".html\">").toString());
        if(vv.getVariable() != null)
            ret.append((new StringBuilder()).append("").append(htmlify(vv.getVariable().toString())).toString());
        ret.append("GlobalVarNode");
        ret.append("</a><br>");
        ret.append("<li>Context: ");
        ret.append((new StringBuilder()).append("").append(vv.context() != null ? htmlify(vv.context().toString()) : "null").toString());
        ret.append("</a><br>");
        if(vv instanceof LocalVarNode)
        {
            LocalVarNode lvn = (LocalVarNode)vv;
            SootMethod m = lvn.getMethod();
            if(m != null)
            {
                ret.append((new StringBuilder()).append("<a href=\"../").append(toFileName(m.toString())).append(".html\">").toString());
                ret.append((new StringBuilder()).append(htmlify(m.toString())).append("</a><br>").toString());
            }
        }
        ret.append((new StringBuilder()).append(htmlify(vv.getType().toString())).append("\n").toString());
        return ret.toString();
    }

    protected static String htmlify(String s)
    {
        StringBuffer b = new StringBuffer(s);
        for(int i = 0; i < b.length(); i++)
        {
            if(b.charAt(i) == '<')
                b.replace(i, i + 1, "&lt;");
            if(b.charAt(i) == '>')
                b.replace(i, i + 1, "&gt;");
        }

        return b.toString();
    }

    protected void dumpMethod(SootMethod m, JarOutputStream jarOut)
        throws IOException
    {
        jarOut.putNextEntry(new ZipEntry((new StringBuilder()).append("").append(toFileName(m.toString())).append(".html").toString()));
        PrintWriter out = new PrintWriter(jarOut);
        out.println("<html>");
        out.println((new StringBuilder()).append("This is method ").append(htmlify(m.toString())).append("<hr>").toString());
        for(Iterator it = methodToNodes.get(m).iterator(); it.hasNext(); out.println(varNode("nodes/", (VarNode)it.next())));
        out.println("</html>");
        out.flush();
    }

    protected void addSymLinks(Iterator nodes, JarOutputStream jarOut)
        throws IOException
    {
        jarOut.putNextEntry(new ZipEntry("symlinks.sh"));
        PrintWriter out = new PrintWriter(jarOut);
        out.println("#!/bin/sh");
        do
        {
            if(!nodes.hasNext())
                break;
            VarNode v = (VarNode)nodes.next();
            VarNode rep = (VarNode)v.getReplacement();
            if(v != rep)
                out.println((new StringBuilder()).append("ln -s n").append(rep.getNumber()).append(".html n").append(v.getNumber()).append(".html").toString());
        } while(true);
        out.flush();
    }

    protected String toFileName(String s)
    {
        StringBuffer ret = new StringBuffer();
        for(int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);
            if(c == '<')
            {
                ret.append('{');
                continue;
            }
            if(c == '>')
                ret.append('}');
            else
                ret.append(c);
        }

        return ret.toString();
    }

    protected PAG pag;
    protected String output_dir;
    protected MultiMap mergedNodes;
    protected MultiMap methodToNodes;
}

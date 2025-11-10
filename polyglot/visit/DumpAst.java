// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DumpAst.java

package polyglot.visit;

import java.io.*;
import polyglot.ast.Node;
import polyglot.util.CodeWriter;

// Referenced classes of package polyglot.visit:
//            NodeVisitor

public class DumpAst extends NodeVisitor
{

    public DumpAst(String name, int width)
        throws IOException
    {
        fw = new FileWriter(name);
        w = new CodeWriter(fw, width);
    }

    public DumpAst(CodeWriter w)
    {
        this.w = w;
    }

    public NodeVisitor enter(Node n)
    {
        w.write("(");
        n.dump(w);
        w.allowBreak(4, " ");
        w.begin(0);
        return this;
    }

    public Node leave(Node old, Node n, NodeVisitor v)
    {
        w.end();
        w.write(")");
        w.allowBreak(0, " ");
        return n;
    }

    public void finish()
    {
        try
        {
            w.flush();
            if(fw != null)
            {
                fw.flush();
                fw.close();
            }
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }

    protected Writer fw;
    protected CodeWriter w;
}

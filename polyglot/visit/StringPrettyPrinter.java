// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringPrettyPrinter.java

package polyglot.visit;

import java.io.CharArrayWriter;
import java.io.IOException;
import polyglot.ast.Node;
import polyglot.util.CodeWriter;

// Referenced classes of package polyglot.visit:
//            PrettyPrinter

public class StringPrettyPrinter extends PrettyPrinter
{
    public static class StringCodeWriter extends CodeWriter
    {

        public void write(String s)
        {
            StringBuffer sb = new StringBuffer();
            char last = '\0';
            for(int i = 0; i < s.length(); i++)
            {
                char c = s.charAt(i);
                if(!Character.isSpaceChar(c) || !Character.isSpaceChar(last))
                {
                    sb.append(c);
                    last = c;
                }
            }

            super.write(sb.toString());
        }

        public void newline(int n)
        {
            super.write(" ");
        }

        public void allowBreak(int n)
        {
            super.write(" ");
        }

        public void allowBreak(int n, String alt)
        {
            super.write(alt);
        }

        public void begin(int n)
        {
            super.begin(0);
        }

        public String toString()
        {
            return w.toString();
        }

        CharArrayWriter w;

        public StringCodeWriter(CharArrayWriter w)
        {
            super(w, 1000);
            this.w = w;
        }
    }


    public StringPrettyPrinter(int maxdepth)
    {
        this.maxdepth = maxdepth;
        depth = 0;
    }

    public void print(Node parent, Node child, CodeWriter w)
    {
        depth++;
        if(depth < maxdepth)
            super.print(parent, child, w);
        else
            w.write("...");
        depth--;
    }

    public String toString(Node ast)
    {
        StringCodeWriter w = new StringCodeWriter(new CharArrayWriter());
        print(null, ast, w);
        try
        {
            w.flush();
        }
        catch(IOException e) { }
        return w.toString();
    }

    int maxdepth;
    int depth;
}

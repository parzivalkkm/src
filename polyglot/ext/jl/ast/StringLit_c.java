// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringLit_c.java

package polyglot.ext.jl.ast;

import java.util.*;
import polyglot.ast.Node;
import polyglot.ast.StringLit;
import polyglot.types.SemanticException;
import polyglot.types.TypeSystem;
import polyglot.util.*;
import polyglot.visit.PrettyPrinter;
import polyglot.visit.TypeChecker;

// Referenced classes of package polyglot.ext.jl.ast:
//            Lit_c

public class StringLit_c extends Lit_c
    implements StringLit
{

    public StringLit_c(Position pos, String value)
    {
        super(pos);
        MAX_LENGTH = 60;
        this.value = value;
    }

    public String value()
    {
        return value;
    }

    public StringLit value(String value)
    {
        StringLit_c n = (StringLit_c)copy();
        n.value = value;
        return n;
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        return type(tc.typeSystem().String());
    }

    public String toString()
    {
        if(StringUtil.unicodeEscape(value).length() > 11)
            return "\"" + StringUtil.unicodeEscape(value).substring(0, 8) + "...\"";
        else
            return "\"" + StringUtil.unicodeEscape(value) + "\"";
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        List l = breakupString();
        if(l.size() > 1)
            w.write("(");
        Iterator i;
        for(i = l.iterator(); i.hasNext(); w.begin(0))
        {
            String s = (String)i.next();
        }

        i = l.iterator();
        do
        {
            if(!i.hasNext())
                break;
            String s = (String)i.next();
            w.write("\"");
            w.write(StringUtil.escape(s));
            w.write("\"");
            w.end();
            if(i.hasNext())
            {
                w.write(" +");
                w.allowBreak(0, " ");
            }
        } while(true);
        if(l.size() > 1)
            w.write(")");
    }

    public List breakupString()
    {
        List result = new LinkedList();
        int n = value.length();
        int j;
        for(int i = 0; i < n; i = j)
        {
            int len = 0;
            j = i;
            do
            {
                if(j >= n)
                    break;
                char c = value.charAt(j);
                int k = StringUtil.unicodeEscape(c).length();
                if(len + k > MAX_LENGTH)
                    break;
                len += k;
                j++;
            } while(true);
            result.add(value.substring(i, j));
        }

        if(result.isEmpty())
        {
            if(!value.equals(""))
                throw new InternalCompilerError("breakupString failed");
            result.add(value);
        }
        return result;
    }

    public Object constantValue()
    {
        return value;
    }

    protected String value;
    protected int MAX_LENGTH;
}

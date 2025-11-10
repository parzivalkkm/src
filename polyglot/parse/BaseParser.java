// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseParser.java

package polyglot.parse;

import java.io.IOException;
import java.util.List;
import java_cup.runtime.Symbol;
import java_cup.runtime.lr_parser;
import polyglot.ast.*;
import polyglot.lex.Lexer;
import polyglot.lex.Token;
import polyglot.types.Type;
import polyglot.types.TypeSystem;
import polyglot.util.ErrorQueue;
import polyglot.util.Position;

// Referenced classes of package polyglot.parse:
//            VarDeclarator

public abstract class BaseParser extends lr_parser
{

    public BaseParser(Lexer l, TypeSystem t, NodeFactory n, ErrorQueue q)
    {
        lexer = l;
        eq = q;
        ts = t;
        nf = n;
        prev_pos = Position.COMPILER_GENERATED;
        position = Position.COMPILER_GENERATED;
    }

    public Symbol nextSymbol()
        throws IOException
    {
        Token t = lexer.nextToken();
        position = prev_pos;
        prev_pos = t.getPosition();
        return t.symbol();
    }

    public Position position()
    {
        return position;
    }

    public void report_fatal_error(String message, Object info)
        throws Exception
    {
        report_error(message, info);
        die();
    }

    public void die(String msg, Position pos)
        throws Exception
    {
        report_fatal_error(msg, pos);
    }

    public void die(Position pos)
        throws Exception
    {
        report_fatal_error("Syntax error.", pos);
    }

    public void die()
        throws Exception
    {
        done_parsing();
        throw new Exception();
    }

    protected Position posForObject(Object o)
    {
        if(o instanceof Node)
            return pos((Node)o);
        if(o instanceof Token)
            return pos((Token)o);
        if(o instanceof Type)
            return pos((Type)o);
        if(o instanceof List)
            return pos((List)o);
        if(o instanceof VarDeclarator)
            return pos((VarDeclarator)o);
        else
            return null;
    }

    public Position pos(Object first, Object last)
    {
        return pos(first, last, first);
    }

    public Position pos(Object first, Object last, Object noEndDefault)
    {
        Position fpos = posForObject(first);
        Position epos = posForObject(last);
        if(fpos != null && epos != null)
        {
            if(epos.endColumn() != -2)
                return new Position(fpos, epos);
            else
                return posForObject(noEndDefault);
        } else
        {
            return null;
        }
    }

    public Position pos(Token t)
    {
        if(t == null)
            return null;
        else
            return t.getPosition();
    }

    public Position pos(Type n)
    {
        if(n == null)
            return null;
        else
            return n.position();
    }

    public Position pos(List l)
    {
        if(l == null || l.isEmpty())
            return null;
        else
            return pos(l.get(0), l.get(l.size() - 1));
    }

    public Position pos(VarDeclarator n)
    {
        if(n == null)
            return null;
        else
            return n.pos;
    }

    public Position pos(Node n)
    {
        if(n == null)
            return null;
        else
            return n.position();
    }

    public TypeNode array(TypeNode n, int dims)
        throws Exception
    {
        if(dims > 0)
        {
            if(n instanceof CanonicalTypeNode)
            {
                Type t = ((CanonicalTypeNode)n).type();
                return nf.CanonicalTypeNode(pos(n), ts.arrayOf(t, dims));
            } else
            {
                return nf.ArrayTypeNode(pos(n), array(n, dims - 1));
            }
        } else
        {
            return n;
        }
    }

    protected QualifierNode prefixToQualifier(Prefix p)
        throws Exception
    {
        if(p instanceof TypeNode)
            return typeToQualifier((TypeNode)p);
        if(p instanceof Expr)
            return exprToQualifier((Expr)p);
        if(p instanceof AmbReceiver)
        {
            AmbReceiver a = (AmbReceiver)p;
            if(a.prefix() != null)
                return nf.AmbQualifierNode(pos(p), prefixToQualifier(a.prefix()), a.name());
            else
                return nf.AmbQualifierNode(pos(p), a.name());
        }
        if(p instanceof AmbPrefix)
        {
            AmbPrefix a = (AmbPrefix)p;
            if(a.prefix() != null)
                return nf.AmbQualifierNode(pos(p), prefixToQualifier(a.prefix()), a.name());
            else
                return nf.AmbQualifierNode(pos(p), a.name());
        } else
        {
            die(pos(p));
            return null;
        }
    }

    protected QualifierNode typeToQualifier(TypeNode t)
        throws Exception
    {
        if(t instanceof AmbTypeNode)
        {
            AmbTypeNode a = (AmbTypeNode)t;
            if(a.qualifier() != null)
                return nf.AmbQualifierNode(pos(t), a.qual(), a.name());
            else
                return nf.AmbQualifierNode(pos(t), a.name());
        } else
        {
            die(pos(t));
            return null;
        }
    }

    protected QualifierNode exprToQualifier(Expr e)
        throws Exception
    {
        if(e instanceof AmbExpr)
        {
            AmbExpr a = (AmbExpr)e;
            return nf.AmbQualifierNode(pos(e), a.name());
        }
        if(e instanceof Field)
        {
            Field f = (Field)e;
            polyglot.ast.Receiver r = f.target();
            return nf.AmbQualifierNode(pos(e), prefixToQualifier(r), f.name());
        } else
        {
            die(pos(e));
            return null;
        }
    }

    public TypeNode exprToType(Expr e)
        throws Exception
    {
        if(e instanceof AmbExpr)
        {
            AmbExpr a = (AmbExpr)e;
            return nf.AmbTypeNode(pos(e), a.name());
        }
        if(e instanceof Field)
        {
            Field f = (Field)e;
            polyglot.ast.Receiver r = f.target();
            return nf.AmbTypeNode(pos(e), prefixToQualifier(r), f.name());
        } else
        {
            die(pos(e));
            return null;
        }
    }

    public final Lexer lexer;
    public final ErrorQueue eq;
    public final TypeSystem ts;
    public final NodeFactory nf;
    protected Position prev_pos;
    protected Position position;
}

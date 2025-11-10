// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QQ.java

package polyglot.ext.jl.qq;

import java.io.IOException;
import java.util.*;
import java_cup.runtime.Symbol;
import polyglot.ast.*;
import polyglot.frontend.Compiler;
import polyglot.frontend.ExtensionInfo;
import polyglot.lex.Lexer;
import polyglot.main.Report;
import polyglot.types.Type;
import polyglot.types.TypeSystem;
import polyglot.util.ErrorQueue;
import polyglot.util.Position;

// Referenced classes of package polyglot.ext.jl.qq:
//            Lexer_c, Grm, QQError, QQParser

public class QQ
{

    public QQ(ExtensionInfo ext)
    {
        this(ext, Position.COMPILER_GENERATED);
    }

    public QQ(ExtensionInfo ext, Position pos)
    {
        this.ext = ext;
        this.pos = pos;
    }

    private List list()
    {
        return Collections.EMPTY_LIST;
    }

    private List list(Object o1)
    {
        return list(new Object[] {
            o1
        });
    }

    private List list(Object o1, Object o2)
    {
        return list(new Object[] {
            o1, o2
        });
    }

    private List list(Object o1, Object o2, Object o3)
    {
        return list(new Object[] {
            o1, o2, o3
        });
    }

    private List list(Object o1, Object o2, Object o3, Object o4)
    {
        return list(new Object[] {
            o1, o2, o3, o4
        });
    }

    private List list(Object o1, Object o2, Object o3, Object o4, Object o5)
    {
        return list(new Object[] {
            o1, o2, o3, o4, o5
        });
    }

    private List list(Object o1, Object o2, Object o3, Object o4, Object o5, Object o6)
    {
        return list(new Object[] {
            o1, o2, o3, o4, o5, o6
        });
    }

    private List list(Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, Object o7)
    {
        return list(new Object[] {
            o1, o2, o3, o4, o5, o6, o7
        });
    }

    private List list(Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, Object o7, 
            Object o8)
    {
        return list(new Object[] {
            o1, o2, o3, o4, o5, o6, o7, o8
        });
    }

    private List list(Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, Object o7, 
            Object o8, Object o9)
    {
        return list(new Object[] {
            o1, o2, o3, o4, o5, o6, o7, o8, o9
        });
    }

    private List list(Object os[])
    {
        return Arrays.asList(os);
    }

    public SourceFile parseFile(String fmt)
    {
        return (SourceFile)parse(fmt, list(), 5);
    }

    public SourceFile parseFile(String fmt, Object o1)
    {
        return (SourceFile)parse(fmt, list(o1), 5);
    }

    public SourceFile parseFile(String fmt, Object o1, Object o2)
    {
        return (SourceFile)parse(fmt, list(o1, o2), 5);
    }

    public SourceFile parseFile(String fmt, Object o1, Object o2, Object o3)
    {
        return (SourceFile)parse(fmt, list(o1, o2, o3), 5);
    }

    public SourceFile parseFile(String fmt, Object o1, Object o2, Object o3, Object o4)
    {
        return (SourceFile)parse(fmt, list(o1, o2, o3, o4), 5);
    }

    public SourceFile parseFile(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5)
    {
        return (SourceFile)parse(fmt, list(o1, o2, o3, o4, o5), 5);
    }

    public SourceFile parseFile(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6)
    {
        return (SourceFile)parse(fmt, list(o1, o2, o3, o4, o5, o6), 5);
    }

    public SourceFile parseFile(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, 
            Object o7)
    {
        return (SourceFile)parse(fmt, list(o1, o2, o3, o4, o5, o6, o7), 5);
    }

    public SourceFile parseFile(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, 
            Object o7, Object o8)
    {
        return (SourceFile)parse(fmt, list(o1, o2, o3, o4, o5, o6, o7, o8), 5);
    }

    public SourceFile parseFile(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, 
            Object o7, Object o8, Object o9)
    {
        return (SourceFile)parse(fmt, list(o1, o2, o3, o4, o5, o6, o7, o8, o9), 5);
    }

    public SourceFile parseFile(String fmt, Object os[])
    {
        return (SourceFile)parse(fmt, list(os), 5);
    }

    public SourceFile parseFile(String fmt, List subst)
    {
        return (SourceFile)parse(fmt, subst, 5);
    }

    public ClassDecl parseDecl(String fmt)
    {
        return (ClassDecl)parse(fmt, list(), 4);
    }

    public ClassDecl parseDecl(String fmt, Object o1)
    {
        return (ClassDecl)parse(fmt, list(o1), 4);
    }

    public ClassDecl parseDecl(String fmt, Object o1, Object o2)
    {
        return (ClassDecl)parse(fmt, list(o1, o2), 4);
    }

    public ClassDecl parseDecl(String fmt, Object o1, Object o2, Object o3)
    {
        return (ClassDecl)parse(fmt, list(o1, o2, o3), 4);
    }

    public ClassDecl parseDecl(String fmt, Object o1, Object o2, Object o3, Object o4)
    {
        return (ClassDecl)parse(fmt, list(o1, o2, o3, o4), 4);
    }

    public ClassDecl parseDecl(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5)
    {
        return (ClassDecl)parse(fmt, list(o1, o2, o3, o4, o5), 4);
    }

    public ClassDecl parseDecl(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6)
    {
        return (ClassDecl)parse(fmt, list(o1, o2, o3, o4, o5, o6), 4);
    }

    public ClassDecl parseDecl(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, 
            Object o7)
    {
        return (ClassDecl)parse(fmt, list(o1, o2, o3, o4, o5, o6, o7), 4);
    }

    public ClassDecl parseDecl(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, 
            Object o7, Object o8)
    {
        return (ClassDecl)parse(fmt, list(o1, o2, o3, o4, o5, o6, o7, o8), 4);
    }

    public ClassDecl parseDecl(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, 
            Object o7, Object o8, Object o9)
    {
        return (ClassDecl)parse(fmt, list(o1, o2, o3, o4, o5, o6, o7, o8, o9), 4);
    }

    public ClassDecl parseDecl(String fmt, Object os[])
    {
        return (ClassDecl)parse(fmt, list(os), 4);
    }

    public ClassDecl parseDecl(String fmt, List subst)
    {
        return (ClassDecl)parse(fmt, subst, 4);
    }

    public ClassMember parseMember(String fmt)
    {
        return (ClassMember)parse(fmt, list(), 3);
    }

    public ClassMember parseMember(String fmt, Object o1)
    {
        return (ClassMember)parse(fmt, list(o1), 3);
    }

    public ClassMember parseMember(String fmt, Object o1, Object o2)
    {
        return (ClassMember)parse(fmt, list(o1, o2), 3);
    }

    public ClassMember parseMember(String fmt, Object o1, Object o2, Object o3)
    {
        return (ClassMember)parse(fmt, list(o1, o2, o3), 3);
    }

    public ClassMember parseMember(String fmt, Object o1, Object o2, Object o3, Object o4)
    {
        return (ClassMember)parse(fmt, list(o1, o2, o3, o4), 3);
    }

    public ClassMember parseMember(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5)
    {
        return (ClassMember)parse(fmt, list(o1, o2, o3, o4, o5), 3);
    }

    public ClassMember parseMember(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6)
    {
        return (ClassMember)parse(fmt, list(o1, o2, o3, o4, o5, o6), 3);
    }

    public ClassMember parseMember(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, 
            Object o7)
    {
        return (ClassMember)parse(fmt, list(o1, o2, o3, o4, o5, o6, o7), 3);
    }

    public ClassMember parseMember(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, 
            Object o7, Object o8)
    {
        return (ClassMember)parse(fmt, list(o1, o2, o3, o4, o5, o6, o7, o8), 3);
    }

    public ClassMember parseMember(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, 
            Object o7, Object o8, Object o9)
    {
        return (ClassMember)parse(fmt, list(o1, o2, o3, o4, o5, o6, o7, o8, o9), 3);
    }

    public ClassMember parseMember(String fmt, Object os[])
    {
        return (ClassMember)parse(fmt, list(os), 3);
    }

    public ClassMember parseMember(String fmt, List subst)
    {
        return (ClassMember)parse(fmt, subst, 3);
    }

    public Expr parseExpr(String fmt)
    {
        return (Expr)parse(fmt, list(), 0);
    }

    public Expr parseExpr(String fmt, Object o1)
    {
        return (Expr)parse(fmt, list(o1), 0);
    }

    public Expr parseExpr(String fmt, Object o1, Object o2)
    {
        return (Expr)parse(fmt, list(o1, o2), 0);
    }

    public Expr parseExpr(String fmt, Object o1, Object o2, Object o3)
    {
        return (Expr)parse(fmt, list(o1, o2, o3), 0);
    }

    public Expr parseExpr(String fmt, Object o1, Object o2, Object o3, Object o4)
    {
        return (Expr)parse(fmt, list(o1, o2, o3, o4), 0);
    }

    public Expr parseExpr(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5)
    {
        return (Expr)parse(fmt, list(o1, o2, o3, o4, o5), 0);
    }

    public Expr parseExpr(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6)
    {
        return (Expr)parse(fmt, list(o1, o2, o3, o4, o5, o6), 0);
    }

    public Expr parseExpr(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, 
            Object o7)
    {
        return (Expr)parse(fmt, list(o1, o2, o3, o4, o5, o6, o7), 0);
    }

    public Expr parseExpr(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, 
            Object o7, Object o8)
    {
        return (Expr)parse(fmt, list(o1, o2, o3, o4, o5, o6, o7, o8), 0);
    }

    public Expr parseExpr(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, 
            Object o7, Object o8, Object o9)
    {
        return (Expr)parse(fmt, list(o1, o2, o3, o4, o5, o6, o7, o8, o9), 0);
    }

    public Expr parseExpr(String fmt, Object os[])
    {
        return (Expr)parse(fmt, list(os), 0);
    }

    public Expr parseExpr(String fmt, List subst)
    {
        return (Expr)parse(fmt, subst, 0);
    }

    public Stmt parseStmt(String fmt)
    {
        return (Stmt)parse(fmt, list(), 1);
    }

    public Stmt parseStmt(String fmt, Object o1)
    {
        return (Stmt)parse(fmt, list(o1), 1);
    }

    public Stmt parseStmt(String fmt, Object o1, Object o2)
    {
        return (Stmt)parse(fmt, list(o1, o2), 1);
    }

    public Stmt parseStmt(String fmt, Object o1, Object o2, Object o3)
    {
        return (Stmt)parse(fmt, list(o1, o2, o3), 1);
    }

    public Stmt parseStmt(String fmt, Object o1, Object o2, Object o3, Object o4)
    {
        return (Stmt)parse(fmt, list(o1, o2, o3, o4), 1);
    }

    public Stmt parseStmt(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5)
    {
        return (Stmt)parse(fmt, list(o1, o2, o3, o4, o5), 1);
    }

    public Stmt parseStmt(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6)
    {
        return (Stmt)parse(fmt, list(o1, o2, o3, o4, o5, o6), 1);
    }

    public Stmt parseStmt(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, 
            Object o7)
    {
        return (Stmt)parse(fmt, list(o1, o2, o3, o4, o5, o6, o7), 1);
    }

    public Stmt parseStmt(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, 
            Object o7, Object o8)
    {
        return (Stmt)parse(fmt, list(o1, o2, o3, o4, o5, o6, o7, o8), 1);
    }

    public Stmt parseStmt(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, 
            Object o7, Object o8, Object o9)
    {
        return (Stmt)parse(fmt, list(o1, o2, o3, o4, o5, o6, o7, o8, o9), 1);
    }

    public Stmt parseStmt(String fmt, Object os[])
    {
        return (Stmt)parse(fmt, list(os), 1);
    }

    public Stmt parseStmt(String fmt, List subst)
    {
        return (Stmt)parse(fmt, subst, 1);
    }

    public TypeNode parseType(String fmt)
    {
        return (TypeNode)parse(fmt, list(), 2);
    }

    public TypeNode parseType(String fmt, Object o1)
    {
        return (TypeNode)parse(fmt, list(o1), 2);
    }

    public TypeNode parseType(String fmt, Object o1, Object o2)
    {
        return (TypeNode)parse(fmt, list(o1, o2), 2);
    }

    public TypeNode parseType(String fmt, Object o1, Object o2, Object o3)
    {
        return (TypeNode)parse(fmt, list(o1, o2, o3), 2);
    }

    public TypeNode parseType(String fmt, Object o1, Object o2, Object o3, Object o4)
    {
        return (TypeNode)parse(fmt, list(o1, o2, o3, o4), 2);
    }

    public TypeNode parseType(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5)
    {
        return (TypeNode)parse(fmt, list(o1, o2, o3, o4, o5), 2);
    }

    public TypeNode parseType(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6)
    {
        return (TypeNode)parse(fmt, list(o1, o2, o3, o4, o5, o6), 2);
    }

    public TypeNode parseType(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, 
            Object o7)
    {
        return (TypeNode)parse(fmt, list(o1, o2, o3, o4, o5, o6, o7), 2);
    }

    public TypeNode parseType(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, 
            Object o7, Object o8)
    {
        return (TypeNode)parse(fmt, list(o1, o2, o3, o4, o5, o6, o7, o8), 2);
    }

    public TypeNode parseType(String fmt, Object o1, Object o2, Object o3, Object o4, Object o5, Object o6, 
            Object o7, Object o8, Object o9)
    {
        return (TypeNode)parse(fmt, list(o1, o2, o3, o4, o5, o6, o7, o8, o9), 2);
    }

    public TypeNode parseType(String fmt, Object os[])
    {
        return (TypeNode)parse(fmt, list(os), 2);
    }

    public TypeNode parseType(String fmt, List subst)
    {
        return (TypeNode)parse(fmt, subst, 2);
    }

    protected Lexer lexer(String fmt, Position pos, List subst)
    {
        return new Lexer_c(fmt, pos, subst);
    }

    protected QQParser parser(Lexer lexer, TypeSystem ts, NodeFactory nf, ErrorQueue eq)
    {
        return new Grm(lexer, ts, nf, eq);
    }

    protected Node parse(String fmt, List subst, int kind)
    {
        Position pos;
        QQParser grm;
        TypeSystem ts = ext.typeSystem();
        NodeFactory nf = ext.nodeFactory();
        ErrorQueue eq = ext.compiler().errorQueue();
label0:
        do
        {
            Object o;
label1:
            do
            {
                Type t;
                for(ListIterator i = subst.listIterator(); i.hasNext(); i.set(nf.CanonicalTypeNode(t.position(), t)))
                {
                    o = i.next();
                    if(!(o instanceof Type))
                        continue label1;
                    t = (Type)o;
                }

                break label0;
            } while(!(o instanceof List));
            List l = (List)o;
            ListIterator j = l.listIterator();
            while(j.hasNext()) 
            {
                Object p = j.next();
                if(p instanceof Type)
                {
                    Type t = (Type)p;
                    j.set(nf.CanonicalTypeNode(t.position(), t));
                }
            }
        } while(true);
        pos = this.pos;
        if(pos == Position.COMPILER_GENERATED)
            pos = Position.compilerGenerated(3);
        Lexer lexer = lexer(fmt, pos, subst);
        grm = parser(lexer, ts, nf, eq);
        if(Report.should_report("qq", 1))
        {
            Report.report(1, "qq: " + fmt);
            Report.report(1, "subst: " + subst);
        }
        Node n;
        Symbol sym;
        switch(kind)
        {
        case 0: // '\0'
            sym = grm.qq_expr();
            break;

        case 1: // '\001'
            sym = grm.qq_stmt();
            break;

        case 2: // '\002'
            sym = grm.qq_type();
            break;

        case 3: // '\003'
            sym = grm.qq_member();
            break;

        case 4: // '\004'
            sym = grm.qq_decl();
            break;

        case 5: // '\005'
            sym = grm.qq_file();
            break;

        default:
            throw new QQError("bad quasi-quoting kind: " + kind, pos);
        }
        if(sym == null || !(sym.value instanceof Node))
            break MISSING_BLOCK_LABEL_491;
        n = (Node)sym.value;
        if(Report.should_report("qq", 1))
            Report.report(1, "result: " + n);
        return n;
        try
        {
            throw new QQError("Unable to parse: \"" + fmt + "\".", pos);
        }
        catch(IOException e)
        {
            throw new QQError("Unable to parse: \"" + fmt + "\".", pos);
        }
        catch(RuntimeException e)
        {
            throw e;
        }
        catch(Exception e)
        {
            throw new QQError("Unable to parse: \"" + fmt + "\"; " + e.getMessage(), pos);
        }
    }

    protected ExtensionInfo ext;
    protected Position pos;
    protected static final int EXPR = 0;
    protected static final int STMT = 1;
    protected static final int TYPE = 2;
    protected static final int MEMB = 3;
    protected static final int DECL = 4;
    protected static final int FILE = 5;
}

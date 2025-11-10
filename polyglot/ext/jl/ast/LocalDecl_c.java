// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalDecl_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Stmt_c

public class LocalDecl_c extends Stmt_c
    implements LocalDecl
{

    public LocalDecl_c(Position pos, Flags flags, TypeNode type, String name, Expr init)
    {
        super(pos);
        this.flags = flags;
        this.type = type;
        this.name = name;
        this.init = init;
    }

    public Type declType()
    {
        return type.type();
    }

    public Flags flags()
    {
        return flags;
    }

    public LocalDecl flags(Flags flags)
    {
        LocalDecl_c n = (LocalDecl_c)copy();
        n.flags = flags;
        return n;
    }

    public TypeNode type()
    {
        return type;
    }

    public LocalDecl type(TypeNode type)
    {
        if(type == this.type)
        {
            return this;
        } else
        {
            LocalDecl_c n = (LocalDecl_c)copy();
            n.type = type;
            return n;
        }
    }

    public String name()
    {
        return name;
    }

    public LocalDecl name(String name)
    {
        if(name.equals(this.name))
        {
            return this;
        } else
        {
            LocalDecl_c n = (LocalDecl_c)copy();
            n.name = name;
            return n;
        }
    }

    public Expr init()
    {
        return init;
    }

    public LocalDecl init(Expr init)
    {
        if(init == this.init)
        {
            return this;
        } else
        {
            LocalDecl_c n = (LocalDecl_c)copy();
            n.init = init;
            return n;
        }
    }

    public LocalDecl localInstance(LocalInstance li)
    {
        if(li == this.li)
        {
            return this;
        } else
        {
            LocalDecl_c n = (LocalDecl_c)copy();
            n.li = li;
            return n;
        }
    }

    public LocalInstance localInstance()
    {
        return li;
    }

    protected LocalDecl_c reconstruct(TypeNode type, Expr init)
    {
        if(this.type != type || this.init != init)
        {
            LocalDecl_c n = (LocalDecl_c)copy();
            n.type = type;
            n.init = init;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        TypeNode type = (TypeNode)visitChild(this.type, v);
        Expr init = (Expr)visitChild(this.init, v);
        return reconstruct(type, init);
    }

    public Context enterScope(Node child, Context c)
    {
        if(child == init)
            c.addVariable(li);
        return super.enterScope(child, c);
    }

    public void addDecls(Context c)
    {
        c.addVariable(li);
    }

    public Node buildTypes(TypeBuilder tb)
        throws SemanticException
    {
        LocalDecl_c n = (LocalDecl_c)super.buildTypes(tb);
        TypeSystem ts = tb.typeSystem();
        LocalInstance li = ts.localInstance(position(), Flags.NONE, ts.unknownType(position()), name());
        return n.localInstance(li);
    }

    public Node disambiguate(AmbiguityRemover ar)
        throws SemanticException
    {
        TypeSystem ts = ar.typeSystem();
        LocalInstance li = ts.localInstance(position(), flags(), declType(), name());
        return localInstance(li);
    }

    public NodeVisitor typeCheckEnter(TypeChecker tc)
        throws SemanticException
    {
        Context c = tc.context();
        LocalInstance outerLocal = null;
        try
        {
            outerLocal = c.findLocal(li.name());
        }
        catch(SemanticException e) { }
        if(outerLocal != null && c.isLocal(li.name()))
            throw new SemanticException("Local variable \"" + name + "\" multiply defined.  " + "Previous definition at " + outerLocal.position() + ".", position());
        else
            return super.typeCheckEnter(tc);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        LocalInstance li = this.li;
        if(li.flags().isFinal() && init() != null && init().isConstant())
        {
            Object value = init().constantValue();
            li = li.constantValue(value);
        }
        try
        {
            ts.checkLocalFlags(flags);
        }
        catch(SemanticException e)
        {
            throw new SemanticException(e.getMessage(), position());
        }
        if(init != null)
            if(init instanceof ArrayInit)
                ((ArrayInit)init).typeCheckElements(type.type());
            else
            if(!ts.isImplicitCastValid(init.type(), type.type()) && !ts.equals(init.type(), type.type()) && !ts.numericConversionValid(type.type(), init.constantValue()))
                throw new SemanticException("The type of the variable initializer \"" + init.type() + "\" does not match that of " + "the declaration \"" + type.type() + "\".", init.position());
        return localInstance(li);
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        if(child == init)
        {
            TypeSystem ts = av.typeSystem();
            if(ts.numericConversionValid(type.type(), child.constantValue()))
                return child.type();
            else
                return type.type();
        } else
        {
            return child.type();
        }
    }

    public String toString()
    {
        return flags.translate() + type + " " + name + (init == null ? "" : " = " + init) + ";";
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        boolean printSemi = tr.appendSemicolon(true);
        boolean printType = tr.printType(true);
        w.write(flags.translate());
        if(printType)
        {
            print(type, w, tr);
            w.write(" ");
        }
        w.write(name);
        if(init != null)
        {
            w.write(" =");
            w.allowBreak(2, " ");
            print(init, w, tr);
        }
        if(printSemi)
            w.write(";");
        tr.printType(printType);
        tr.appendSemicolon(printSemi);
    }

    public void dump(CodeWriter w)
    {
        super.dump(w);
        if(li != null)
        {
            w.allowBreak(4, " ");
            w.begin(0);
            w.write("(instance " + li + ")");
            w.end();
        }
        w.allowBreak(4, " ");
        w.begin(0);
        w.write("(name " + name + ")");
        w.end();
    }

    public Term entry()
    {
        if(init() != null)
            return init().entry();
        else
            return this;
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        if(init() != null)
            v.visitCFG(init(), this);
        return succs;
    }

    protected Flags flags;
    protected TypeNode type;
    protected String name;
    protected Expr init;
    protected LocalInstance li;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Node_c.java

package polyglot.ext.jl.ast;

import java.util.*;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

public abstract class Node_c
    implements Node
{

    public Node_c(Position pos)
    {
        position = pos;
    }

    public void init(Node node)
    {
        if(node != this)
            throw new InternalCompilerError("Cannot use a Node as a delegate or extension.");
        else
            return;
    }

    public Node node()
    {
        return this;
    }

    public JL del()
    {
        return ((JL) (del == null ? this : del));
    }

    public Node del(JL del)
    {
        if(this.del == del)
            return this;
        JL old = this.del;
        this.del = null;
        Node_c n = (Node_c)copy();
        n.del = del == this ? null : del;
        if(n.del != null)
            n.del.init(n);
        this.del = old;
        return n;
    }

    public Ext ext(int n)
    {
        if(n < 1)
            throw new InternalCompilerError("n must be >= 1");
        if(n == 1)
            return ext();
        else
            return ext(n - 1).ext();
    }

    public Node ext(int n, Ext ext)
    {
        if(n < 1)
            throw new InternalCompilerError("n must be >= 1");
        if(n == 1)
            return ext(ext);
        Ext prev = ext(n - 1);
        if(prev == null)
            throw new InternalCompilerError("cannot set the nth extension if there is no (n-1)st extension");
        else
            return ext(n - 1, prev.ext(ext));
    }

    public Ext ext()
    {
        return ext;
    }

    public Node ext(Ext ext)
    {
        if(this.ext == ext)
            return this;
        Ext old = this.ext;
        this.ext = null;
        Node_c n = (Node_c)copy();
        n.ext = ext;
        if(n.ext != null)
            n.ext.init(n);
        this.ext = old;
        return n;
    }

    public Object copy()
    {
        Node_c n;
        n = (Node_c)super.clone();
        if(del != null)
        {
            n.del = (JL)del.copy();
            n.del.init(n);
        }
        if(ext != null)
        {
            n.ext = (Ext)ext.copy();
            n.ext.init(n);
        }
        return n;
        CloneNotSupportedException e;
        e;
        throw new InternalCompilerError("Java clone() weirdness.");
    }

    public Position position()
    {
        return position;
    }

    public Node position(Position position)
    {
        Node_c n = (Node_c)copy();
        n.position = position;
        return n;
    }

    public Node visitChild(Node n, NodeVisitor v)
    {
        if(n == null)
            return null;
        else
            return v.visitEdge(this, n);
    }

    public Node visit(NodeVisitor v)
    {
        return v.visitEdge(null, this);
    }

    public Node visitEdge(Node parent, NodeVisitor v)
    {
        Node n = v.override(parent, this);
        if(n == null)
        {
            NodeVisitor v_ = v.enter(parent, this);
            if(v_ == null)
                throw new InternalCompilerError("NodeVisitor.enter() returned null.");
            n = del().visitChildren(v_);
            if(n == null)
                throw new InternalCompilerError("Node_c.visitChildren() returned null.");
            n = v.leave(parent, this, n, v_);
            if(n == null)
                throw new InternalCompilerError("NodeVisitor.leave() returned null.");
        }
        return n;
    }

    public List visitList(List l, NodeVisitor v)
    {
        if(l == null)
            return null;
        List result = l;
        List vl = new ArrayList(l.size());
        Node m;
        for(Iterator i = l.iterator(); i.hasNext(); vl.add(m))
        {
            Node n = (Node)i.next();
            m = visitChild(n, v);
            if(n != m)
                result = vl;
        }

        return result;
    }

    public Node visitChildren(NodeVisitor v)
    {
        return this;
    }

    public Context enterScope(Context c)
    {
        return c;
    }

    public Context enterScope(Node child, Context c)
    {
        return child.del().enterScope(c);
    }

    public void addDecls(Context context)
    {
    }

    public Node buildTypesOverride(TypeBuilder tb)
        throws SemanticException
    {
        return null;
    }

    public NodeVisitor buildTypesEnter(TypeBuilder tb)
        throws SemanticException
    {
        return tb;
    }

    public Node buildTypes(TypeBuilder tb)
        throws SemanticException
    {
        return this;
    }

    public Node disambiguateOverride(AmbiguityRemover ar)
        throws SemanticException
    {
        return null;
    }

    public NodeVisitor disambiguateEnter(AmbiguityRemover ar)
        throws SemanticException
    {
        return ar;
    }

    public Node disambiguate(AmbiguityRemover ar)
        throws SemanticException
    {
        return this;
    }

    public Node addMembersOverride(AddMemberVisitor am)
        throws SemanticException
    {
        return null;
    }

    public NodeVisitor addMembersEnter(AddMemberVisitor am)
        throws SemanticException
    {
        return am;
    }

    public Node addMembers(AddMemberVisitor am)
        throws SemanticException
    {
        return this;
    }

    public Node typeCheckOverride(TypeChecker tc)
        throws SemanticException
    {
        return null;
    }

    public NodeVisitor typeCheckEnter(TypeChecker tc)
        throws SemanticException
    {
        return tc;
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        return this;
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        return child.type();
    }

    public Node exceptionCheckOverride(ExceptionChecker ec)
        throws SemanticException
    {
        return null;
    }

    public NodeVisitor exceptionCheckEnter(ExceptionChecker ec)
        throws SemanticException
    {
        return ec.push();
    }

    public Node exceptionCheck(ExceptionChecker ec)
        throws SemanticException
    {
        List l = del().throwTypes(ec.typeSystem());
        for(Iterator i = l.iterator(); i.hasNext(); ec.throwsException((Type)i.next(), position()));
        return this;
    }

    public List throwTypes(TypeSystem ts)
    {
        return Collections.EMPTY_LIST;
    }

    public void prettyPrint(CodeWriter codewriter, PrettyPrinter prettyprinter)
    {
    }

    public void printBlock(Node n, CodeWriter w, PrettyPrinter pp)
    {
        w.begin(0);
        print(n, w, pp);
        w.end();
    }

    public void printSubStmt(Stmt stmt, CodeWriter w, PrettyPrinter pp)
    {
        if(stmt instanceof Block)
        {
            w.write(" ");
            print(stmt, w, pp);
        } else
        {
            w.allowBreak(4, " ");
            printBlock(stmt, w, pp);
        }
    }

    public void print(Node child, CodeWriter w, PrettyPrinter pp)
    {
        pp.print(this, child, w);
    }

    public void translate(CodeWriter w, Translator tr)
    {
        del().prettyPrint(w, tr);
    }

    public void dump(CodeWriter w)
    {
        w.write(StringUtil.getShortNameComponent(getClass().getName()));
        w.allowBreak(4, " ");
        w.begin(0);
        w.write("(del " + del() + ")");
        w.end();
        w.allowBreak(4, " ");
        w.begin(0);
        w.write("(ext ");
        if(ext() == null)
            w.write("null");
        else
            ext().dump(w);
        w.write(")");
        w.end();
        w.allowBreak(4, " ");
        w.begin(0);
        w.write("(position " + (position == null ? "UNKNOWN" : position.toString()) + ")");
        w.end();
    }

    public String toString()
    {
        return getClass().getName();
    }

    protected Position position;
    protected JL del;
    protected Ext ext;
}

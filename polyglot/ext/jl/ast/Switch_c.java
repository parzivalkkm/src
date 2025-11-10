// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Switch_c.java

package polyglot.ext.jl.ast;

import java.util.*;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Stmt_c

public class Switch_c extends Stmt_c
    implements Switch
{

    public Switch_c(Position pos, Expr expr, List elements)
    {
        super(pos);
        this.expr = expr;
        this.elements = TypedList.copyAndCheck(elements, polyglot.ast.SwitchElement.class, true);
    }

    public Expr expr()
    {
        return expr;
    }

    public Switch expr(Expr expr)
    {
        Switch_c n = (Switch_c)copy();
        n.expr = expr;
        return n;
    }

    public List elements()
    {
        return Collections.unmodifiableList(elements);
    }

    public Switch elements(List elements)
    {
        Switch_c n = (Switch_c)copy();
        n.elements = TypedList.copyAndCheck(elements, polyglot.ast.SwitchElement.class, true);
        return n;
    }

    protected Switch_c reconstruct(Expr expr, List elements)
    {
        if(expr != this.expr || !CollectionUtil.equals(elements, this.elements))
        {
            Switch_c n = (Switch_c)copy();
            n.expr = expr;
            n.elements = TypedList.copyAndCheck(elements, polyglot.ast.SwitchElement.class, true);
            return n;
        } else
        {
            return this;
        }
    }

    public Context enterScope(Context c)
    {
        return c.pushBlock();
    }

    public Node visitChildren(NodeVisitor v)
    {
        Expr expr = (Expr)visitChild(this.expr, v);
        List elements = visitList(this.elements, v);
        return reconstruct(expr, elements);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        if(!ts.isImplicitCastValid(expr.type(), ts.Int()))
            throw new SemanticException("Switch index must be an integer.", position());
        Collection labels = new HashSet();
        Iterator i = elements.iterator();
        do
        {
            if(!i.hasNext())
                break;
            SwitchElement s = (SwitchElement)i.next();
            if(!(s instanceof Case))
                continue;
            Case c = (Case)s;
            Object key;
            String str;
            if(c.isDefault())
            {
                key = "default";
                str = "default";
            } else
            {
                if(!c.expr().isConstant())
                    continue;
                key = new Long(c.value());
                str = c.expr().toString() + " (" + c.value() + ")";
            }
            if(labels.contains(key))
                throw new SemanticException("Duplicate case label: " + str + ".", c.position());
            labels.add(key);
        } while(true);
        return this;
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        TypeSystem ts = av.typeSystem();
        if(child == expr)
            return ts.Int();
        else
            return child.type();
    }

    public String toString()
    {
        return "switch (" + expr + ") { ... }";
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write("switch (");
        printBlock(expr, w, tr);
        w.write(") {");
        w.allowBreak(4, " ");
        w.begin(0);
        boolean lastWasCase = false;
        boolean first = true;
        for(Iterator i = elements.iterator(); i.hasNext();)
        {
            SwitchElement s = (SwitchElement)i.next();
            if(s instanceof Case)
            {
                if(lastWasCase)
                    w.newline(0);
                else
                if(!first)
                    w.allowBreak(0, " ");
                printBlock(s, w, tr);
                lastWasCase = true;
            } else
            {
                w.allowBreak(4, " ");
                print(s, w, tr);
                lastWasCase = false;
            }
            first = false;
        }

        w.end();
        w.allowBreak(0, " ");
        w.write("}");
    }

    public Term entry()
    {
        return expr.entry();
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        SwitchElement prev = null;
        List cases = new LinkedList();
        boolean hasDefault = false;
        Iterator i = elements.iterator();
        do
        {
            if(!i.hasNext())
                break;
            SwitchElement s = (SwitchElement)i.next();
            if(s instanceof Case)
            {
                cases.add(s.entry());
                if(((Case)s).expr() == null)
                    hasDefault = true;
            }
        } while(true);
        if(!hasDefault)
            cases.add(this);
        v.visitCFG(expr, FlowGraph.EDGE_KEY_OTHER, cases);
        v.push(this).visitCFGList(elements, this);
        return succs;
    }

    protected Expr expr;
    protected List elements;
}

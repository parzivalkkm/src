// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Field_c.java

package polyglot.ext.jl.ast;

import java.util.Collections;
import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Expr_c

public class Field_c extends Expr_c
    implements Field
{

    public Field_c(Position pos, Receiver target, String name)
    {
        super(pos);
        this.target = target;
        this.name = name;
        targetImplicit = false;
        if(target == null)
            throw new InternalCompilerError("Cannot create a field with a null target.  Use AmbExpr or prefix with the appropriate type node or this.");
        else
            return;
    }

    public Precedence precedence()
    {
        return Precedence.LITERAL;
    }

    public Receiver target()
    {
        return target;
    }

    public Field target(Receiver target)
    {
        Field_c n = (Field_c)copy();
        n.target = target;
        return n;
    }

    public String name()
    {
        return name;
    }

    public Field name(String name)
    {
        Field_c n = (Field_c)copy();
        n.name = name;
        return n;
    }

    public Flags flags()
    {
        return fi.flags();
    }

    public FieldInstance fieldInstance()
    {
        return fi;
    }

    public Field fieldInstance(FieldInstance fi)
    {
        Field_c n = (Field_c)copy();
        n.fi = fi;
        return n;
    }

    public boolean isTargetImplicit()
    {
        return targetImplicit;
    }

    public Field targetImplicit(boolean implicit)
    {
        Field_c n = (Field_c)copy();
        n.targetImplicit = implicit;
        return n;
    }

    protected Field_c reconstruct(Receiver target)
    {
        if(target != this.target)
        {
            Field_c n = (Field_c)copy();
            n.target = target;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        Receiver target = (Receiver)visitChild(this.target, v);
        return reconstruct(target);
    }

    public Node buildTypes(TypeBuilder tb)
        throws SemanticException
    {
        Field_c n = (Field_c)super.buildTypes(tb);
        TypeSystem ts = tb.typeSystem();
        FieldInstance fi = ts.fieldInstance(position(), ts.Object(), Flags.NONE, ts.unknownType(position()), name);
        return n.fieldInstance(fi);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        Context c = tc.context();
        TypeSystem ts = tc.typeSystem();
        if(!target.type().isReference())
            throw new SemanticException("Cannot access field \"" + name + "\" " + ((target instanceof Expr) ? "on an expression " : "") + "of non-reference type \"" + target.type() + "\".", target.position());
        FieldInstance fi = ts.findField(target.type().toReference(), name, c.currentClass());
        if(fi == null)
        {
            throw new InternalCompilerError("Cannot access field on node of type " + target.getClass().getName() + ".");
        } else
        {
            Field_c f = (Field_c)fieldInstance(fi).type(fi.type());
            f.checkConsistency(c);
            return f;
        }
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        if(child == target)
            return fi.container();
        else
            return child.type();
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        if(!targetImplicit)
        {
            if(target instanceof Expr)
                printSubExpr((Expr)target, w, tr);
            else
            if((target instanceof TypeNode) || (target instanceof AmbReceiver))
                print(target, w, tr);
            w.write(".");
        }
        w.write(name);
    }

    public void dump(CodeWriter w)
    {
        super.dump(w);
        w.allowBreak(4, " ");
        w.begin(0);
        w.write("(name \"" + name + "\")");
        w.end();
    }

    public Term entry()
    {
        if(target instanceof Expr)
            return ((Expr)target).entry();
        else
            return this;
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        if(target instanceof Expr)
            v.visitCFG((Expr)target, this);
        return succs;
    }

    public String toString()
    {
        return (target == null || targetImplicit ? "" : target + ".") + name;
    }

    public List throwTypes(TypeSystem ts)
    {
        if((target instanceof Expr) && !(target instanceof Special))
            return Collections.singletonList(ts.NullPointerException());
        else
            return Collections.EMPTY_LIST;
    }

    public boolean isConstant()
    {
        if(fi != null && ((target instanceof TypeNode) || (target instanceof Special) && targetImplicit))
            return fi.isConstant();
        else
            return false;
    }

    public Object constantValue()
    {
        if(isConstant())
            return fi.constantValue();
        else
            return null;
    }

    protected void checkConsistency(Context c)
    {
        if(targetImplicit)
        {
            polyglot.types.VarInstance vi = c.findVariableSilent(name);
            if(vi instanceof FieldInstance)
            {
                FieldInstance rfi = (FieldInstance)vi;
                if(c.typeSystem().equals(rfi, fi))
                    return;
            }
            throw new InternalCompilerError("Field " + this + " has an " + "implicit target, but the name " + name + " resolves to " + vi + " instead of " + target, position());
        } else
        {
            return;
        }
    }

    protected Receiver target;
    protected String name;
    protected FieldInstance fi;
    protected boolean targetImplicit;
}

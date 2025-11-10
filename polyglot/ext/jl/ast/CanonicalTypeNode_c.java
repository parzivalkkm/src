// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CanonicalTypeNode_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.CanonicalTypeNode;
import polyglot.ast.Node;
import polyglot.main.Options;
import polyglot.types.*;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            TypeNode_c

public class CanonicalTypeNode_c extends TypeNode_c
    implements CanonicalTypeNode
{

    public CanonicalTypeNode_c(Position pos, Type type)
    {
        super(pos);
        this.type = type;
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        if(type == null)
            w.write("<unknown-type>");
        else
            w.write(Translator.cScope(type.toString()));
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        if(type.isClass())
        {
            ClassType ct = type.toClass();
            if((ct.isTopLevel() || ct.isMember()) && !ts.classAccessible(ct, tc.context()))
                throw new SemanticException("Cannot access class \"" + ct + "\" from the body of \"" + tc.context().currentClass() + "\".", position());
        }
        return this;
    }

    public void translate(CodeWriter w, Translator tr)
    {
        TypeSystem ts = tr.typeSystem();
        if(tr.outerClass() != null)
            w.write(type.translate(ts.classContextResolver(tr.outerClass())));
        else
        if(Options.global.fully_qualified_names)
            w.write(type.translate(null));
        else
            w.write(type.translate(tr.context()));
    }

    public String toString()
    {
        if(type == null)
            return "<unknown-type>";
        else
            return type.toString();
    }

    public void dump(CodeWriter w)
    {
        super.dump(w);
        w.allowBreak(4, " ");
        w.begin(0);
        w.write("(type " + type + ")");
        w.end();
    }
}

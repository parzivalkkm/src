// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Context_c.java

package polyglot.ext.jl.types;

import java.util.*;
import polyglot.main.Report;
import polyglot.types.*;
import polyglot.util.*;

public class Context_c
    implements Context
{
    public static class Kind extends Enum
    {

        public Kind(String name)
        {
            super(name);
        }
    }


    public Context_c(TypeSystem ts)
    {
        this.ts = ts;
        outer = null;
        kind = OUTER;
    }

    public boolean isBlock()
    {
        return kind == BLOCK;
    }

    public boolean isClass()
    {
        return kind == CLASS;
    }

    public boolean isCode()
    {
        return kind == CODE;
    }

    public boolean isOuter()
    {
        return kind == OUTER;
    }

    public boolean isSource()
    {
        return kind == SOURCE;
    }

    public TypeSystem typeSystem()
    {
        return ts;
    }

    public Object copy()
    {
        return super.clone();
        CloneNotSupportedException e;
        e;
        throw new InternalCompilerError("Java clone() weirdness.");
    }

    protected Context_c push()
    {
        Context_c v = (Context_c)copy();
        v.outer = this;
        v.types = null;
        v.vars = null;
        return v;
    }

    public Resolver outerResolver()
    {
        if(it != null)
            return it;
        else
            return ts.systemResolver();
    }

    public ImportTable importTable()
    {
        return it;
    }

    public Package package_()
    {
        return importTable().package_();
    }

    public boolean isLocal(String name)
    {
        if(isClass())
            return false;
        if((isBlock() || isCode()) && (findVariableInThisScope(name) != null || findInThisScope(name) != null))
            return true;
        if(outer == null)
            return false;
        else
            return outer.isLocal(name);
    }

    public MethodInstance findMethod(String name, List argTypes)
        throws SemanticException
    {
        if(Report.should_report(TOPICS, 3))
            Report.report(3, "find-method " + name + argTypes + " in " + this);
        if(currentClass() != null && ts.hasMethodNamed(currentClass(), name))
        {
            if(Report.should_report(TOPICS, 3))
                Report.report(3, "find-method " + name + argTypes + " -> " + currentClass());
            return ts.findMethod(currentClass(), name, argTypes, currentClass());
        }
        if(outer != null)
            return outer.findMethod(name, argTypes);
        else
            throw new SemanticException("Method " + name + " not found.");
    }

    public LocalInstance findLocal(String name)
        throws SemanticException
    {
        VarInstance vi = findVariableSilent(name);
        if(vi instanceof LocalInstance)
            return (LocalInstance)vi;
        else
            throw new SemanticException("Local " + name + " not found.");
    }

    public ClassType findFieldScope(String name)
        throws SemanticException
    {
        if(Report.should_report(TOPICS, 3))
            Report.report(3, "find-field-scope " + name + " in " + this);
        VarInstance vi = findVariableInThisScope(name);
        if(vi instanceof FieldInstance)
        {
            if(Report.should_report(TOPICS, 3))
                Report.report(3, "find-field-scope " + name + " in " + vi);
            return type;
        }
        if(vi == null && outer != null)
            return outer.findFieldScope(name);
        else
            throw new SemanticException("Field " + name + " not found.");
    }

    public ClassType findMethodScope(String name)
        throws SemanticException
    {
        if(Report.should_report(TOPICS, 3))
            Report.report(3, "find-method-scope " + name + " in " + this);
        if(currentClass() != null && ts.hasMethodNamed(currentClass(), name))
        {
            if(Report.should_report(TOPICS, 3))
                Report.report(3, "find-method-scope " + name + " -> " + currentClass());
            return currentClass();
        }
        if(outer != null)
            return outer.findMethodScope(name);
        else
            throw new SemanticException("Method " + name + " not found.");
    }

    public FieldInstance findField(String name)
        throws SemanticException
    {
        VarInstance vi = findVariableSilent(name);
        if(vi instanceof FieldInstance)
        {
            FieldInstance fi = (FieldInstance)vi;
            if(!ts.isAccessible(fi, this))
                throw new SemanticException("Field " + name + " not accessible.");
            if(Report.should_report(TOPICS, 3))
                Report.report(3, "find-field " + name + " -> " + fi);
            return fi;
        } else
        {
            throw new NoMemberException(3, "Field " + name + " not found.");
        }
    }

    public VarInstance findVariable(String name)
        throws SemanticException
    {
        VarInstance vi = findVariableSilent(name);
        if(vi != null)
        {
            if(Report.should_report(TOPICS, 3))
                Report.report(3, "find-var " + name + " -> " + vi);
            return vi;
        } else
        {
            throw new SemanticException("Variable " + name + " not found.");
        }
    }

    public VarInstance findVariableSilent(String name)
    {
        if(Report.should_report(TOPICS, 3))
            Report.report(3, "find-var " + name + " in " + this);
        VarInstance vi = findVariableInThisScope(name);
        if(vi != null)
        {
            if(Report.should_report(TOPICS, 3))
                Report.report(3, "find-var " + name + " -> " + vi);
            return vi;
        }
        if(outer != null)
            return outer.findVariableSilent(name);
        else
            return null;
    }

    protected String mapsToString()
    {
        return "types=" + types + " vars=" + vars;
    }

    public String toString()
    {
        return "(" + kind + " " + mapsToString() + " " + outer + ")";
    }

    public Context pop()
    {
        return outer;
    }

    public Named find(String name)
        throws SemanticException
    {
        if(Report.should_report(TOPICS, 3))
            Report.report(3, "find-type " + name + " in " + this);
        if(isOuter())
            return outerResolver().find(name);
        if(isSource())
            return it.find(name);
        Named type = findInThisScope(name);
        if(type != null)
        {
            if(Report.should_report(TOPICS, 3))
                Report.report(3, "find " + name + " -> " + type);
            return type;
        }
        if(outer != null)
            return outer.find(name);
        else
            throw new SemanticException("Type " + name + " not found.");
    }

    public Context pushSource(ImportTable it)
    {
        Context_c v = push();
        v.kind = SOURCE;
        v.it = it;
        v.inCode = false;
        v.staticContext = false;
        return v;
    }

    public Context pushClass(ParsedClassType classScope, ClassType type)
    {
        if(Report.should_report(TOPICS, 4))
            Report.report(4, "push class " + classScope + " " + classScope.position());
        Context_c v = push();
        v.kind = CLASS;
        v.scope = classScope;
        v.type = type;
        v.inCode = false;
        v.staticContext = false;
        if(!type.isAnonymous())
            v.addNamed(type);
        return v;
    }

    public Context pushBlock()
    {
        if(Report.should_report(TOPICS, 4))
            Report.report(4, "push block");
        Context_c v = push();
        v.kind = BLOCK;
        return v;
    }

    public Context pushStatic()
    {
        if(Report.should_report(TOPICS, 4))
            Report.report(4, "push static");
        Context_c v = push();
        v.staticContext = true;
        return v;
    }

    public Context pushCode(CodeInstance ci)
    {
        if(Report.should_report(TOPICS, 4))
            Report.report(4, "push code " + ci + " " + ci.position());
        Context_c v = push();
        v.kind = CODE;
        v.code = ci;
        v.inCode = true;
        v.staticContext = ci.flags().isStatic();
        return v;
    }

    public CodeInstance currentCode()
    {
        return code;
    }

    public boolean inCode()
    {
        return inCode;
    }

    public boolean inStaticContext()
    {
        return staticContext;
    }

    public ClassType currentClass()
    {
        return type;
    }

    public ParsedClassType currentClassScope()
    {
        return scope;
    }

    public void addVariable(VarInstance vi)
    {
        if(Report.should_report(TOPICS, 3))
            Report.report(3, "Adding " + vi + " to context.");
        addVariableToThisScope(vi);
    }

    /**
     * @deprecated Method addMethod is deprecated
     */

    public void addMethod(MethodInstance mi)
    {
        if(Report.should_report(TOPICS, 3))
            Report.report(3, "Adding " + mi + " to context.");
    }

    public void addNamed(Named t)
    {
        if(Report.should_report(TOPICS, 3))
            Report.report(3, "Adding type " + t + " to context.");
        addNamedToThisScope(t);
    }

    public Named findInThisScope(String name)
    {
        Named t;
        t = null;
        if(types != null)
            t = (Named)types.get(name);
        if(t != null || !isClass())
            break MISSING_BLOCK_LABEL_87;
        if(!type.isAnonymous() && type.name().equals(name))
            return type;
        return ts.findMemberClass(type, name, type);
        SemanticException e;
        e;
        return t;
    }

    public void addNamedToThisScope(Named type)
    {
        if(types == null)
            types = new HashMap();
        types.put(type.name(), type);
    }

    public ClassType findMethodContainerInThisScope(String name)
    {
        if(isClass() && ts.hasMethodNamed(currentClass(), name))
            return type;
        else
            return null;
    }

    public VarInstance findVariableInThisScope(String name)
    {
        VarInstance vi;
        vi = null;
        if(vars != null)
            vi = (VarInstance)vars.get(name);
        if(vi != null || !isClass())
            break MISSING_BLOCK_LABEL_56;
        return ts.findField(type, name, type);
        SemanticException e;
        e;
        return null;
        return vi;
    }

    public void addVariableToThisScope(VarInstance var)
    {
        if(vars == null)
            vars = new HashMap();
        vars.put(var.name(), var);
    }

    protected Context outer;
    protected TypeSystem ts;
    public static final Kind BLOCK = new Kind("block");
    public static final Kind CLASS = new Kind("class");
    public static final Kind CODE = new Kind("code");
    public static final Kind OUTER = new Kind("outer");
    public static final Kind SOURCE = new Kind("source");
    protected ImportTable it;
    protected Kind kind;
    protected ClassType type;
    protected ParsedClassType scope;
    protected CodeInstance code;
    protected Map types;
    protected Map vars;
    protected boolean inCode;
    protected boolean staticContext;
    private static final Collection TOPICS = CollectionUtil.list("types", "context");

}

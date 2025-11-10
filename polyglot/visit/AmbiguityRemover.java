// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AmbiguityRemover.java

package polyglot.visit;

import java.util.*;
import polyglot.ast.*;
import polyglot.frontend.ExtensionInfo;
import polyglot.frontend.Job;
import polyglot.main.Report;
import polyglot.types.*;
import polyglot.util.Enum;

// Referenced classes of package polyglot.visit:
//            ContextVisitor, NodeVisitor

public class AmbiguityRemover extends ContextVisitor
{
    public static class Kind extends Enum
    {

        protected Kind(String name)
        {
            super(name);
        }
    }


    public AmbiguityRemover(Job job, TypeSystem ts, NodeFactory nf, Kind kind)
    {
        super(job, ts, nf);
        this.kind = kind;
    }

    public Kind kind()
    {
        return kind;
    }

    protected NodeVisitor enterCall(Node n)
        throws SemanticException
    {
        if(Report.should_report("visit", 2))
            Report.report(2, ">> " + kind + "::enter " + n);
        NodeVisitor v = n.del().disambiguateEnter(this);
        if(Report.should_report("visit", 2))
            Report.report(2, "<< " + kind + "::enter " + n + " -> " + v);
        return v;
    }

    protected Node leaveCall(Node old, Node n, NodeVisitor v)
        throws SemanticException
    {
        if(Report.should_report("visit", 2))
            Report.report(2, ">> " + kind + "::leave " + n);
        Node m = n.del().disambiguate((AmbiguityRemover)v);
        if(Report.should_report("visit", 2))
            Report.report(2, "<< " + kind + "::leave " + n + " -> " + m);
        return m;
    }

    public void addSuperDependencies(ClassType ct)
    {
        Set seen = new HashSet();
        Stack s = new Stack();
        s.push(ct);
        do
        {
            if(s.isEmpty())
                break;
            Type t = (Type)s.pop();
            if(t.isClass())
            {
                ClassType classt = t.toClass();
                if(!seen.contains(classt))
                {
                    seen.add(classt);
                    if(classt instanceof ParsedClassType)
                        job().extensionInfo().addDependencyToCurrentJob(((ParsedClassType)classt).fromSource());
                    for(Iterator i = classt.interfaces().iterator(); i.hasNext(); s.push(i.next()));
                    if(classt.superType() != null)
                        s.push(classt.superType());
                }
            }
        } while(true);
    }

    public String toString()
    {
        return super.toString() + "(" + kind + ")";
    }

    public static final Kind SUPER = new Kind("disam-super");
    public static final Kind SIGNATURES = new Kind("disam-sigs");
    public static final Kind FIELDS = new Kind("disam-fields");
    public static final Kind ALL = new Kind("disam-all");
    protected Kind kind;

}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Translator.java

package polyglot.visit;

import java.io.*;
import java.util.*;
import polyglot.ast.*;
import polyglot.frontend.*;
import polyglot.main.Options;
import polyglot.types.*;
import polyglot.util.*;

// Referenced classes of package polyglot.visit:
//            PrettyPrinter, HeaderTranslator

public class Translator extends PrettyPrinter
    implements Copy
{

    public static HashMap getFileNames()
    {
        return createdFiles;
    }

    public Translator(Job job, TypeSystem ts, NodeFactory nf, TargetFactory tf)
    {
        outerClass = null;
        this.job = job;
        this.nf = nf;
        this.tf = tf;
        this.ts = ts;
        context = job.context();
        if(context == null)
            context = ts.createContext();
    }

    public Job job()
    {
        return job;
    }

    public Translator context(Context c)
    {
        if(c == context)
        {
            return this;
        } else
        {
            Translator tr = (Translator)copy();
            tr.context = c;
            return tr;
        }
    }

    public Object copy()
    {
        return super.clone();
        CloneNotSupportedException e;
        e;
        throw new InternalCompilerError("Java clone() weirdness.");
    }

    public HeaderTranslator headerContext(Context c)
    {
        HeaderTranslator ht = new HeaderTranslator(this);
        ht.context = c;
        return ht;
    }

    public ClassType outerClass()
    {
        return outerClass;
    }

    public void setOuterClass(ClassType ct)
    {
        outerClass = ct;
    }

    public TypeSystem typeSystem()
    {
        return ts;
    }

    public Context context()
    {
        return context;
    }

    public NodeFactory nodeFactory()
    {
        return nf;
    }

    public TargetFactory targetFactory()
    {
        return tf;
    }

    public void print(Node parent, Node child, CodeWriter w)
    {
        Translator tr;
        if(parent != null)
        {
            Context c = parent.del().enterScope(child, context);
            tr = context(c);
        } else
        {
            Context c = child.del().enterScope(context);
            tr = context(c);
        }
        child.del().translate(w, tr);
        if(parent != null)
            parent.addDecls(context);
    }

    public boolean translate(Node ast)
    {
        if(ast instanceof SourceFile)
        {
            SourceFile sfn = (SourceFile)ast;
            return translateSource(sfn);
        }
        if(ast instanceof SourceCollection)
        {
            SourceCollection sc = (SourceCollection)ast;
            boolean okay = true;
            for(Iterator i = sc.sources().iterator(); i.hasNext();)
            {
                SourceFile sfn = (SourceFile)i.next();
                okay &= translateSource(sfn);
            }

            return okay;
        } else
        {
            throw new InternalCompilerError("AST root must be a SourceFile; found a " + ast.getClass().getName());
        }
    }

    protected boolean translateSource(SourceFile sfn)
    {
        TargetFactory tf;
        int outputWidth;
        Collection outputFiles;
        List exports;
        TypeSystem ts = typeSystem();
        NodeFactory nf = nodeFactory();
        tf = this.tf;
        outputWidth = job.compiler().outputWidth();
        outputFiles = job.compiler().outputFiles();
        exports = exports(sfn);
        Writer headerWriter = null;
        CodeWriter wH = null;
        String pkg = "";
        if(sfn.package_() != null)
        {
            Package p = sfn.package_().package_();
            pkg = p.toString();
        }
        Context c = sfn.del().enterScope(context);
        TopLevelDecl first = null;
        File of;
        if(exports.size() == 0)
        {
            of = tf.outputFile(pkg, sfn.source());
        } else
        {
            first = (TopLevelDecl)exports.get(0);
            of = tf.outputFile(pkg, first.name(), sfn.source());
        }
        String opfPath = of.getPath();
        if(!opfPath.endsWith("$"))
            outputFiles.add(of.getPath());
        Writer ofw = tf.outputWriter(of);
        CodeWriter w = new CodeWriter(ofw, outputWidth);
        createdFiles.put(of.getPath(), null);
        if(Options.global.cppBackend())
        {
            File headerFile = new File(tf.headerNameForFileName(of.getPath()));
            headerWriter = tf.outputWriter(headerFile);
            wH = new CodeWriter(headerWriter, outputWidth);
            String className = null;
            if(!exports.isEmpty())
            {
                first = (TopLevelDecl)exports.get(0);
                className = first.name();
            } else
            {
                String name = sfn.source().name();
                className = name.substring(0, name.lastIndexOf('.'));
            }
            writeHFileHeader(sfn, className, wH);
        }
        writeHeader(sfn, w);
        Iterator i = sfn.decls().iterator();
        do
        {
            if(!i.hasNext())
                break;
            TopLevelDecl decl = (TopLevelDecl)i.next();
            if(decl.flags().isPublic() && decl != first && !Options.global.cppBackend())
            {
                w.flush();
                ofw.close();
                of = tf.outputFile(pkg, decl.name(), sfn.source());
                outputFiles.add(of.getPath());
                ofw = tf.outputWriter(of);
                w = new CodeWriter(ofw, outputWidth);
                writeHeader(sfn, w);
            }
            decl.del().translate(w, context(c));
            if(Options.global.cppBackend())
                decl.del().translate(wH, headerContext(c));
            if(i.hasNext())
                w.newline(0);
        } while(true);
        writeFooter(sfn, w);
        if(Options.global.cppBackend())
        {
            writeHFileFooter(sfn, wH);
            wH.flush();
            headerWriter.close();
        }
        w.flush();
        ofw.close();
        return true;
        IOException e;
        e;
        job.compiler().errorQueue().enqueue(2, "I/O error while translating: " + e.getMessage());
        return false;
    }

    public static String macroEscape(String s)
    {
        String out = "_";
        for(int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);
            if(c == '.' || c == ':')
                out = out + "_";
            else
                out = out + c;
        }

        return out;
    }

    public static String cScope(String s)
    {
        String out = "";
        for(int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);
            if(c == '.')
                out = out + "::";
            else
                out = out + c;
        }

        return out;
    }

    protected void writeHFileHeader(SourceFile sfn, String className, CodeWriter w)
    {
        String pkg = null;
        if(sfn.package_() != null)
        {
            Package p = sfn.package_().package_();
            pkg = p.fullName();
        }
        if(pkg == null || pkg.equals(""))
            pkg = "jmatch_primary";
        String macroName = "_" + macroEscape(pkg) + "_" + macroEscape(className) + "_H";
        w.write("#ifndef " + macroName);
        w.newline(0);
        w.write("#define " + macroName);
        w.newline(0);
        if(sfn.package_() != null)
            sfn.package_().del().translate(w, this);
        else
            w.write("namespace " + cScope(pkg) + " {");
        w.newline(0);
        w.write("using namespace jmatch_primary;");
        w.newline(0);
        w.write("using namespace java::lang;");
        w.newline(0);
        for(Iterator i = sfn.imports().iterator(); i.hasNext(); w.newline(0))
        {
            Import imp = (Import)i.next();
            imp.del().translate(w, this);
        }

    }

    protected void writeHFileFooter(SourceFile sfn, CodeWriter w)
    {
        int packageDepth = 0;
        if(null != sfn.package_())
        {
            Package p = sfn.package_().package_();
            String pkgName = p.toString();
            if(pkgName.length() > 0)
                packageDepth++;
            for(int i = 0; i < pkgName.length(); i++)
                if(pkgName.charAt(i) == '.')
                    packageDepth++;

            w.write("/* closing namespace */");
            w.newline(0);
            for(int i = 0; i < packageDepth; i++)
                w.write("}");

            w.newline(0);
            w.newline(0);
        }
        if(packageDepth == 0)
        {
            w.newline(0);
            w.write("} /* namespace */");
            w.newline(0);
            w.newline(0);
        }
        w.write("#endif");
        w.newline(0);
        w.newline(0);
    }

    protected void writeFooter(SourceFile sfn, CodeWriter w)
    {
        if(Options.global.cppBackend())
        {
            int packageDepth = 0;
            if(null != sfn.package_())
            {
                Package p = sfn.package_().package_();
                String pkgName = p.toString();
                if(pkgName.length() > 0)
                    packageDepth++;
                for(int i = 0; i < pkgName.length(); i++)
                    if(pkgName.charAt(i) == '.')
                        packageDepth++;

                w.write("/* closing namespace */");
                w.newline(0);
                for(int i = 0; i < packageDepth; i++)
                    w.write("}");

                w.newline(0);
                w.newline(0);
            }
            if(packageDepth == 0)
            {
                w.newline(0);
                w.write("} /* namespace */");
                w.newline(0);
                w.newline(0);
            }
        }
    }

    protected void writeHeader(SourceFile sfn, CodeWriter w)
    {
        if(Options.global.cppBackend())
        {
            String pkg = "";
            if(sfn.package_() != null)
            {
                Package p = sfn.package_().package_();
                pkg = p.toString() + ".";
            }
            int i = 0;
            int dots = 0;
            for(i = 0; i < pkg.length(); i++)
                if(pkg.charAt(i) == '.')
                    dots++;

            w.write("#include\"");
            for(i = 0; i < dots; i++)
                w.write("../");

            w.write("mainproj.h\"");
            w.newline(0);
            if(null != sfn.package_())
            {
                sfn.package_().del().translate(w, this);
                w.newline(0);
                w.newline(0);
            } else
            {
                w.write("namespace jmatch_primary {");
                w.newline(0);
                w.newline(0);
            }
            w.write("using namespace jmatch_primary;");
            w.newline(0);
            w.write("using namespace java::lang;");
            w.newline(0);
            for(Iterator it = sfn.imports().iterator(); it.hasNext(); w.newline(0))
            {
                Import imp = (Import)it.next();
                imp.del().translate(w, this);
            }

        } else
        {
            if(sfn.package_() != null)
            {
                w.write("package ");
                sfn.package_().del().translate(w, this);
                w.write(";");
                w.newline(0);
                w.newline(0);
            }
            boolean newline = false;
            for(Iterator i = sfn.imports().iterator(); i.hasNext();)
            {
                Import imp = (Import)i.next();
                imp.del().translate(w, this);
                newline = true;
            }

            if(newline)
                w.newline(0);
        }
    }

    protected List exports(SourceFile sfn)
    {
        List exports = new LinkedList();
        Iterator i = sfn.decls().iterator();
        do
        {
            if(!i.hasNext())
                break;
            TopLevelDecl decl = (TopLevelDecl)i.next();
            if(decl.flags().isPublic())
                exports.add(decl);
        } while(true);
        return exports;
    }

    public String toString()
    {
        return "Translator";
    }

    protected Job job;
    protected NodeFactory nf;
    protected TargetFactory tf;
    protected TypeSystem ts;
    protected Context context;
    protected ClassType outerClass;
    private static HashMap createdFiles = new HashMap();

}

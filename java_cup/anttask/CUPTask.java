// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CUPTask.java

package java_cup.anttask;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java_cup.Main;
import org.apache.tools.ant.BuildException;
import org.apache.tools.ant.Task;

public class CUPTask extends Task
{

    public CUPTask()
    {
        srcfile = null;
        parser = null;
        _package = null;
        symbols = null;
        destdir = null;
        _interface = false;
        nonterms = false;
        expect = null;
        compact_red = false;
        nowarn = false;
        nosummary = false;
        progress = false;
        dump_grammar = false;
        dump_states = false;
        dump_tables = false;
        dump = false;
        time = false;
        debug = false;
        debugsymbols = false;
        nopositions = false;
        xmlactions = false;
        genericlabels = false;
        locations = true;
        noscanner = false;
        force = false;
        quiet = false;
    }

    public void execute()
        throws BuildException
    {
        List sc = new ArrayList();
        if(parser != null)
        {
            sc.add("-parser");
            sc.add(parser);
        } else
        {
            parser = "parser";
        }
        if(_package != null)
        {
            sc.add("-package");
            sc.add(_package);
        }
        if(symbols != null)
        {
            sc.add("-symbols");
            sc.add(symbols);
        } else
        {
            symbols = "sym";
        }
        if(expect != null)
        {
            sc.add("-expect");
            sc.add(expect);
        }
        if(_interface)
            sc.add("-interface");
        if(nonterms)
            sc.add("-nonterms");
        if(compact_red)
            sc.add("-compact_red");
        if(nowarn)
            sc.add("-nowarn");
        if(nosummary)
            sc.add("-nosummary");
        if(progress)
            sc.add("-progress");
        if(dump_grammar)
            sc.add("-dump_grammar");
        if(dump_states)
            sc.add("-dump_states");
        if(dump_tables)
            sc.add("-dump_tables");
        if(dump)
            sc.add("-dump");
        if(time)
            sc.add("-time");
        if(debug)
            sc.add("-debug");
        if(debugsymbols)
            sc.add("-debugsymbols");
        if(nopositions)
            sc.add("-nopositions");
        if(locations)
            sc.add("-locations");
        if(genericlabels)
            sc.add("-genericlabels");
        if(xmlactions)
            sc.add("-xmlactions");
        if(noscanner)
            sc.add("-noscanner");
        if(!quiet)
            log("This is CUP v0.11b beta 20140226");
        if(!quiet)
            log("Authors : Scott E. Hudson, Frank Flannery, Michael Petter and C. Scott Ananian");
        if(!quiet)
            log("Bugreports to petter@cs.tum.edu");
        String packagename = inspect(srcfile);
        if(destdir == null)
        {
            destdir = System.getProperty("user.dir");
            if(!quiet)
                log((new StringBuilder("No destination directory specified; using working directory: ")).append(destdir).toString());
        }
        File dest = new File((new StringBuilder(String.valueOf(destdir))).append(packagename).toString());
        if(!dest.exists())
        {
            if(!quiet)
                log((new StringBuilder("Destination directory didn't exist; creating new one: ")).append(destdir).append(packagename).toString());
            dest.mkdirs();
            force = true;
        } else
        {
            if(force && !quiet)
                log("anyway, this generation will be processed because of option force set to \"true\"");
            else
            if(!quiet)
                log("checking, whether this run is necessary");
            File parserfile = new File((new StringBuilder(String.valueOf(destdir))).append(packagename).toString(), (new StringBuilder(String.valueOf(parser))).append(".java").toString());
            File symfile = new File((new StringBuilder(String.valueOf(destdir))).append(packagename).toString(), (new StringBuilder(String.valueOf(symbols))).append(".java").toString());
            File cupfile = new File(srcfile);
            if(!parserfile.exists() || !symfile.exists())
            {
                if(!quiet)
                    log("Either Parserfile or Symbolfile didn't exist");
                force = true;
            } else
            if(!quiet)
                log("Parserfile and symbolfile are existing");
            if(parserfile.lastModified() <= cupfile.lastModified())
            {
                if(!quiet)
                    log((new StringBuilder("Parserfile ")).append(parserfile).append(" isn't actual").toString());
                force = true;
            } else
            if(!quiet)
                log((new StringBuilder("Parserfile ")).append(parserfile).append(" is actual").toString());
            if(symfile.lastModified() <= cupfile.lastModified())
            {
                if(!quiet)
                    log((new StringBuilder("Symbolfile ")).append(symfile).append(" isn't actual").toString());
                force = true;
            } else
            if(!quiet)
                log((new StringBuilder("Symbolfile")).append(symfile).append(" is actual").toString());
            if(!force)
            {
                if(!quiet)
                    log((new StringBuilder("skipping generation of ")).append(srcfile).toString());
                if(!quiet)
                    log("use option force=\"true\" to override");
                return;
            }
        }
        sc.add("-destdir");
        sc.add(dest.getAbsolutePath());
        if(srcfile == null)
            throw new BuildException("Input file needed: Specify <cup srcfile=\"myfile.cup\"> ");
        if(!(new File(srcfile)).exists())
            throw new BuildException((new StringBuilder("Input file not found: srcfile=\"")).append(srcfile).append("\" ").toString());
        sc.add(srcfile);
        String args[] = new String[sc.size()];
        for(int i = 0; i < args.length; i++)
            args[i] = (String)sc.get(i);

        try
        {
            Main.main(args);
        }
        catch(Exception e)
        {
            log((new StringBuilder("CUP error occured int CUP task: ")).append(e).toString());
        }
    }

    protected String inspect(String cupfile)
    {
        BufferedReader br = new BufferedReader(new FileReader(cupfile));
        while(br.ready()) 
        {
            String line = br.readLine();
            if(line.startsWith("package") && line.indexOf(";") != -1)
            {
                String result = line.substring(8, line.indexOf(";"));
                result = result.replace('.', System.getProperty("file.separator").charAt(0));
                return (new StringBuilder(String.valueOf(System.getProperty("file.separator")))).append(result).toString();
            }
        }
        break MISSING_BLOCK_LABEL_115;
        IOException ioexception;
        ioexception;
        return "";
    }

    public boolean getQuiet()
    {
        return quiet;
    }

    public void setQuiet(boolean argquiet)
    {
        quiet = argquiet;
    }

    public boolean getForce()
    {
        return force;
    }

    public void setForce(boolean argforce)
    {
        force = argforce;
    }

    public String getPackage()
    {
        return _package;
    }

    public void setPackage(String arg_package)
    {
        _package = arg_package;
    }

    public String getDestdir()
    {
        return destdir;
    }

    public void setDestdir(String destdir)
    {
        this.destdir = destdir;
    }

    public boolean isInterface()
    {
        return _interface;
    }

    public void setInterface(boolean arg_interface)
    {
        _interface = arg_interface;
    }

    public String getSrcfile()
    {
        return srcfile;
    }

    public void setSrcfile(String newSrcfile)
    {
        srcfile = newSrcfile;
    }

    public String getParser()
    {
        return parser;
    }

    public void setParser(String argParser)
    {
        parser = argParser;
    }

    public String getSymbols()
    {
        return symbols;
    }

    public void setSymbols(String argSymbols)
    {
        symbols = argSymbols;
    }

    public boolean isNonterms()
    {
        return nonterms;
    }

    public void setNonterms(boolean argNonterms)
    {
        nonterms = argNonterms;
    }

    public String getExpect()
    {
        return expect;
    }

    public void setExpect(String argExpect)
    {
        expect = argExpect;
    }

    public boolean isCompact_red()
    {
        return compact_red;
    }

    public void setCompact_red(boolean argCompact_red)
    {
        compact_red = argCompact_red;
    }

    public boolean isNowarn()
    {
        return nowarn;
    }

    public void setNowarn(boolean argNowarn)
    {
        nowarn = argNowarn;
    }

    public boolean isNosummary()
    {
        return nosummary;
    }

    public void setNosummary(boolean argNosummary)
    {
        nosummary = argNosummary;
    }

    public boolean isProgress()
    {
        return progress;
    }

    public void setProgress(boolean argProgress)
    {
        progress = argProgress;
    }

    public boolean isDump_grammar()
    {
        return dump_grammar;
    }

    public void setDump_grammar(boolean argDump_grammar)
    {
        dump_grammar = argDump_grammar;
    }

    public boolean isDump_states()
    {
        return dump_states;
    }

    public void setDump_states(boolean argDump_states)
    {
        dump_states = argDump_states;
    }

    public boolean isDump_tables()
    {
        return dump_tables;
    }

    public void setDump_tables(boolean argDump_tables)
    {
        dump_tables = argDump_tables;
    }

    public boolean isDump()
    {
        return dump;
    }

    public void setDump(boolean argDump)
    {
        dump = argDump;
    }

    public boolean isTime()
    {
        return time;
    }

    public void setTime(boolean argTime)
    {
        time = argTime;
    }

    public boolean isDebug()
    {
        return debug;
    }

    public void setDebug(boolean argDebug)
    {
        debug = argDebug;
    }

    public boolean isDebugSymbols()
    {
        return debugsymbols;
    }

    public void setDebugSymbols(boolean argDebug)
    {
        debugsymbols = argDebug;
    }

    public boolean isNopositions()
    {
        return nopositions;
    }

    public void setNopositions(boolean argNopositions)
    {
        nopositions = argNopositions;
    }

    public boolean isLocations()
    {
        return locations;
    }

    public void setLocations(boolean argLocations)
    {
        locations = argLocations;
    }

    public boolean isNoscanner()
    {
        return noscanner;
    }

    public void setNoscanner(boolean argNoscanner)
    {
        noscanner = argNoscanner;
    }

    public boolean isXmlactions()
    {
        return xmlactions;
    }

    public void setXmlactions(boolean xmlactions)
    {
        this.xmlactions = xmlactions;
    }

    public boolean isGenericlabels()
    {
        return genericlabels;
    }

    public void setGenericlabels(boolean genericlabels)
    {
        this.genericlabels = genericlabels;
    }

    private String srcfile;
    private String parser;
    private String _package;
    private String symbols;
    private String destdir;
    private boolean _interface;
    private boolean nonterms;
    private String expect;
    private boolean compact_red;
    private boolean nowarn;
    private boolean nosummary;
    private boolean progress;
    private boolean dump_grammar;
    private boolean dump_states;
    private boolean dump_tables;
    private boolean dump;
    private boolean time;
    private boolean debug;
    private boolean debugsymbols;
    private boolean nopositions;
    private boolean xmlactions;
    private boolean genericlabels;
    private boolean locations;
    private boolean noscanner;
    private boolean force;
    private boolean quiet;
}

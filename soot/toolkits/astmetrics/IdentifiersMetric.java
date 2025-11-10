// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IdentifiersMetric.java

package soot.toolkits.astmetrics;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import polyglot.ast.*;
import polyglot.visit.NodeVisitor;
import soot.options.Options;

// Referenced classes of package soot.toolkits.astmetrics:
//            ASTMetric, MetricData, ClassData

public class IdentifiersMetric extends ASTMetric
{

    public IdentifiersMetric(Node astNode)
    {
        super(astNode);
        nameComplexity = 0.0D;
        nameCount = 0.0D;
        dictionarySize = 0;
        initializeDictionary();
    }

    private void initializeDictionary()
    {
        BufferedReader br = null;
        dictionary = new ArrayList();
        names = new HashMap();
        InputStream is = ClassLoader.getSystemResourceAsStream("mydict.txt");
        if(is != null)
        {
            br = new BufferedReader(new InputStreamReader(is));
            String line;
            try
            {
                while((line = br.readLine()) != null) 
                    addWord(line);
            }
            catch(IOException ioexc)
            {
                logger.debug((new StringBuilder()).append("").append(ioexc.getMessage()).toString());
            }
        }
        is = ClassLoader.getSystemResourceAsStream("soot/toolkits/astmetrics/dict.txt");
        if(is != null)
        {
            br = new BufferedReader(new InputStreamReader(is));
            String line;
            try
            {
                while((line = br.readLine()) != null) 
                    addWord(line.trim().toLowerCase());
            }
            catch(IOException ioexc)
            {
                logger.debug((new StringBuilder()).append("").append(ioexc.getMessage()).toString());
            }
        }
        if((dictionarySize = dictionary.size()) == 0)
            logger.debug("Error reading in dictionary file(s)");
        else
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("Read ").append(dictionarySize).append(" words in from dictionary file(s)").toString());
        try
        {
            is.close();
        }
        catch(IOException e)
        {
            logger.debug((new StringBuilder()).append("").append(e.getMessage()).toString());
        }
        try
        {
            if(br != null)
                br.close();
        }
        catch(IOException e)
        {
            logger.debug((new StringBuilder()).append("").append(e.getMessage()).toString());
        }
    }

    private void addWord(String word)
    {
        if(dictionarySize == 0 || word.compareTo((String)dictionary.get(dictionarySize - 1)) > 0)
        {
            dictionary.add(word);
        } else
        {
            int i;
            for(i = 0; i < dictionarySize && word.compareTo((String)dictionary.get(i)) > 0; i++);
            if(word.compareTo((String)dictionary.get(i)) == 0)
                return;
            dictionary.add(i, word);
        }
        dictionarySize++;
    }

    public void reset()
    {
        nameComplexity = 0.0D;
        nameCount = 0.0D;
    }

    public void addMetrics(ClassData data)
    {
        data.addMetric(new MetricData("NameComplexity", new Double(nameComplexity)));
        data.addMetric(new MetricData("NameCount", new Double(nameCount)));
    }

    public NodeVisitor enter(Node parent, Node n)
    {
        double multiplier = 1.0D;
        String name = null;
        if(n instanceof ClassDecl)
        {
            name = ((ClassDecl)n).name();
            multiplier = 3D;
            nameCount++;
        } else
        if(n instanceof MethodDecl)
        {
            name = ((MethodDecl)n).name();
            multiplier = 4D;
            nameCount++;
        } else
        if(n instanceof FieldDecl)
        {
            name = ((FieldDecl)n).name();
            multiplier = 2D;
            nameCount++;
        } else
        if(n instanceof Formal)
        {
            name = ((Formal)n).name();
            multiplier = 1.5D;
            nameCount++;
        } else
        if(n instanceof LocalDecl)
        {
            name = ((LocalDecl)n).name();
            nameCount++;
        }
        if(name != null)
            nameComplexity += multiplier * computeNameComplexity(name);
        return enter(n);
    }

    private double computeNameComplexity(String name)
    {
        if(names.containsKey(name))
            return ((Double)names.get(name)).doubleValue();
        ArrayList strings = new ArrayList();
        String tmp = "";
        for(int i = 0; i < name.length(); i++)
        {
            char c = name.charAt(i);
            if(c > '@' && c < '[' || c > '`' && c < '{')
            {
                tmp = (new StringBuilder()).append(tmp).append(c).toString();
                continue;
            }
            if(tmp.length() > 0)
            {
                strings.add(tmp);
                tmp = "";
            }
        }

        if(tmp.length() > 0)
            strings.add(tmp);
        ArrayList tokens = new ArrayList();
label0:
        for(int i = 0; i < strings.size(); i++)
        {
            tmp = (String)strings.get(i);
            int caps;
            do
            {
                if(tmp.length() <= 0)
                    continue label0;
                caps = countCaps(tmp);
                if(caps == 0)
                {
                    int idx = findCap(tmp);
                    if(idx > 0)
                    {
                        tokens.add(tmp.substring(0, idx));
                        tmp = tmp.substring(idx, tmp.length());
                    } else
                    {
                        tokens.add(tmp.substring(0, tmp.length()));
                        continue label0;
                    }
                    continue;
                }
                if(caps == 1)
                {
                    int idx = findCap(tmp.substring(1)) + 1;
                    if(idx > 0)
                    {
                        tokens.add(tmp.substring(0, idx));
                        tmp = tmp.substring(idx, tmp.length());
                    } else
                    {
                        tokens.add(tmp.substring(0, tmp.length()));
                        continue label0;
                    }
                    continue;
                }
                if(caps >= tmp.length())
                    break;
                tokens.add(tmp.substring(0, caps - 1).toLowerCase());
                tmp = tmp.substring(caps);
            } while(true);
            tokens.add(tmp.substring(0, caps).toLowerCase());
        }

        double words = 0.0D;
        double complexity = 0.0D;
        for(int i = 0; i < tokens.size(); i++)
            if(dictionary.contains(tokens.get(i)))
                words++;

        if(words > 0.0D)
            complexity = (double)tokens.size() / words;
        names.put(name, new Double(complexity + computeCharComplexity(name)));
        return complexity;
    }

    private double computeCharComplexity(String name)
    {
        int count = 0;
        int index = 0;
        int last = 0;
        int lng;
        for(lng = name.length(); index < lng; index++)
        {
            char c = name.charAt(index);
            if((c < 'A' || c > 'Z') && (c < 'a' || c > 'z'))
            {
                last++;
                continue;
            }
            if(last > 1)
                count += last;
            last = 0;
        }

        double complexity = lng - count;
        if(complexity > 0.0D)
            return (double)lng / complexity;
        else
            return (double)lng;
    }

    private int countCaps(String name)
    {
        int caps = 0;
        do
        {
            if(caps >= name.length())
                break;
            char c = name.charAt(caps);
            if(c <= '@' || c >= '[')
                break;
            caps++;
        } while(true);
        return caps;
    }

    private int findCap(String name)
    {
        for(int idx = 0; idx < name.length(); idx++)
        {
            char c = name.charAt(idx);
            if(c > '@' && c < '[')
                return idx;
        }

        return -1;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/astmetrics/IdentifiersMetric);
    double nameComplexity;
    double nameCount;
    int dictionarySize;
    ArrayList dictionary;
    HashMap names;

}

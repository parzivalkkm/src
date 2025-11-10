// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSourceBase.java

package org.graphstream.stream.file;

import java.io.*;
import java.net.URL;
import java.util.*;
import org.graphstream.stream.SourceBase;
import org.graphstream.ui.geom.Point3;

// Referenced classes of package org.graphstream.stream.file:
//            FileSource

public abstract class FileSourceBase extends SourceBase
    implements FileSource
{
    protected static class CurrentFile
    {

        public String file;
        public StreamTokenizer tok;
        public Reader reader;

        public CurrentFile(String f, StreamTokenizer t, Reader reader)
        {
            file = f;
            tok = t;
            this.reader = reader;
        }
    }


    protected FileSourceBase()
    {
        QUOTE_CHAR = 34;
        COMMENT_CHAR = 35;
        eol_is_significant = false;
        tok_stack = new ArrayList();
        attribute_classes = new HashMap();
    }

    protected FileSourceBase(boolean eol_is_significant)
    {
        QUOTE_CHAR = 34;
        COMMENT_CHAR = 35;
        this.eol_is_significant = false;
        tok_stack = new ArrayList();
        attribute_classes = new HashMap();
        this.eol_is_significant = eol_is_significant;
    }

    protected FileSourceBase(boolean eol_is_significant, int commentChar, int quoteChar)
    {
        QUOTE_CHAR = 34;
        COMMENT_CHAR = 35;
        this.eol_is_significant = false;
        tok_stack = new ArrayList();
        attribute_classes = new HashMap();
        this.eol_is_significant = eol_is_significant;
        COMMENT_CHAR = commentChar;
        QUOTE_CHAR = quoteChar;
    }

    public void readAll(String filename)
        throws IOException
    {
        begin(filename);
        while(nextEvents()) ;
        end();
    }

    public void readAll(URL url)
        throws IOException
    {
        begin(url);
        while(nextEvents()) ;
        end();
    }

    public void readAll(InputStream stream)
        throws IOException
    {
        begin(stream);
        while(nextEvents()) ;
        end();
    }

    public void readAll(Reader reader)
        throws IOException
    {
        begin(reader);
        while(nextEvents()) ;
        end();
    }

    public void begin(String filename)
        throws IOException
    {
        pushTokenizer(filename);
    }

    public void begin(InputStream stream)
        throws IOException
    {
        pushTokenizer(stream);
    }

    public void begin(URL url)
        throws IOException
    {
        pushTokenizer(url);
    }

    public void begin(Reader reader)
        throws IOException
    {
        pushTokenizer(reader);
    }

    public abstract boolean nextEvents()
        throws IOException;

    public void end()
        throws IOException
    {
        popTokenizer();
    }

    public void addAttributeClass(String attribute, String attribute_class)
    {
        attribute_classes.put(attribute, attribute_class);
    }

    protected void include(String file)
        throws IOException
    {
        pushTokenizer(file);
        continueParsingInInclude();
        popTokenizer();
    }

    protected abstract void continueParsingInInclude()
        throws IOException;

    protected void pushTokenizer(String file)
        throws IOException
    {
        StreamTokenizer tok;
        CurrentFile cur;
        try
        {
            Reader reader = createReaderFrom(file);
            tok = createTokenizer(reader);
            cur = new CurrentFile(file, tok, reader);
        }
        catch(FileNotFoundException e)
        {
            throw new IOException((new StringBuilder()).append("cannot read file '").append(file).append("', not found: ").append(e.getMessage()).toString());
        }
        configureTokenizer(tok);
        tok_stack.add(cur);
        st = tok;
        filename = file;
    }

    protected Reader createReaderFrom(String file)
        throws FileNotFoundException
    {
        return new BufferedReader(new FileReader(file));
    }

    protected Reader createReaderFrom(InputStream stream)
    {
        return new BufferedReader(new InputStreamReader(stream));
    }

    protected void pushTokenizer(URL url)
        throws IOException
    {
        pushTokenizer(url.openStream(), url.toString());
    }

    protected void pushTokenizer(InputStream stream)
        throws IOException
    {
        pushTokenizer(stream, "<?input-stream?>");
    }

    protected void pushTokenizer(InputStream stream, String name)
        throws IOException
    {
        Reader reader = createReaderFrom(stream);
        StreamTokenizer tok = createTokenizer(reader);
        CurrentFile cur = new CurrentFile(name, tok, reader);
        configureTokenizer(tok);
        tok_stack.add(cur);
        st = tok;
        filename = name;
    }

    protected void pushTokenizer(Reader reader)
        throws IOException
    {
        StreamTokenizer tok = createTokenizer(reader);
        CurrentFile cur = new CurrentFile("<?reader?>", tok, reader);
        configureTokenizer(tok);
        tok_stack.add(cur);
        st = tok;
        filename = "<?reader?>";
    }

    private StreamTokenizer createTokenizer(Reader reader)
        throws IOException
    {
        return new StreamTokenizer(new BufferedReader(reader));
    }

    protected void configureTokenizer(StreamTokenizer tok)
        throws IOException
    {
        if(COMMENT_CHAR > 0)
            tok.commentChar(COMMENT_CHAR);
        tok.quoteChar(QUOTE_CHAR);
        tok.eolIsSignificant(eol_is_significant);
        tok.wordChars(95, 95);
        tok.parseNumbers();
    }

    protected void popTokenizer()
        throws IOException
    {
        int n = tok_stack.size();
        if(n <= 0)
            throw new RuntimeException("poped one too many tokenizer");
        n--;
        CurrentFile cur = (CurrentFile)tok_stack.remove(n);
        cur.reader.close();
        if(n > 0)
        {
            n--;
            cur = (CurrentFile)tok_stack.get(n);
            st = cur.tok;
            filename = cur.file;
        }
    }

    protected void pushBack()
    {
        st.pushBack();
    }

    protected void eatEof()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok != -1)
            parseError((new StringBuilder()).append("garbage at end of file, expecting EOF, ").append(gotWhat(tok)).toString());
    }

    protected void eatEol()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok != 10)
            parseError((new StringBuilder()).append("expecting EOL, ").append(gotWhat(tok)).toString());
    }

    protected int eatEolOrEof()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok != 10 && tok != -1)
            parseError((new StringBuilder()).append("expecting EOL or EOF, ").append(gotWhat(tok)).toString());
        return tok;
    }

    protected void eatWord(String word)
        throws IOException
    {
        int tok = st.nextToken();
        if(tok != -3)
            parseError((new StringBuilder()).append("expecting `").append(word).append("', ").append(gotWhat(tok)).toString());
        if(!st.sval.equals(word))
            parseError((new StringBuilder()).append("expecting `").append(word).append("' got `").append(st.sval).append("'").toString());
    }

    protected transient void eatWords(String words[])
        throws IOException
    {
        int tok = st.nextToken();
        if(tok != -3)
            parseError((new StringBuilder()).append("expecting one of `[").append(Arrays.toString(words)).append("]', ").append(gotWhat(tok)).toString());
        boolean found = false;
        String arr$[] = words;
        int len$ = arr$.length;
        int i$ = 0;
        do
        {
            if(i$ >= len$)
                break;
            String word = arr$[i$];
            if(st.sval.equals(word))
            {
                found = true;
                break;
            }
            i$++;
        } while(true);
        if(!found)
            parseError((new StringBuilder()).append("expecting one of `[").append(Arrays.toString(words)).append("]', got `").append(st.sval).append("'").toString());
    }

    protected String eatOneOfTwoWords(String word1, String word2)
        throws IOException
    {
        int tok = st.nextToken();
        if(tok != -3)
            parseError((new StringBuilder()).append("expecting `").append(word1).append("' or  `").append(word2).append("', ").append(gotWhat(tok)).toString());
        if(st.sval.equals(word1))
            return word1;
        if(st.sval.equals(word2))
        {
            return word2;
        } else
        {
            parseError((new StringBuilder()).append("expecting `").append(word1).append("' or `").append(word2).append("' got `").append(st.sval).append("'").toString());
            return null;
        }
    }

    protected void eatSymbol(char symbol)
        throws IOException
    {
        int tok = st.nextToken();
        if(tok != symbol)
            parseError((new StringBuilder()).append("expecting symbol `").append(symbol).append("', ").append(gotWhat(tok)).toString());
    }

    protected int eatSymbols(String symbols)
        throws IOException
    {
        int tok = st.nextToken();
        int n = symbols.length();
        boolean f = false;
        for(int i = 0; i < n; i++)
            if(tok == symbols.charAt(i))
            {
                f = true;
                i = n;
            }

        if(!f)
            parseError((new StringBuilder()).append("expecting one of symbols `").append(symbols).append("', ").append(gotWhat(tok)).toString());
        return tok;
    }

    protected void eatWordOrPushbak(String word)
        throws IOException
    {
        int tok = st.nextToken();
        if(tok != -3)
            pushBack();
        if(!st.sval.equals(word))
            pushBack();
    }

    protected void eatSymbolOrPushback(char symbol)
        throws IOException
    {
        int tok = st.nextToken();
        if(tok != symbol)
            pushBack();
    }

    protected void eatAllUntilEol()
        throws IOException
    {
        if(!eol_is_significant)
            return;
        int tok = st.nextToken();
        if(tok == -1)
            return;
        for(; tok != 10 && tok != -1; tok = st.nextToken());
    }

    protected void eatAllEols()
        throws IOException
    {
        if(!eol_is_significant)
            return;
        for(int tok = st.nextToken(); tok == 10; tok = st.nextToken());
        pushBack();
    }

    protected String getWord()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok != -3)
            parseError((new StringBuilder()).append("expecting a word, ").append(gotWhat(tok)).toString());
        return st.sval;
    }

    protected char getSymbol()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok > 0 && tok != -3 && tok != -2 && tok != 10 && tok != -1 && tok != QUOTE_CHAR && tok != COMMENT_CHAR)
        {
            return (char)tok;
        } else
        {
            parseError((new StringBuilder()).append("expecting a symbol, ").append(gotWhat(tok)).toString());
            return '\0';
        }
    }

    protected char getSymbolOrPushback()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok > 0 && tok != -3 && tok != -2 && tok != 10 && tok != -1 && tok != QUOTE_CHAR && tok != COMMENT_CHAR)
        {
            return (char)tok;
        } else
        {
            pushBack();
            return '\0';
        }
    }

    protected String getString()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok != QUOTE_CHAR)
            parseError((new StringBuilder()).append("expecting a string constant, ").append(gotWhat(tok)).toString());
        return st.sval;
    }

    protected String getWordOrNumber()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok != -3 && tok != -2)
            parseError((new StringBuilder()).append("expecting a word or number, ").append(gotWhat(tok)).toString());
        if(tok == -2)
        {
            if(st.nval - (double)(int)st.nval == 0.0D)
                return Integer.toString((int)st.nval);
            else
                return Double.toString(st.nval);
        } else
        {
            return st.sval;
        }
    }

    protected String getStringOrNumber()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok != QUOTE_CHAR && tok != -2)
            parseError((new StringBuilder()).append("expecting a string constant or a number, ").append(gotWhat(tok)).toString());
        if(tok == -2)
        {
            if(st.nval - (double)(int)st.nval == 0.0D)
                return Integer.toString((int)st.nval);
            else
                return Double.toString(st.nval);
        } else
        {
            return st.sval;
        }
    }

    protected String getStringOrWordOrNumberOrPushback()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok == 10 || tok == -1)
        {
            pushBack();
            return null;
        }
        if(tok == -2)
            if(st.nval - (double)(int)st.nval == 0.0D)
                return Integer.toString((int)st.nval);
            else
                return Double.toString(st.nval);
        if(tok == -3 || tok == QUOTE_CHAR)
        {
            return st.sval;
        } else
        {
            pushBack();
            return null;
        }
    }

    protected String getStringOrWordOrNumber()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok == 10 || tok == -1)
            parseError((new StringBuilder()).append("expecting word, string or number, ").append(gotWhat(tok)).toString());
        if(tok == -2)
        {
            if(st.nval - (double)(int)st.nval == 0.0D)
                return Integer.toString((int)st.nval);
            else
                return Double.toString(st.nval);
        } else
        {
            return st.sval;
        }
    }

    protected Object getStringOrWordOrNumberO()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok == 10 || tok == -1)
            parseError((new StringBuilder()).append("expecting word, string or number, ").append(gotWhat(tok)).toString());
        if(tok == -2)
            return Double.valueOf(st.nval);
        else
            return st.sval;
    }

    protected Object getStringOrWordOrSymbolOrNumberO()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok == 10 || tok == -1)
            parseError((new StringBuilder()).append("expecting word, string or number, ").append(gotWhat(tok)).toString());
        if(tok == -2)
            return Double.valueOf(st.nval);
        if(tok == -3)
            return st.sval;
        else
            return Character.toString((char)tok);
    }

    protected String getWordOrString()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok == -3 || tok == QUOTE_CHAR)
        {
            return st.sval;
        } else
        {
            parseError((new StringBuilder()).append("expecting a word or string, ").append(gotWhat(tok)).toString());
            return null;
        }
    }

    protected String getWordOrSymbol()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok == -2 || tok == QUOTE_CHAR || tok == -1)
            parseError((new StringBuilder()).append("expecting a word or symbol, ").append(gotWhat(tok)).toString());
        if(tok == -3)
            return st.sval;
        else
            return Character.toString((char)tok);
    }

    protected String getWordOrSymbolOrPushback()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok == -2 || tok == QUOTE_CHAR || tok == -1)
        {
            pushBack();
            return null;
        }
        if(tok == -3)
            return st.sval;
        else
            return Character.toString((char)tok);
    }

    protected String getWordOrSymbolOrString()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok == -2 || tok == -1)
            parseError((new StringBuilder()).append("expecting a word, symbol or string, ").append(gotWhat(tok)).toString());
        if(tok == QUOTE_CHAR)
            return st.sval;
        if(tok == -3)
            return st.sval;
        else
            return Character.toString((char)tok);
    }

    protected String getAllExceptedEof()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok == -1)
            parseError((new StringBuilder()).append("expecting all excepted EOF, ").append(gotWhat(tok)).toString());
        if(tok == -2 || tok == -1)
            if(st.nval - (double)(int)st.nval == 0.0D)
                return Integer.toString((int)st.nval);
            else
                return Double.toString(st.nval);
        if(tok == QUOTE_CHAR)
            return st.sval;
        if(tok == -3)
            return st.sval;
        else
            return Character.toString((char)tok);
    }

    protected String getWordOrSymbolOrEof()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok == -2 || tok == QUOTE_CHAR)
            parseError((new StringBuilder()).append("expecting a word or symbol, ").append(gotWhat(tok)).toString());
        if(tok == -3)
            return st.sval;
        if(tok == -1)
            return "EOF";
        else
            return Character.toString((char)tok);
    }

    protected String getWordOrSymbolOrStringOrEolOrEof()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok == -2)
            parseError((new StringBuilder()).append("expecting a word, symbol or string, ").append(gotWhat(tok)).toString());
        if(tok == QUOTE_CHAR)
            return st.sval;
        if(tok == -3)
            return st.sval;
        if(tok == -1)
            return "EOF";
        if(tok == 10)
            return "EOL";
        else
            return Character.toString((char)tok);
    }

    protected String getWordOrNumberOrStringOrEolOrEof()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok == -2)
            if(st.nval - (double)(int)st.nval != 0.0D)
                return Double.toString(st.nval);
            else
                return Integer.toString((int)st.nval);
        if(tok == QUOTE_CHAR)
            return st.sval;
        if(tok == -3)
            return st.sval;
        if(tok == -1)
            return "EOF";
        if(tok == 10)
        {
            return "EOL";
        } else
        {
            parseError((new StringBuilder()).append("expecting a word, a number, a string, EOL or EOF, ").append(gotWhat(tok)).toString());
            return null;
        }
    }

    protected String getWordOrStringOrEolOrEof()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok == -3)
            return st.sval;
        if(tok == QUOTE_CHAR)
            return st.sval;
        if(tok == 10)
            return "EOL";
        if(tok == -1)
        {
            return "EOF";
        } else
        {
            parseError((new StringBuilder()).append("expecting a word, a string, EOL or EOF, ").append(gotWhat(tok)).toString());
            return null;
        }
    }

    protected String getWordOrSymbolOrNumberOrStringOrEolOrEof()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok == -2)
            if(st.nval - (double)(int)st.nval != 0.0D)
                return Double.toString(st.nval);
            else
                return Integer.toString((int)st.nval);
        if(tok == QUOTE_CHAR)
            return st.sval;
        if(tok == -3)
            return st.sval;
        if(tok == -1)
            return "EOF";
        if(tok == 10)
            return "EOL";
        else
            return Character.toString((char)tok);
    }

    protected double getNumber()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok != -2)
            parseError((new StringBuilder()).append("expecting a number, ").append(gotWhat(tok)).toString());
        return st.nval;
    }

    protected double getNumberExp()
        throws IOException
    {
        int tok = st.nextToken();
        if(tok != -2)
            parseError((new StringBuilder()).append("expecting a number, ").append(gotWhat(tok)).toString());
        double nb = st.nval;
        tok = st.nextToken();
        if(tok == -3 && (st.sval.startsWith("e-") || st.sval.startsWith("e+")))
        {
            double exp = Double.parseDouble(st.sval.substring(2));
            return Math.pow(nb, exp);
        } else
        {
            st.pushBack();
            return nb;
        }
    }

    protected String gotWhat(int token)
    {
        switch(token)
        {
        case -2: 
            return (new StringBuilder()).append("got number `").append(st.nval).append("'").toString();

        case -3: 
            return (new StringBuilder()).append("got word `").append(st.sval).append("'").toString();

        case -1: 
            return "got EOF";
        }
        if(token == QUOTE_CHAR)
            return (new StringBuilder()).append("got string constant `").append(st.sval).append("'").toString();
        else
            return (new StringBuilder()).append("unknown symbol `").append(token).append("' (").append((char)token).append(")").toString();
    }

    protected void parseError(String message)
        throws IOException
    {
        throw new IOException((new StringBuilder()).append("parse error: ").append(filename).append(": ").append(st.lineno()).append(": ").append(message).toString());
    }

    protected boolean isTrue(String string)
    {
        string = string.toLowerCase();
        if(string.equals("1"))
            return true;
        if(string.equals("true"))
            return true;
        if(string.equals("yes"))
            return true;
        return string.equals("on");
    }

    protected boolean isFalse(String string)
    {
        string = string.toLowerCase();
        if(string.equals("0"))
            return true;
        if(string.equals("false"))
            return true;
        if(string.equals("no"))
            return true;
        return string.equals("off");
    }

    protected boolean getBoolean(String value)
        throws NumberFormatException
    {
        if(isTrue(value))
            return true;
        if(isFalse(value))
            return false;
        else
            throw new NumberFormatException((new StringBuilder()).append("not a truth value `").append(value).append("'").toString());
    }

    protected double getReal(String value)
        throws NumberFormatException
    {
        return Double.parseDouble(value);
    }

    protected long getInteger(String value)
        throws NumberFormatException
    {
        return Long.parseLong(value);
    }

    protected Point3 getPoint3(String value)
        throws NumberFormatException
    {
        int p0 = value.indexOf(',');
        int p1 = value.indexOf(',', p0 + 1);
        if(p0 > 0 && p1 > 0)
        {
            String n0 = value.substring(0, p0);
            String n1 = value.substring(p0 + 1, p1);
            String n2 = value.substring(p1 + 1);
            float v0 = Float.parseFloat(n0);
            float v1 = Float.parseFloat(n1);
            float v2 = Float.parseFloat(n2);
            return new Point3(v0, v1, v2);
        } else
        {
            throw new NumberFormatException((new StringBuilder()).append("value '").append(value).append("' not in a valid point3 format").toString());
        }
    }

    protected int QUOTE_CHAR;
    protected int COMMENT_CHAR;
    protected boolean eol_is_significant;
    protected ArrayList tok_stack;
    protected StreamTokenizer st;
    protected String filename;
    protected HashMap attribute_classes;
}

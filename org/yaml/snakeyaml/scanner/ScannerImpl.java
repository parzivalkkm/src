// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ScannerImpl.java

package org.yaml.snakeyaml.scanner;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.comments.CommentType;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.reader.StreamReader;
import org.yaml.snakeyaml.tokens.*;
import org.yaml.snakeyaml.util.ArrayStack;
import org.yaml.snakeyaml.util.UriEncoder;

// Referenced classes of package org.yaml.snakeyaml.scanner:
//            ScannerException, SimpleKey, Scanner, Constant

public final class ScannerImpl
    implements Scanner
{
    private static class Chomping
    {

        public boolean chompTailIsNotFalse()
        {
            return value == null || value.booleanValue();
        }

        public boolean chompTailIsTrue()
        {
            return value != null && value.booleanValue();
        }

        public int getIncrement()
        {
            return increment;
        }

        private final Boolean value;
        private final int increment;

        public Chomping(Boolean value, int increment)
        {
            this.value = value;
            this.increment = increment;
        }
    }


    public ScannerImpl(StreamReader reader, LoaderOptions options)
    {
        done = false;
        flowLevel = 0;
        tokensTaken = 0;
        indent = -1;
        allowSimpleKey = true;
        if(options == null)
        {
            throw new NullPointerException("LoaderOptions must be provided.");
        } else
        {
            parseComments = options.isProcessComments();
            this.reader = reader;
            tokens = new ArrayList(100);
            indents = new ArrayStack(10);
            possibleSimpleKeys = new LinkedHashMap();
            loaderOptions = options;
            fetchStreamStart();
            return;
        }
    }

    public transient boolean checkToken(org.yaml.snakeyaml.tokens.Token.ID choices[])
    {
        for(; needMoreTokens(); fetchMoreTokens());
        if(!tokens.isEmpty())
        {
            if(choices.length == 0)
                return true;
            org.yaml.snakeyaml.tokens.Token.ID first = ((Token)tokens.get(0)).getTokenId();
            for(int i = 0; i < choices.length; i++)
                if(first == choices[i])
                    return true;

        }
        return false;
    }

    public Token peekToken()
    {
        for(; needMoreTokens(); fetchMoreTokens());
        return (Token)tokens.get(0);
    }

    public Token getToken()
    {
        tokensTaken++;
        return (Token)tokens.remove(0);
    }

    private void addToken(Token token)
    {
        lastToken = token;
        tokens.add(token);
    }

    private void addToken(int index, Token token)
    {
        if(index == tokens.size())
            lastToken = token;
        tokens.add(index, token);
    }

    private void addAllTokens(List tokens)
    {
        lastToken = (Token)tokens.get(tokens.size() - 1);
        this.tokens.addAll(tokens);
    }

    private boolean needMoreTokens()
    {
        if(done)
            return false;
        if(tokens.isEmpty())
        {
            return true;
        } else
        {
            stalePossibleSimpleKeys();
            return nextPossibleSimpleKey() == tokensTaken;
        }
    }

    private void fetchMoreTokens()
    {
        if(reader.getIndex() > loaderOptions.getCodePointLimit())
            throw new YAMLException((new StringBuilder()).append("The incoming YAML document exceeds the limit: ").append(loaderOptions.getCodePointLimit()).append(" code points.").toString());
        scanToNextToken();
        stalePossibleSimpleKeys();
        unwindIndent(reader.getColumn());
        int c = reader.peek();
        switch(c)
        {
        case 0: // '\0'
            fetchStreamEnd();
            return;

        case 37: // '%'
            if(checkDirective())
            {
                fetchDirective();
                return;
            }
            break;

        case 45: // '-'
            if(checkDocumentStart())
            {
                fetchDocumentStart();
                return;
            }
            if(checkBlockEntry())
            {
                fetchBlockEntry();
                return;
            }
            break;

        case 46: // '.'
            if(checkDocumentEnd())
            {
                fetchDocumentEnd();
                return;
            }
            break;

        case 91: // '['
            fetchFlowSequenceStart();
            return;

        case 123: // '{'
            fetchFlowMappingStart();
            return;

        case 93: // ']'
            fetchFlowSequenceEnd();
            return;

        case 125: // '}'
            fetchFlowMappingEnd();
            return;

        case 44: // ','
            fetchFlowEntry();
            return;

        case 63: // '?'
            if(checkKey())
            {
                fetchKey();
                return;
            }
            break;

        case 58: // ':'
            if(checkValue())
            {
                fetchValue();
                return;
            }
            break;

        case 42: // '*'
            fetchAlias();
            return;

        case 38: // '&'
            fetchAnchor();
            return;

        case 33: // '!'
            fetchTag();
            return;

        case 124: // '|'
            if(flowLevel == 0)
            {
                fetchLiteral();
                return;
            }
            break;

        case 62: // '>'
            if(flowLevel == 0)
            {
                fetchFolded();
                return;
            }
            break;

        case 39: // '\''
            fetchSingle();
            return;

        case 34: // '"'
            fetchDouble();
            return;
        }
        if(checkPlain())
        {
            fetchPlain();
            return;
        }
        String chRepresentation = escapeChar(String.valueOf(Character.toChars(c)));
        if(c == 9)
            chRepresentation = (new StringBuilder()).append(chRepresentation).append("(TAB)").toString();
        String text = String.format("found character '%s' that cannot start any token. (Do not use %s for indentation)", new Object[] {
            chRepresentation, chRepresentation
        });
        throw new ScannerException("while scanning for the next token", null, text, reader.getMark());
    }

    private String escapeChar(String chRepresentation)
    {
        for(Iterator iterator = ESCAPE_REPLACEMENTS.keySet().iterator(); iterator.hasNext();)
        {
            Character s = (Character)iterator.next();
            String v = (String)ESCAPE_REPLACEMENTS.get(s);
            if(v.equals(chRepresentation))
                return (new StringBuilder()).append("\\").append(s).toString();
        }

        return chRepresentation;
    }

    private int nextPossibleSimpleKey()
    {
        if(!possibleSimpleKeys.isEmpty())
            return ((SimpleKey)possibleSimpleKeys.values().iterator().next()).getTokenNumber();
        else
            return -1;
    }

    private void stalePossibleSimpleKeys()
    {
        if(!possibleSimpleKeys.isEmpty())
        {
            Iterator iterator = possibleSimpleKeys.values().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                SimpleKey key = (SimpleKey)iterator.next();
                if(key.getLine() != reader.getLine() || reader.getIndex() - key.getIndex() > 1024)
                {
                    if(key.isRequired())
                        throw new ScannerException("while scanning a simple key", key.getMark(), "could not find expected ':'", reader.getMark());
                    iterator.remove();
                }
            } while(true);
        }
    }

    private void savePossibleSimpleKey()
    {
        boolean required = flowLevel == 0 && indent == reader.getColumn();
        if(!allowSimpleKey && required)
            throw new YAMLException("A simple key is required only if it is the first token in the current line");
        if(allowSimpleKey)
        {
            removePossibleSimpleKey();
            int tokenNumber = tokensTaken + tokens.size();
            SimpleKey key = new SimpleKey(tokenNumber, required, reader.getIndex(), reader.getLine(), reader.getColumn(), reader.getMark());
            possibleSimpleKeys.put(Integer.valueOf(flowLevel), key);
        }
    }

    private void removePossibleSimpleKey()
    {
        SimpleKey key = (SimpleKey)possibleSimpleKeys.remove(Integer.valueOf(flowLevel));
        if(key != null && key.isRequired())
            throw new ScannerException("while scanning a simple key", key.getMark(), "could not find expected ':'", reader.getMark());
        else
            return;
    }

    private void unwindIndent(int col)
    {
        if(flowLevel != 0)
            return;
        while(indent > col) 
        {
            Mark mark = reader.getMark();
            indent = ((Integer)indents.pop()).intValue();
            addToken(new BlockEndToken(mark, mark));
        }
    }

    private boolean addIndent(int column)
    {
        if(indent < column)
        {
            indents.push(Integer.valueOf(indent));
            indent = column;
            return true;
        } else
        {
            return false;
        }
    }

    private void fetchStreamStart()
    {
        Mark mark = reader.getMark();
        Token token = new StreamStartToken(mark, mark);
        addToken(token);
    }

    private void fetchStreamEnd()
    {
        unwindIndent(-1);
        removePossibleSimpleKey();
        allowSimpleKey = false;
        possibleSimpleKeys.clear();
        Mark mark = reader.getMark();
        Token token = new StreamEndToken(mark, mark);
        addToken(token);
        done = true;
    }

    private void fetchDirective()
    {
        unwindIndent(-1);
        removePossibleSimpleKey();
        allowSimpleKey = false;
        List tok = scanDirective();
        addAllTokens(tok);
    }

    private void fetchDocumentStart()
    {
        fetchDocumentIndicator(true);
    }

    private void fetchDocumentEnd()
    {
        fetchDocumentIndicator(false);
    }

    private void fetchDocumentIndicator(boolean isDocumentStart)
    {
        unwindIndent(-1);
        removePossibleSimpleKey();
        allowSimpleKey = false;
        Mark startMark = reader.getMark();
        reader.forward(3);
        Mark endMark = reader.getMark();
        Token token;
        if(isDocumentStart)
            token = new DocumentStartToken(startMark, endMark);
        else
            token = new DocumentEndToken(startMark, endMark);
        addToken(token);
    }

    private void fetchFlowSequenceStart()
    {
        fetchFlowCollectionStart(false);
    }

    private void fetchFlowMappingStart()
    {
        fetchFlowCollectionStart(true);
    }

    private void fetchFlowCollectionStart(boolean isMappingStart)
    {
        savePossibleSimpleKey();
        flowLevel++;
        allowSimpleKey = true;
        Mark startMark = reader.getMark();
        reader.forward(1);
        Mark endMark = reader.getMark();
        Token token;
        if(isMappingStart)
            token = new FlowMappingStartToken(startMark, endMark);
        else
            token = new FlowSequenceStartToken(startMark, endMark);
        addToken(token);
    }

    private void fetchFlowSequenceEnd()
    {
        fetchFlowCollectionEnd(false);
    }

    private void fetchFlowMappingEnd()
    {
        fetchFlowCollectionEnd(true);
    }

    private void fetchFlowCollectionEnd(boolean isMappingEnd)
    {
        removePossibleSimpleKey();
        flowLevel--;
        allowSimpleKey = false;
        Mark startMark = reader.getMark();
        reader.forward();
        Mark endMark = reader.getMark();
        Token token;
        if(isMappingEnd)
            token = new FlowMappingEndToken(startMark, endMark);
        else
            token = new FlowSequenceEndToken(startMark, endMark);
        addToken(token);
    }

    private void fetchFlowEntry()
    {
        allowSimpleKey = true;
        removePossibleSimpleKey();
        Mark startMark = reader.getMark();
        reader.forward();
        Mark endMark = reader.getMark();
        Token token = new FlowEntryToken(startMark, endMark);
        addToken(token);
    }

    private void fetchBlockEntry()
    {
        if(flowLevel == 0)
        {
            if(!allowSimpleKey)
                throw new ScannerException(null, null, "sequence entries are not allowed here", reader.getMark());
            if(addIndent(reader.getColumn()))
            {
                Mark mark = reader.getMark();
                addToken(new BlockSequenceStartToken(mark, mark));
            }
        }
        allowSimpleKey = true;
        removePossibleSimpleKey();
        Mark startMark = reader.getMark();
        reader.forward();
        Mark endMark = reader.getMark();
        Token token = new BlockEntryToken(startMark, endMark);
        addToken(token);
    }

    private void fetchKey()
    {
        if(flowLevel == 0)
        {
            if(!allowSimpleKey)
                throw new ScannerException(null, null, "mapping keys are not allowed here", reader.getMark());
            if(addIndent(reader.getColumn()))
            {
                Mark mark = reader.getMark();
                addToken(new BlockMappingStartToken(mark, mark));
            }
        }
        allowSimpleKey = flowLevel == 0;
        removePossibleSimpleKey();
        Mark startMark = reader.getMark();
        reader.forward();
        Mark endMark = reader.getMark();
        Token token = new KeyToken(startMark, endMark);
        addToken(token);
    }

    private void fetchValue()
    {
        SimpleKey key = (SimpleKey)possibleSimpleKeys.remove(Integer.valueOf(flowLevel));
        if(key != null)
        {
            addToken(key.getTokenNumber() - tokensTaken, new KeyToken(key.getMark(), key.getMark()));
            if(flowLevel == 0 && addIndent(key.getColumn()))
                addToken(key.getTokenNumber() - tokensTaken, new BlockMappingStartToken(key.getMark(), key.getMark()));
            allowSimpleKey = false;
        } else
        {
            if(flowLevel == 0 && !allowSimpleKey)
                throw new ScannerException(null, null, "mapping values are not allowed here", reader.getMark());
            if(flowLevel == 0 && addIndent(reader.getColumn()))
            {
                Mark mark = reader.getMark();
                addToken(new BlockMappingStartToken(mark, mark));
            }
            allowSimpleKey = flowLevel == 0;
            removePossibleSimpleKey();
        }
        Mark startMark = reader.getMark();
        reader.forward();
        Mark endMark = reader.getMark();
        Token token = new ValueToken(startMark, endMark);
        addToken(token);
    }

    private void fetchAlias()
    {
        savePossibleSimpleKey();
        allowSimpleKey = false;
        Token tok = scanAnchor(false);
        addToken(tok);
    }

    private void fetchAnchor()
    {
        savePossibleSimpleKey();
        allowSimpleKey = false;
        Token tok = scanAnchor(true);
        addToken(tok);
    }

    private void fetchTag()
    {
        savePossibleSimpleKey();
        allowSimpleKey = false;
        Token tok = scanTag();
        addToken(tok);
    }

    private void fetchLiteral()
    {
        fetchBlockScalar('|');
    }

    private void fetchFolded()
    {
        fetchBlockScalar('>');
    }

    private void fetchBlockScalar(char style)
    {
        allowSimpleKey = true;
        removePossibleSimpleKey();
        List tok = scanBlockScalar(style);
        addAllTokens(tok);
    }

    private void fetchSingle()
    {
        fetchFlowScalar('\'');
    }

    private void fetchDouble()
    {
        fetchFlowScalar('"');
    }

    private void fetchFlowScalar(char style)
    {
        savePossibleSimpleKey();
        allowSimpleKey = false;
        Token tok = scanFlowScalar(style);
        addToken(tok);
    }

    private void fetchPlain()
    {
        savePossibleSimpleKey();
        allowSimpleKey = false;
        Token tok = scanPlain();
        addToken(tok);
    }

    private boolean checkDirective()
    {
        return reader.getColumn() == 0;
    }

    private boolean checkDocumentStart()
    {
        if(reader.getColumn() == 0)
            return "---".equals(reader.prefix(3)) && Constant.NULL_BL_T_LINEBR.has(reader.peek(3));
        else
            return false;
    }

    private boolean checkDocumentEnd()
    {
        if(reader.getColumn() == 0)
            return "...".equals(reader.prefix(3)) && Constant.NULL_BL_T_LINEBR.has(reader.peek(3));
        else
            return false;
    }

    private boolean checkBlockEntry()
    {
        return Constant.NULL_BL_T_LINEBR.has(reader.peek(1));
    }

    private boolean checkKey()
    {
        if(flowLevel != 0)
            return true;
        else
            return Constant.NULL_BL_T_LINEBR.has(reader.peek(1));
    }

    private boolean checkValue()
    {
        if(flowLevel != 0)
            return true;
        else
            return Constant.NULL_BL_T_LINEBR.has(reader.peek(1));
    }

    private boolean checkPlain()
    {
        int c = reader.peek();
        return Constant.NULL_BL_T_LINEBR.hasNo(c, "-?:,[]{}#&*!|>'\"%@`") || Constant.NULL_BL_T_LINEBR.hasNo(reader.peek(1)) && (c == 45 || flowLevel == 0 && "?:".indexOf(c) != -1);
    }

    private void scanToNextToken()
    {
        if(reader.getIndex() == 0 && reader.peek() == 65279)
            reader.forward();
        boolean found = false;
        int inlineStartColumn = -1;
        do
        {
            if(found)
                break;
            Mark startMark = reader.getMark();
            int columnBeforeComment = reader.getColumn();
            boolean commentSeen = false;
            int ff;
            for(ff = 0; reader.peek(ff) == 32; ff++);
            if(ff > 0)
                reader.forward(ff);
            if(reader.peek() == 35)
            {
                commentSeen = true;
                CommentType type;
                if(columnBeforeComment != 0 && (lastToken == null || lastToken.getTokenId() != org.yaml.snakeyaml.tokens.Token.ID.BlockEntry))
                {
                    type = CommentType.IN_LINE;
                    inlineStartColumn = reader.getColumn();
                } else
                if(inlineStartColumn == reader.getColumn())
                {
                    type = CommentType.IN_LINE;
                } else
                {
                    inlineStartColumn = -1;
                    type = CommentType.BLOCK;
                }
                CommentToken token = scanComment(type);
                if(parseComments)
                    addToken(token);
            }
            String breaks = scanLineBreak();
            if(breaks.length() != 0)
            {
                if(parseComments && !commentSeen && columnBeforeComment == 0)
                {
                    Mark endMark = reader.getMark();
                    addToken(new CommentToken(CommentType.BLANK_LINE, breaks, startMark, endMark));
                }
                if(flowLevel == 0)
                    allowSimpleKey = true;
            } else
            {
                found = true;
            }
        } while(true);
    }

    private CommentToken scanComment(CommentType type)
    {
        Mark startMark = reader.getMark();
        reader.forward();
        int length;
        for(length = 0; Constant.NULL_OR_LINEBR.hasNo(reader.peek(length)); length++);
        String value = reader.prefixForward(length);
        Mark endMark = reader.getMark();
        return new CommentToken(type, value, startMark, endMark);
    }

    private List scanDirective()
    {
        Mark startMark = reader.getMark();
        reader.forward();
        String name = scanDirectiveName(startMark);
        List value = null;
        Mark endMark;
        if("YAML".equals(name))
        {
            value = scanYamlDirectiveValue(startMark);
            endMark = reader.getMark();
        } else
        if("TAG".equals(name))
        {
            value = scanTagDirectiveValue(startMark);
            endMark = reader.getMark();
        } else
        {
            endMark = reader.getMark();
            int ff;
            for(ff = 0; Constant.NULL_OR_LINEBR.hasNo(reader.peek(ff)); ff++);
            if(ff > 0)
                reader.forward(ff);
        }
        CommentToken commentToken = scanDirectiveIgnoredLine(startMark);
        DirectiveToken token = new DirectiveToken(name, value, startMark, endMark);
        return makeTokenList(new Token[] {
            token, commentToken
        });
    }

    private String scanDirectiveName(Mark startMark)
    {
        int length = 0;
        int c;
        for(c = reader.peek(length); Constant.ALPHA.has(c); c = reader.peek(length))
            length++;

        if(length == 0)
        {
            String s = String.valueOf(Character.toChars(c));
            throw new ScannerException("while scanning a directive", startMark, (new StringBuilder()).append("expected alphabetic or numeric character, but found ").append(s).append("(").append(c).append(")").toString(), reader.getMark());
        }
        String value = reader.prefixForward(length);
        c = reader.peek();
        if(Constant.NULL_BL_LINEBR.hasNo(c))
        {
            String s = String.valueOf(Character.toChars(c));
            throw new ScannerException("while scanning a directive", startMark, (new StringBuilder()).append("expected alphabetic or numeric character, but found ").append(s).append("(").append(c).append(")").toString(), reader.getMark());
        } else
        {
            return value;
        }
    }

    private List scanYamlDirectiveValue(Mark startMark)
    {
        for(; reader.peek() == 32; reader.forward());
        Integer major = scanYamlDirectiveNumber(startMark);
        int c = reader.peek();
        if(c != 46)
        {
            String s = String.valueOf(Character.toChars(c));
            throw new ScannerException("while scanning a directive", startMark, (new StringBuilder()).append("expected a digit or '.', but found ").append(s).append("(").append(c).append(")").toString(), reader.getMark());
        }
        reader.forward();
        Integer minor = scanYamlDirectiveNumber(startMark);
        c = reader.peek();
        if(Constant.NULL_BL_LINEBR.hasNo(c))
        {
            String s = String.valueOf(Character.toChars(c));
            throw new ScannerException("while scanning a directive", startMark, (new StringBuilder()).append("expected a digit or ' ', but found ").append(s).append("(").append(c).append(")").toString(), reader.getMark());
        } else
        {
            List result = new ArrayList(2);
            result.add(major);
            result.add(minor);
            return result;
        }
    }

    private Integer scanYamlDirectiveNumber(Mark startMark)
    {
        int c = reader.peek();
        if(!Character.isDigit(c))
        {
            String s = String.valueOf(Character.toChars(c));
            throw new ScannerException("while scanning a directive", startMark, (new StringBuilder()).append("expected a digit, but found ").append(s).append("(").append(c).append(")").toString(), reader.getMark());
        }
        int length;
        for(length = 0; Character.isDigit(reader.peek(length)); length++);
        Integer value = Integer.valueOf(Integer.parseInt(reader.prefixForward(length)));
        return value;
    }

    private List scanTagDirectiveValue(Mark startMark)
    {
        for(; reader.peek() == 32; reader.forward());
        String handle = scanTagDirectiveHandle(startMark);
        for(; reader.peek() == 32; reader.forward());
        String prefix = scanTagDirectivePrefix(startMark);
        List result = new ArrayList(2);
        result.add(handle);
        result.add(prefix);
        return result;
    }

    private String scanTagDirectiveHandle(Mark startMark)
    {
        String value = scanTagHandle("directive", startMark);
        int c = reader.peek();
        if(c != 32)
        {
            String s = String.valueOf(Character.toChars(c));
            throw new ScannerException("while scanning a directive", startMark, (new StringBuilder()).append("expected ' ', but found ").append(s).append("(").append(c).append(")").toString(), reader.getMark());
        } else
        {
            return value;
        }
    }

    private String scanTagDirectivePrefix(Mark startMark)
    {
        String value = scanTagUri("directive", startMark);
        int c = reader.peek();
        if(Constant.NULL_BL_LINEBR.hasNo(c))
        {
            String s = String.valueOf(Character.toChars(c));
            throw new ScannerException("while scanning a directive", startMark, (new StringBuilder()).append("expected ' ', but found ").append(s).append("(").append(c).append(")").toString(), reader.getMark());
        } else
        {
            return value;
        }
    }

    private CommentToken scanDirectiveIgnoredLine(Mark startMark)
    {
        for(; reader.peek() == 32; reader.forward());
        CommentToken commentToken = null;
        if(reader.peek() == 35)
        {
            CommentToken comment = scanComment(CommentType.IN_LINE);
            if(parseComments)
                commentToken = comment;
        }
        int c = reader.peek();
        String lineBreak = scanLineBreak();
        if(lineBreak.length() == 0 && c != 0)
        {
            String s = String.valueOf(Character.toChars(c));
            throw new ScannerException("while scanning a directive", startMark, (new StringBuilder()).append("expected a comment or a line break, but found ").append(s).append("(").append(c).append(")").toString(), reader.getMark());
        } else
        {
            return commentToken;
        }
    }

    private Token scanAnchor(boolean isAnchor)
    {
        Mark startMark = reader.getMark();
        int indicator = reader.peek();
        String name = indicator != 42 ? "anchor" : "alias";
        reader.forward();
        int length = 0;
        int c;
        for(c = reader.peek(length); Constant.NULL_BL_T_LINEBR.hasNo(c, ":,[]{}/.*&"); c = reader.peek(length))
            length++;

        if(length == 0)
        {
            String s = String.valueOf(Character.toChars(c));
            throw new ScannerException((new StringBuilder()).append("while scanning an ").append(name).toString(), startMark, (new StringBuilder()).append("unexpected character found ").append(s).append("(").append(c).append(")").toString(), reader.getMark());
        }
        String value = reader.prefixForward(length);
        c = reader.peek();
        if(Constant.NULL_BL_T_LINEBR.hasNo(c, "?:,]}%@`"))
        {
            String s = String.valueOf(Character.toChars(c));
            throw new ScannerException((new StringBuilder()).append("while scanning an ").append(name).toString(), startMark, (new StringBuilder()).append("unexpected character found ").append(s).append("(").append(c).append(")").toString(), reader.getMark());
        }
        Mark endMark = reader.getMark();
        Token tok;
        if(isAnchor)
            tok = new AnchorToken(value, startMark, endMark);
        else
            tok = new AliasToken(value, startMark, endMark);
        return tok;
    }

    private Token scanTag()
    {
        Mark startMark = reader.getMark();
        int c = reader.peek(1);
        String handle = null;
        String suffix = null;
        if(c == 60)
        {
            reader.forward(2);
            suffix = scanTagUri("tag", startMark);
            c = reader.peek();
            if(c != 62)
            {
                String s = String.valueOf(Character.toChars(c));
                throw new ScannerException("while scanning a tag", startMark, (new StringBuilder()).append("expected '>', but found '").append(s).append("' (").append(c).append(")").toString(), reader.getMark());
            }
            reader.forward();
        } else
        if(Constant.NULL_BL_T_LINEBR.has(c))
        {
            suffix = "!";
            reader.forward();
        } else
        {
            int length = 1;
            boolean useHandle = false;
            do
            {
                if(!Constant.NULL_BL_LINEBR.hasNo(c))
                    break;
                if(c == 33)
                {
                    useHandle = true;
                    break;
                }
                length++;
                c = reader.peek(length);
            } while(true);
            if(useHandle)
            {
                handle = scanTagHandle("tag", startMark);
            } else
            {
                handle = "!";
                reader.forward();
            }
            suffix = scanTagUri("tag", startMark);
        }
        c = reader.peek();
        if(Constant.NULL_BL_LINEBR.hasNo(c))
        {
            String s = String.valueOf(Character.toChars(c));
            throw new ScannerException("while scanning a tag", startMark, (new StringBuilder()).append("expected ' ', but found '").append(s).append("' (").append(c).append(")").toString(), reader.getMark());
        } else
        {
            TagTuple value = new TagTuple(handle, suffix);
            Mark endMark = reader.getMark();
            return new TagToken(value, startMark, endMark);
        }
    }

    private List scanBlockScalar(char style)
    {
        boolean folded = style == '>';
        StringBuilder chunks = new StringBuilder();
        Mark startMark = reader.getMark();
        reader.forward();
        Chomping chompi = scanBlockScalarIndicators(startMark);
        int increment = chompi.getIncrement();
        CommentToken commentToken = scanBlockScalarIgnoredLine(startMark);
        int minIndent = this.indent + 1;
        if(minIndent < 1)
            minIndent = 1;
        String breaks;
        int indent;
        Mark endMark;
        if(increment == -1)
        {
            Object brme[] = scanBlockScalarIndentation();
            breaks = (String)brme[0];
            int maxIndent = ((Integer)brme[1]).intValue();
            endMark = (Mark)brme[2];
            indent = Math.max(minIndent, maxIndent);
        } else
        {
            indent = (minIndent + increment) - 1;
            Object brme[] = scanBlockScalarBreaks(indent);
            breaks = (String)brme[0];
            endMark = (Mark)brme[1];
        }
        String lineBreak = "";
        do
        {
            if(reader.getColumn() != indent || reader.peek() == 0)
                break;
            chunks.append(breaks);
            boolean leadingNonSpace = " \t".indexOf(reader.peek()) == -1;
            int length;
            for(length = 0; Constant.NULL_OR_LINEBR.hasNo(reader.peek(length)); length++);
            chunks.append(reader.prefixForward(length));
            lineBreak = scanLineBreak();
            Object brme[] = scanBlockScalarBreaks(indent);
            breaks = (String)brme[0];
            endMark = (Mark)brme[1];
            if(reader.getColumn() != indent || reader.peek() == 0)
                break;
            if(folded && "\n".equals(lineBreak) && leadingNonSpace && " \t".indexOf(reader.peek()) == -1)
            {
                if(breaks.length() == 0)
                    chunks.append(" ");
            } else
            {
                chunks.append(lineBreak);
            }
        } while(true);
        if(chompi.chompTailIsNotFalse())
            chunks.append(lineBreak);
        if(chompi.chompTailIsTrue())
            chunks.append(breaks);
        ScalarToken scalarToken = new ScalarToken(chunks.toString(), false, startMark, endMark, org.yaml.snakeyaml.DumperOptions.ScalarStyle.createStyle(Character.valueOf(style)));
        return makeTokenList(new Token[] {
            commentToken, scalarToken
        });
    }

    private Chomping scanBlockScalarIndicators(Mark startMark)
    {
        Boolean chomping = null;
        int increment = -1;
        int c = reader.peek();
        if(c == 45 || c == 43)
        {
            if(c == 43)
                chomping = Boolean.TRUE;
            else
                chomping = Boolean.FALSE;
            reader.forward();
            c = reader.peek();
            if(Character.isDigit(c))
            {
                String s = String.valueOf(Character.toChars(c));
                increment = Integer.parseInt(s);
                if(increment == 0)
                    throw new ScannerException("while scanning a block scalar", startMark, "expected indentation indicator in the range 1-9, but found 0", reader.getMark());
                reader.forward();
            }
        } else
        if(Character.isDigit(c))
        {
            String s = String.valueOf(Character.toChars(c));
            increment = Integer.parseInt(s);
            if(increment == 0)
                throw new ScannerException("while scanning a block scalar", startMark, "expected indentation indicator in the range 1-9, but found 0", reader.getMark());
            reader.forward();
            c = reader.peek();
            if(c == 45 || c == 43)
            {
                if(c == 43)
                    chomping = Boolean.TRUE;
                else
                    chomping = Boolean.FALSE;
                reader.forward();
            }
        }
        c = reader.peek();
        if(Constant.NULL_BL_LINEBR.hasNo(c))
        {
            String s = String.valueOf(Character.toChars(c));
            throw new ScannerException("while scanning a block scalar", startMark, (new StringBuilder()).append("expected chomping or indentation indicators, but found ").append(s).append("(").append(c).append(")").toString(), reader.getMark());
        } else
        {
            return new Chomping(chomping, increment);
        }
    }

    private CommentToken scanBlockScalarIgnoredLine(Mark startMark)
    {
        for(; reader.peek() == 32; reader.forward());
        CommentToken commentToken = null;
        if(reader.peek() == 35)
            commentToken = scanComment(CommentType.IN_LINE);
        int c = reader.peek();
        String lineBreak = scanLineBreak();
        if(lineBreak.length() == 0 && c != 0)
        {
            String s = String.valueOf(Character.toChars(c));
            throw new ScannerException("while scanning a block scalar", startMark, (new StringBuilder()).append("expected a comment or a line break, but found ").append(s).append("(").append(c).append(")").toString(), reader.getMark());
        } else
        {
            return commentToken;
        }
    }

    private Object[] scanBlockScalarIndentation()
    {
        StringBuilder chunks = new StringBuilder();
        int maxIndent = 0;
        Mark endMark = reader.getMark();
        do
        {
            if(!Constant.LINEBR.has(reader.peek(), " \r"))
                break;
            if(reader.peek() != 32)
            {
                chunks.append(scanLineBreak());
                endMark = reader.getMark();
            } else
            {
                reader.forward();
                if(reader.getColumn() > maxIndent)
                    maxIndent = reader.getColumn();
            }
        } while(true);
        return (new Object[] {
            chunks.toString(), Integer.valueOf(maxIndent), endMark
        });
    }

    private Object[] scanBlockScalarBreaks(int indent)
    {
        StringBuilder chunks = new StringBuilder();
        Mark endMark = reader.getMark();
        for(int col = reader.getColumn(); col < indent && reader.peek() == 32; col++)
            reader.forward();

        for(String lineBreak = null; (lineBreak = scanLineBreak()).length() != 0;)
        {
            chunks.append(lineBreak);
            endMark = reader.getMark();
            int col = reader.getColumn();
            while(col < indent && reader.peek() == 32) 
            {
                reader.forward();
                col++;
            }
        }

        return (new Object[] {
            chunks.toString(), endMark
        });
    }

    private Token scanFlowScalar(char style)
    {
        boolean _double = style == '"';
        StringBuilder chunks = new StringBuilder();
        Mark startMark = reader.getMark();
        int quote = reader.peek();
        reader.forward();
        chunks.append(scanFlowScalarNonSpaces(_double, startMark));
        for(; reader.peek() != quote; chunks.append(scanFlowScalarNonSpaces(_double, startMark)))
            chunks.append(scanFlowScalarSpaces(startMark));

        reader.forward();
        Mark endMark = reader.getMark();
        return new ScalarToken(chunks.toString(), false, startMark, endMark, org.yaml.snakeyaml.DumperOptions.ScalarStyle.createStyle(Character.valueOf(style)));
    }

    private String scanFlowScalarNonSpaces(boolean doubleQuoted, Mark startMark)
    {
        StringBuilder chunks = new StringBuilder();
        do
        {
            int length;
            for(length = 0; Constant.NULL_BL_T_LINEBR.hasNo(reader.peek(length), "'\"\\"); length++);
            if(length != 0)
                chunks.append(reader.prefixForward(length));
            int c = reader.peek();
            if(!doubleQuoted && c == 39 && reader.peek(1) == 39)
            {
                chunks.append("'");
                reader.forward(2);
            } else
            if(doubleQuoted && c == 39 || !doubleQuoted && "\"\\".indexOf(c) != -1)
            {
                chunks.appendCodePoint(c);
                reader.forward();
            } else
            if(doubleQuoted && c == 92)
            {
                reader.forward();
                c = reader.peek();
                if(!Character.isSupplementaryCodePoint(c) && ESCAPE_REPLACEMENTS.containsKey(Character.valueOf((char)c)))
                {
                    chunks.append((String)ESCAPE_REPLACEMENTS.get(Character.valueOf((char)c)));
                    reader.forward();
                } else
                if(!Character.isSupplementaryCodePoint(c) && ESCAPE_CODES.containsKey(Character.valueOf((char)c)))
                {
                    length = ((Integer)ESCAPE_CODES.get(Character.valueOf((char)c))).intValue();
                    reader.forward();
                    String hex = reader.prefix(length);
                    if(NOT_HEXA.matcher(hex).find())
                        throw new ScannerException("while scanning a double-quoted scalar", startMark, (new StringBuilder()).append("expected escape sequence of ").append(length).append(" hexadecimal numbers, but found: ").append(hex).toString(), reader.getMark());
                    int decimal = Integer.parseInt(hex, 16);
                    String unicode = new String(Character.toChars(decimal));
                    chunks.append(unicode);
                    reader.forward(length);
                } else
                if(scanLineBreak().length() != 0)
                {
                    chunks.append(scanFlowScalarBreaks(startMark));
                } else
                {
                    String s = String.valueOf(Character.toChars(c));
                    throw new ScannerException("while scanning a double-quoted scalar", startMark, (new StringBuilder()).append("found unknown escape character ").append(s).append("(").append(c).append(")").toString(), reader.getMark());
                }
            } else
            {
                return chunks.toString();
            }
        } while(true);
    }

    private String scanFlowScalarSpaces(Mark startMark)
    {
        StringBuilder chunks = new StringBuilder();
        int length;
        for(length = 0; " \t".indexOf(reader.peek(length)) != -1; length++);
        String whitespaces = reader.prefixForward(length);
        int c = reader.peek();
        if(c == 0)
            throw new ScannerException("while scanning a quoted scalar", startMark, "found unexpected end of stream", reader.getMark());
        String lineBreak = scanLineBreak();
        if(lineBreak.length() != 0)
        {
            String breaks = scanFlowScalarBreaks(startMark);
            if(!"\n".equals(lineBreak))
                chunks.append(lineBreak);
            else
            if(breaks.length() == 0)
                chunks.append(" ");
            chunks.append(breaks);
        } else
        {
            chunks.append(whitespaces);
        }
        return chunks.toString();
    }

    private String scanFlowScalarBreaks(Mark startMark)
    {
        StringBuilder chunks = new StringBuilder();
        do
        {
            String prefix = reader.prefix(3);
            if(("---".equals(prefix) || "...".equals(prefix)) && Constant.NULL_BL_T_LINEBR.has(reader.peek(3)))
                throw new ScannerException("while scanning a quoted scalar", startMark, "found unexpected document separator", reader.getMark());
            for(; " \t".indexOf(reader.peek()) != -1; reader.forward());
            String lineBreak = scanLineBreak();
            if(lineBreak.length() != 0)
                chunks.append(lineBreak);
            else
                return chunks.toString();
        } while(true);
    }

    private Token scanPlain()
    {
        StringBuilder chunks = new StringBuilder();
        Mark startMark = reader.getMark();
        Mark endMark = startMark;
        int indent = this.indent + 1;
        String spaces = "";
        do
        {
            int length = 0;
            if(reader.peek() == 35)
                break;
            do
            {
                int c = reader.peek(length);
                if(Constant.NULL_BL_T_LINEBR.has(c) || c == 58 && Constant.NULL_BL_T_LINEBR.has(reader.peek(length + 1), flowLevel == 0 ? "" : ",[]{}") || flowLevel != 0 && ",?[]{}".indexOf(c) != -1)
                    break;
                length++;
            } while(true);
            if(length == 0)
                break;
            allowSimpleKey = false;
            chunks.append(spaces);
            chunks.append(reader.prefixForward(length));
            endMark = reader.getMark();
            spaces = scanPlainSpaces();
        } while(spaces.length() != 0 && reader.peek() != 35 && (flowLevel != 0 || reader.getColumn() >= indent));
        return new ScalarToken(chunks.toString(), startMark, endMark, true);
    }

    private boolean atEndOfPlain()
    {
        int wsLength = 0;
        int wsColumn = reader.getColumn();
        int c;
        while((c = reader.peek(wsLength)) != 0 && Constant.NULL_BL_T_LINEBR.has(c)) 
        {
            wsLength++;
            if(!Constant.LINEBR.has(c) && (c != 13 || reader.peek(wsLength + 1) != 10) && c != 65279)
                wsColumn++;
            else
                wsColumn = 0;
        }
        if(reader.peek(wsLength) == 35 || reader.peek(wsLength + 1) == 0 || flowLevel == 0 && wsColumn < indent)
            return true;
        if(flowLevel == 0)
        {
            for(int extra = 1; (c = reader.peek(wsLength + extra)) != 0 && !Constant.NULL_BL_T_LINEBR.has(c); extra++)
                if(c == 58 && Constant.NULL_BL_T_LINEBR.has(reader.peek(wsLength + extra + 1)))
                    return true;

        }
        return false;
    }

    private String scanPlainSpaces()
    {
        int length;
        for(length = 0; reader.peek(length) == 32 || reader.peek(length) == 9; length++);
        String whitespaces = reader.prefixForward(length);
        String lineBreak = scanLineBreak();
        if(lineBreak.length() != 0)
        {
            allowSimpleKey = true;
            String prefix = reader.prefix(3);
            if("---".equals(prefix) || "...".equals(prefix) && Constant.NULL_BL_T_LINEBR.has(reader.peek(3)))
                return "";
            if(parseComments && atEndOfPlain())
                return "";
            StringBuilder breaks = new StringBuilder();
            do
            {
                for(; reader.peek() == 32; reader.forward());
                String lb = scanLineBreak();
                if(lb.length() != 0)
                {
                    breaks.append(lb);
                    prefix = reader.prefix(3);
                    if("---".equals(prefix) || "...".equals(prefix) && Constant.NULL_BL_T_LINEBR.has(reader.peek(3)))
                        return "";
                } else
                {
                    if(!"\n".equals(lineBreak))
                        return (new StringBuilder()).append(lineBreak).append(breaks).toString();
                    if(breaks.length() == 0)
                        return " ";
                    else
                        return breaks.toString();
                }
            } while(true);
        } else
        {
            return whitespaces;
        }
    }

    private String scanTagHandle(String name, Mark startMark)
    {
        int c = reader.peek();
        if(c != 33)
        {
            String s = String.valueOf(Character.toChars(c));
            throw new ScannerException((new StringBuilder()).append("while scanning a ").append(name).toString(), startMark, (new StringBuilder()).append("expected '!', but found ").append(s).append("(").append(c).append(")").toString(), reader.getMark());
        }
        int length = 1;
        c = reader.peek(length);
        if(c != 32)
        {
            for(; Constant.ALPHA.has(c); c = reader.peek(length))
                length++;

            if(c != 33)
            {
                reader.forward(length);
                String s = String.valueOf(Character.toChars(c));
                throw new ScannerException((new StringBuilder()).append("while scanning a ").append(name).toString(), startMark, (new StringBuilder()).append("expected '!', but found ").append(s).append("(").append(c).append(")").toString(), reader.getMark());
            }
            length++;
        }
        String value = reader.prefixForward(length);
        return value;
    }

    private String scanTagUri(String name, Mark startMark)
    {
        StringBuilder chunks = new StringBuilder();
        int length = 0;
        int c;
        for(c = reader.peek(length); Constant.URI_CHARS.has(c); c = reader.peek(length))
            if(c == 37)
            {
                chunks.append(reader.prefixForward(length));
                length = 0;
                chunks.append(scanUriEscapes(name, startMark));
            } else
            {
                length++;
            }

        if(length != 0)
            chunks.append(reader.prefixForward(length));
        if(chunks.length() == 0)
        {
            String s = String.valueOf(Character.toChars(c));
            throw new ScannerException((new StringBuilder()).append("while scanning a ").append(name).toString(), startMark, (new StringBuilder()).append("expected URI, but found ").append(s).append("(").append(c).append(")").toString(), reader.getMark());
        } else
        {
            return chunks.toString();
        }
    }

    private String scanUriEscapes(String name, Mark startMark)
    {
        int length;
        for(length = 1; reader.peek(length * 3) == 37; length++);
        Mark beginningMark = reader.getMark();
        ByteBuffer buff = ByteBuffer.allocate(length);
        for(; reader.peek() == 37; reader.forward(2))
        {
            reader.forward();
            try
            {
                byte code = (byte)Integer.parseInt(reader.prefix(2), 16);
                buff.put(code);
            }
            catch(NumberFormatException nfe)
            {
                int c1 = reader.peek();
                String s1 = String.valueOf(Character.toChars(c1));
                int c2 = reader.peek(1);
                String s2 = String.valueOf(Character.toChars(c2));
                throw new ScannerException((new StringBuilder()).append("while scanning a ").append(name).toString(), startMark, (new StringBuilder()).append("expected URI escape sequence of 2 hexadecimal numbers, but found ").append(s1).append("(").append(c1).append(") and ").append(s2).append("(").append(c2).append(")").toString(), reader.getMark());
            }
        }

        buff.flip();
        try
        {
            return UriEncoder.decode(buff);
        }
        catch(CharacterCodingException e)
        {
            throw new ScannerException((new StringBuilder()).append("while scanning a ").append(name).toString(), startMark, (new StringBuilder()).append("expected URI in UTF-8: ").append(e.getMessage()).toString(), beginningMark);
        }
    }

    private String scanLineBreak()
    {
        int c = reader.peek();
        if(c == 13 || c == 10 || c == 133)
        {
            if(c == 13 && 10 == reader.peek(1))
                reader.forward(2);
            else
                reader.forward();
            return "\n";
        }
        if(c == 8232 || c == 8233)
        {
            reader.forward();
            return String.valueOf(Character.toChars(c));
        } else
        {
            return "";
        }
    }

    private transient List makeTokenList(Token tokens[])
    {
        List tokenList = new ArrayList();
        for(int ix = 0; ix < tokens.length; ix++)
            if(tokens[ix] != null && (parseComments || !(tokens[ix] instanceof CommentToken)))
                tokenList.add(tokens[ix]);

        return tokenList;
    }

    private static final Pattern NOT_HEXA = Pattern.compile("[^0-9A-Fa-f]");
    public static final Map ESCAPE_REPLACEMENTS;
    public static final Map ESCAPE_CODES;
    private final StreamReader reader;
    private boolean done;
    private int flowLevel;
    private final List tokens;
    private Token lastToken;
    private int tokensTaken;
    private int indent;
    private final ArrayStack indents;
    private final boolean parseComments;
    private final LoaderOptions loaderOptions;
    private boolean allowSimpleKey;
    private final Map possibleSimpleKeys;

    static 
    {
        ESCAPE_REPLACEMENTS = new HashMap();
        ESCAPE_CODES = new HashMap();
        ESCAPE_REPLACEMENTS.put(Character.valueOf('0'), "\0");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('a'), "\007");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('b'), "\b");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('t'), "\t");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('n'), "\n");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('v'), "\013");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('f'), "\f");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('r'), "\r");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('e'), "\033");
        ESCAPE_REPLACEMENTS.put(Character.valueOf(' '), " ");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('"'), "\"");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('\\'), "\\");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('N'), "\205");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('_'), "\240");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('L'), "\u2028");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('P'), "\u2029");
        ESCAPE_CODES.put(Character.valueOf('x'), Integer.valueOf(2));
        ESCAPE_CODES.put(Character.valueOf('u'), Integer.valueOf(4));
        ESCAPE_CODES.put(Character.valueOf('U'), Integer.valueOf(8));
    }
}

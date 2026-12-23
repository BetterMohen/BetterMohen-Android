package org.yaml.snakeyaml.tokens;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.YAMLException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Token {
    private final Mark endMark;
    private final Mark startMark;

    public abstract ID getTokenId();

    public enum ID {
        Alias("<alias>"),
        Anchor("<anchor>"),
        BlockEnd("<block end>"),
        BlockEntry(LatexConstant.MINUS),
        BlockMappingStart("<block mapping start>"),
        BlockSequenceStart("<block sequence start>"),
        Directive("<directive>"),
        DocumentEnd("<document end>"),
        DocumentStart("<document start>"),
        FlowEntry(LatexConstant.COMMA),
        FlowMappingEnd("}"),
        FlowMappingStart(LatexConstant.Brace_Left),
        FlowSequenceEnd(LatexConstant.Bracket_Right),
        FlowSequenceStart(LatexConstant.Bracket_Left),
        Key("?"),
        Scalar("<scalar>"),
        StreamEnd("<stream end>"),
        StreamStart("<stream start>"),
        Tag("<tag>"),
        Value(LatexConstant.Colon),
        Whitespace("<whitespace>"),
        Comment("#"),
        Error("<error>");

        private final String description;

        ID(String str) {
            this.description = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.description;
        }
    }

    public Token(Mark mark, Mark mark2) {
        if (mark == null || mark2 == null) {
            throw new YAMLException("Token requires marks.");
        }
        this.startMark = mark;
        this.endMark = mark2;
    }

    public Mark getStartMark() {
        return this.startMark;
    }

    public Mark getEndMark() {
        return this.endMark;
    }
}

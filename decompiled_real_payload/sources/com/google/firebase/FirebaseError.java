package com.google.firebase;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processMth(ProcessKotlinInternals.java:93)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.visit(ProcessKotlinInternals.java:84)
    */
/* loaded from: classes3.dex */
public class FirebaseError {
    public static final int ERROR_ACCOUNT_EXISTS_WITH_DIFFERENT_CREDENTIAL = 17012;
    public static final int ERROR_APP_NOT_AUTHORIZED = 17028;
    public static final int ERROR_CREDENTIAL_ALREADY_IN_USE = 17025;
    public static final int ERROR_CUSTOM_TOKEN_MISMATCH = 17002;
    public static final int ERROR_EMAIL_ALREADY_IN_USE = 17007;
    public static final int ERROR_INTERNAL_ERROR = 17499;
    public static final int ERROR_INVALID_API_KEY = 17023;
    public static final int ERROR_INVALID_CREDENTIAL = 17004;
    public static final int ERROR_INVALID_CUSTOM_TOKEN = 17000;
    public static final int ERROR_INVALID_EMAIL = 17008;
    public static final int ERROR_INVALID_USER_TOKEN = 17017;
    public static final int ERROR_NETWORK_REQUEST_FAILED = 17020;
    public static final int ERROR_NO_SIGNED_IN_USER = 17495;
    public static final int ERROR_NO_SUCH_PROVIDER = 17016;
    public static final int ERROR_OPERATION_NOT_ALLOWED = 17006;
    public static final int ERROR_PROVIDER_ALREADY_LINKED = 17015;
    public static final int ERROR_REQUIRES_RECENT_LOGIN = 17014;
    public static final int ERROR_TOO_MANY_REQUESTS = 17010;
    public static final int ERROR_USER_DISABLED = 17005;
    public static final int ERROR_USER_MISMATCH = 17024;
    public static final int ERROR_USER_NOT_FOUND = 17011;
    public static final int ERROR_USER_TOKEN_EXPIRED = 17021;
    public static final int ERROR_WEAK_PASSWORD = 17026;
    public static final int ERROR_WRONG_PASSWORD = 17009;
    private int errorCode;

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (717484330 > 10487816) in method: com.google.firebase.FirebaseError.<init>(int):void, file: classes3.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition > limit: (717484330 > 10487816)
        	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
        	at java.base/java.nio.Buffer.position(Unknown Source)
        	at java.base/java.nio.ByteBuffer.position(Unknown Source)
        	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
        	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
        	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
        	... 6 more
        */
    public FirebaseError(int r1) {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (717484330 > 10487816) in method: com.google.firebase.FirebaseError.<init>(int):void, file: classes3.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.FirebaseError.<init>(int):void");
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-1070851100 < 0) in method: com.google.firebase.FirebaseError.getErrorCode():int, file: classes3.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-1070851100 < 0)
        	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
        	at java.base/java.nio.Buffer.position(Unknown Source)
        	at java.base/java.nio.ByteBuffer.position(Unknown Source)
        	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
        	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
        	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
        	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
        	... 6 more
        */
    public int getErrorCode() {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-1070851100 < 0) in method: com.google.firebase.FirebaseError.getErrorCode():int, file: classes3.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.FirebaseError.getErrorCode():int");
    }
}

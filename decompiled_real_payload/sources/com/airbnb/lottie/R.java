package com.airbnb.lottie;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processMth(ProcessKotlinInternals.java:93)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.visit(ProcessKotlinInternals.java:84)
    */
/* loaded from: classes.dex */
public final class R {

    public static final class attr {
        public static int lottieAnimationViewStyle = 0x7f0302d2;
        public static int lottie_asyncUpdates = 0x7f0302d3;
        public static int lottie_autoPlay = 0x7f0302d4;
        public static int lottie_cacheComposition = 0x7f0302d5;
        public static int lottie_clipToCompositionBounds = 0x7f0302d6;
        public static int lottie_colorFilter = 0x7f0302d7;
        public static int lottie_defaultFontFileExtension = 0x7f0302d8;
        public static int lottie_enableMergePathsForKitKatAndAbove = 0x7f0302d9;
        public static int lottie_fallbackRes = 0x7f0302da;
        public static int lottie_fileName = 0x7f0302db;
        public static int lottie_ignoreDisabledSystemAnimations = 0x7f0302dc;
        public static int lottie_imageAssetsFolder = 0x7f0302dd;
        public static int lottie_loop = 0x7f0302de;
        public static int lottie_progress = 0x7f0302df;
        public static int lottie_rawRes = 0x7f0302e0;
        public static int lottie_renderMode = 0x7f0302e1;
        public static int lottie_repeatCount = 0x7f0302e2;
        public static int lottie_repeatMode = 0x7f0302e3;
        public static int lottie_speed = 0x7f0302e4;
        public static int lottie_url = 0x7f0302e5;
        public static int lottie_useCompositionFrameRate = 0x7f0302e6;

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-191700848 < 0) in method: com.airbnb.lottie.R.attr.<init>():void, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-191700848 < 0)
            	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
            	at java.base/java.nio.Buffer.position(Unknown Source)
            	at java.base/java.nio.ByteBuffer.position(Unknown Source)
            	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
            	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
            	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
            	... 7 more
            */
        private attr() {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-191700848 < 0) in method: com.airbnb.lottie.R.attr.<init>():void, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.R.attr.<init>():void");
        }
    }

    public static final class id {
        public static int automatic = 0x7f080059;
        public static int disabled = 0x7f0800b9;
        public static int enabled = 0x7f0800cd;
        public static int hardware = 0x7f0800f7;
        public static int lottie_layer_name = 0x7f080129;
        public static int restart = 0x7f0801a9;
        public static int reverse = 0x7f0801aa;
        public static int software = 0x7f0801d9;

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-385910002 < 0) in method: com.airbnb.lottie.R.id.<init>():void, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-385910002 < 0)
            	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
            	at java.base/java.nio.Buffer.position(Unknown Source)
            	at java.base/java.nio.ByteBuffer.position(Unknown Source)
            	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
            	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
            	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
            	... 7 more
            */
        private id() {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-385910002 < 0) in method: com.airbnb.lottie.R.id.<init>():void, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.R.id.<init>():void");
        }
    }

    public static final class styleable {
        public static int[] LottieAnimationView = null;
        public static int LottieAnimationView_lottie_asyncUpdates = 0x00000000;
        public static int LottieAnimationView_lottie_autoPlay = 0x00000001;
        public static int LottieAnimationView_lottie_cacheComposition = 0x00000002;
        public static int LottieAnimationView_lottie_clipToCompositionBounds = 0x00000003;
        public static int LottieAnimationView_lottie_colorFilter = 0x00000004;
        public static int LottieAnimationView_lottie_defaultFontFileExtension = 0x00000005;
        public static int LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove = 0x00000006;
        public static int LottieAnimationView_lottie_fallbackRes = 0x00000007;
        public static int LottieAnimationView_lottie_fileName = 0x00000008;
        public static int LottieAnimationView_lottie_ignoreDisabledSystemAnimations = 0x00000009;
        public static int LottieAnimationView_lottie_imageAssetsFolder = 0x0000000a;
        public static int LottieAnimationView_lottie_loop = 0x0000000b;
        public static int LottieAnimationView_lottie_progress = 0x0000000c;
        public static int LottieAnimationView_lottie_rawRes = 0x0000000d;
        public static int LottieAnimationView_lottie_renderMode = 0x0000000e;
        public static int LottieAnimationView_lottie_repeatCount = 0x0000000f;
        public static int LottieAnimationView_lottie_repeatMode = 0x00000010;
        public static int LottieAnimationView_lottie_speed = 0x00000011;
        public static int LottieAnimationView_lottie_url = 0x00000012;
        public static int LottieAnimationView_lottie_useCompositionFrameRate = 0x00000013;

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (179630546 > 10664496) in method: com.airbnb.lottie.R.styleable.<init>():void, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (179630546 > 10664496)
            	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
            	at java.base/java.nio.Buffer.position(Unknown Source)
            	at java.base/java.nio.ByteBuffer.position(Unknown Source)
            	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
            	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
            	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
            	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
            	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
            	... 7 more
            */
        private styleable() {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (179630546 > 10664496) in method: com.airbnb.lottie.R.styleable.<init>():void, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.R.styleable.<init>():void");
        }
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (631427756 > 10664496) in method: com.airbnb.lottie.R.<init>():void, file: classes.dex
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        Caused by: java.lang.IllegalArgumentException: newPosition > limit: (631427756 > 10664496)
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
    private R() {
        /*
        // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (631427756 > 10664496) in method: com.airbnb.lottie.R.<init>():void, file: classes.dex
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.R.<init>():void");
    }
}

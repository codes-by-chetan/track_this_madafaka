package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processMth(ProcessKotlinInternals.java:93)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.visit(ProcessKotlinInternals.java:84)
    */
/* loaded from: classes.dex */
public interface IWorkManagerImpl extends IInterface {
    public static final String DESCRIPTOR = null;

    public static class Default implements IWorkManagerImpl {
        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (2013516556 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.asBinder():android.os.IBinder, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (2013516556 > 10664496)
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
        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (2013516556 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.asBinder():android.os.IBinder, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Default.asBinder():android.os.IBinder");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (290147056 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.cancelAllWork(androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (290147056 > 10664496)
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
        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void cancelAllWork(androidx.work.multiprocess.IWorkManagerImplCallback r1) throws android.os.RemoteException {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (290147056 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.cancelAllWork(androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Default.cancelAllWork(androidx.work.multiprocess.IWorkManagerImplCallback):void");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-1639733182 < 0) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.cancelAllWorkByTag(java.lang.String, androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-1639733182 < 0)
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
        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void cancelAllWorkByTag(java.lang.String r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-1639733182 < 0) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.cancelAllWorkByTag(java.lang.String, androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Default.cancelAllWorkByTag(java.lang.String, androidx.work.multiprocess.IWorkManagerImplCallback):void");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-436407872 < 0) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.cancelUniqueWork(java.lang.String, androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-436407872 < 0)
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
        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void cancelUniqueWork(java.lang.String r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-436407872 < 0) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.cancelUniqueWork(java.lang.String, androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Default.cancelUniqueWork(java.lang.String, androidx.work.multiprocess.IWorkManagerImplCallback):void");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-1339952108 < 0) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.cancelWorkById(java.lang.String, androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-1339952108 < 0)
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
        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void cancelWorkById(java.lang.String r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-1339952108 < 0) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.cancelWorkById(java.lang.String, androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Default.cancelWorkById(java.lang.String, androidx.work.multiprocess.IWorkManagerImplCallback):void");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1153957809 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.enqueueContinuation(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1153957809 > 10664496)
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
        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void enqueueContinuation(byte[] r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1153957809 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.enqueueContinuation(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Default.enqueueContinuation(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1817705106 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.enqueueWorkRequests(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1817705106 > 10664496)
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
        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void enqueueWorkRequests(byte[] r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1817705106 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.enqueueWorkRequests(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Default.enqueueWorkRequests(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (828625508 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.queryWorkInfo(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (828625508 > 10664496)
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
        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void queryWorkInfo(byte[] r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (828625508 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.queryWorkInfo(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Default.queryWorkInfo(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1732943050 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.setForegroundAsync(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1732943050 > 10664496)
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
        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void setForegroundAsync(byte[] r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1732943050 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.setForegroundAsync(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Default.setForegroundAsync(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1761804028 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.setProgress(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1761804028 > 10664496)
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
        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void setProgress(byte[] r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1761804028 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.setProgress(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Default.setProgress(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-277143894 < 0) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.updateUniquePeriodicWorkRequest(java.lang.String, byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-277143894 < 0)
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
        @Override // androidx.work.multiprocess.IWorkManagerImpl
        public void updateUniquePeriodicWorkRequest(java.lang.String r1, byte[] r2, androidx.work.multiprocess.IWorkManagerImplCallback r3) throws android.os.RemoteException {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-277143894 < 0) in method: androidx.work.multiprocess.IWorkManagerImpl.Default.updateUniquePeriodicWorkRequest(java.lang.String, byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Default.updateUniquePeriodicWorkRequest(java.lang.String, byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void");
        }
    }

    public static abstract class Stub extends Binder implements IWorkManagerImpl {
        static final int TRANSACTION_cancelAllWork = 7;
        static final int TRANSACTION_cancelAllWorkByTag = 5;
        static final int TRANSACTION_cancelUniqueWork = 6;
        static final int TRANSACTION_cancelWorkById = 4;
        static final int TRANSACTION_enqueueContinuation = 3;
        static final int TRANSACTION_enqueueWorkRequests = 1;
        static final int TRANSACTION_queryWorkInfo = 8;
        static final int TRANSACTION_setForegroundAsync = 10;
        static final int TRANSACTION_setProgress = 9;
        static final int TRANSACTION_updateUniquePeriodicWorkRequest = 2;

        private static class Proxy implements IWorkManagerImpl {
            private IBinder mRemote;

            /*  JADX ERROR: Method load error
                jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1072882106 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.<init>(android.os.IBinder):void, file: classes.dex
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
                Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1072882106 > 10664496)
                	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
                	at java.base/java.nio.Buffer.position(Unknown Source)
                	at java.base/java.nio.ByteBuffer.position(Unknown Source)
                	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
                	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
                	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
                	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
                	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
                	... 2 more
                */
            Proxy(android.os.IBinder r1) {
                /*
                // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1072882106 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.<init>(android.os.IBinder):void, file: classes.dex
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.<init>(android.os.IBinder):void");
            }

            /*  JADX ERROR: Method load error
                jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1291125320 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.asBinder():android.os.IBinder, file: classes.dex
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
                Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1291125320 > 10664496)
                	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
                	at java.base/java.nio.Buffer.position(Unknown Source)
                	at java.base/java.nio.ByteBuffer.position(Unknown Source)
                	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
                	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
                	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
                	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
                	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
                	... 2 more
                */
            @Override // android.os.IInterface
            public android.os.IBinder asBinder() {
                /*
                // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1291125320 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.asBinder():android.os.IBinder, file: classes.dex
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.asBinder():android.os.IBinder");
            }

            /*  JADX ERROR: Method load error
                jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1350489330 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.cancelAllWork(androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
                Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1350489330 > 10664496)
                	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
                	at java.base/java.nio.Buffer.position(Unknown Source)
                	at java.base/java.nio.ByteBuffer.position(Unknown Source)
                	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
                	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
                	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
                	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
                	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
                	... 2 more
                */
            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void cancelAllWork(androidx.work.multiprocess.IWorkManagerImplCallback r1) throws android.os.RemoteException {
                /*
                // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1350489330 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.cancelAllWork(androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.cancelAllWork(androidx.work.multiprocess.IWorkManagerImplCallback):void");
            }

            /*  JADX ERROR: Method load error
                jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-594449096 < 0) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.cancelAllWorkByTag(java.lang.String, androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
                Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-594449096 < 0)
                	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
                	at java.base/java.nio.Buffer.position(Unknown Source)
                	at java.base/java.nio.ByteBuffer.position(Unknown Source)
                	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
                	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
                	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
                	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
                	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
                	... 2 more
                */
            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void cancelAllWorkByTag(java.lang.String r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
                /*
                // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-594449096 < 0) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.cancelAllWorkByTag(java.lang.String, androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.cancelAllWorkByTag(java.lang.String, androidx.work.multiprocess.IWorkManagerImplCallback):void");
            }

            /*  JADX ERROR: Method load error
                jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-478112100 < 0) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.cancelUniqueWork(java.lang.String, androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
                Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-478112100 < 0)
                	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
                	at java.base/java.nio.Buffer.position(Unknown Source)
                	at java.base/java.nio.ByteBuffer.position(Unknown Source)
                	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
                	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
                	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
                	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
                	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
                	... 2 more
                */
            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void cancelUniqueWork(java.lang.String r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
                /*
                // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-478112100 < 0) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.cancelUniqueWork(java.lang.String, androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.cancelUniqueWork(java.lang.String, androidx.work.multiprocess.IWorkManagerImplCallback):void");
            }

            /*  JADX ERROR: Method load error
                jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (436660255 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.cancelWorkById(java.lang.String, androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
                Caused by: java.lang.IllegalArgumentException: newPosition > limit: (436660255 > 10664496)
                	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
                	at java.base/java.nio.Buffer.position(Unknown Source)
                	at java.base/java.nio.ByteBuffer.position(Unknown Source)
                	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
                	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
                	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
                	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
                	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
                	... 2 more
                */
            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void cancelWorkById(java.lang.String r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
                /*
                // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (436660255 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.cancelWorkById(java.lang.String, androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.cancelWorkById(java.lang.String, androidx.work.multiprocess.IWorkManagerImplCallback):void");
            }

            /*  JADX ERROR: Method load error
                jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (2120895206 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.enqueueContinuation(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
                Caused by: java.lang.IllegalArgumentException: newPosition > limit: (2120895206 > 10664496)
                	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
                	at java.base/java.nio.Buffer.position(Unknown Source)
                	at java.base/java.nio.ByteBuffer.position(Unknown Source)
                	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
                	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
                	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
                	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
                	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
                	... 2 more
                */
            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void enqueueContinuation(byte[] r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
                /*
                // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (2120895206 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.enqueueContinuation(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.enqueueContinuation(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void");
            }

            /*  JADX ERROR: Method load error
                jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1033111825 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.enqueueWorkRequests(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
                Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1033111825 > 10664496)
                	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
                	at java.base/java.nio.Buffer.position(Unknown Source)
                	at java.base/java.nio.ByteBuffer.position(Unknown Source)
                	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
                	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
                	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
                	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
                	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
                	... 2 more
                */
            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void enqueueWorkRequests(byte[] r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
                /*
                // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1033111825 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.enqueueWorkRequests(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.enqueueWorkRequests(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void");
            }

            /*  JADX ERROR: Method load error
                jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (771983226 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.getInterfaceDescriptor():java.lang.String, file: classes.dex
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
                Caused by: java.lang.IllegalArgumentException: newPosition > limit: (771983226 > 10664496)
                	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
                	at java.base/java.nio.Buffer.position(Unknown Source)
                	at java.base/java.nio.ByteBuffer.position(Unknown Source)
                	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
                	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
                	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
                	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
                	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
                	... 2 more
                */
            public java.lang.String getInterfaceDescriptor() {
                /*
                // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (771983226 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.getInterfaceDescriptor():java.lang.String, file: classes.dex
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.getInterfaceDescriptor():java.lang.String");
            }

            /*  JADX ERROR: Method load error
                jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-1002746936 < 0) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.queryWorkInfo(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
                Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-1002746936 < 0)
                	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
                	at java.base/java.nio.Buffer.position(Unknown Source)
                	at java.base/java.nio.ByteBuffer.position(Unknown Source)
                	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
                	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
                	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
                	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
                	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
                	... 2 more
                */
            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void queryWorkInfo(byte[] r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
                /*
                // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-1002746936 < 0) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.queryWorkInfo(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.queryWorkInfo(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void");
            }

            /*  JADX ERROR: Method load error
                jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1064646398 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.setForegroundAsync(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
                Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1064646398 > 10664496)
                	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
                	at java.base/java.nio.Buffer.position(Unknown Source)
                	at java.base/java.nio.ByteBuffer.position(Unknown Source)
                	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
                	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
                	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
                	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
                	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
                	... 2 more
                */
            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void setForegroundAsync(byte[] r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
                /*
                // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1064646398 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.setForegroundAsync(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.setForegroundAsync(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void");
            }

            /*  JADX ERROR: Method load error
                jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-921784962 < 0) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.setProgress(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
                Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-921784962 < 0)
                	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
                	at java.base/java.nio.Buffer.position(Unknown Source)
                	at java.base/java.nio.ByteBuffer.position(Unknown Source)
                	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
                	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
                	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
                	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
                	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
                	... 2 more
                */
            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void setProgress(byte[] r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
                /*
                // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-921784962 < 0) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.setProgress(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.setProgress(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void");
            }

            /*  JADX ERROR: Method load error
                jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-345708158 < 0) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.updateUniquePeriodicWorkRequest(java.lang.String, byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
                Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-345708158 < 0)
                	at java.base/java.nio.Buffer.createPositionException(Unknown Source)
                	at java.base/java.nio.Buffer.position(Unknown Source)
                	at java.base/java.nio.ByteBuffer.position(Unknown Source)
                	at jadx.plugins.input.dex.sections.SectionReader.skip(SectionReader.java:92)
                	at jadx.plugins.input.dex.insns.DexInsnFormat$30.skip(DexInsnFormat.java:358)
                	at jadx.plugins.input.dex.sections.DexCodeReader.skip(DexCodeReader.java:105)
                	at jadx.plugins.input.dex.sections.DexCodeReader.visitInstructions(DexCodeReader.java:89)
                	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:157)
                	... 2 more
                */
            @Override // androidx.work.multiprocess.IWorkManagerImpl
            public void updateUniquePeriodicWorkRequest(java.lang.String r1, byte[] r2, androidx.work.multiprocess.IWorkManagerImplCallback r3) throws android.os.RemoteException {
                /*
                // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-345708158 < 0) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.updateUniquePeriodicWorkRequest(java.lang.String, byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Stub.Proxy.updateUniquePeriodicWorkRequest(java.lang.String, byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void");
            }
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1425083556 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.asInterface(android.os.IBinder):androidx.work.multiprocess.IWorkManagerImpl, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1425083556 > 10664496)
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
        public static androidx.work.multiprocess.IWorkManagerImpl asInterface(android.os.IBinder r0) {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1425083556 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.asInterface(android.os.IBinder):androidx.work.multiprocess.IWorkManagerImpl, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Stub.asInterface(android.os.IBinder):androidx.work.multiprocess.IWorkManagerImpl");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (513668078 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.asBinder():android.os.IBinder, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (513668078 > 10664496)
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
        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (513668078 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.asBinder():android.os.IBinder, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Stub.asBinder():android.os.IBinder");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (538137169 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.onTransact(int, android.os.Parcel, android.os.Parcel, int):boolean, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (538137169 > 10664496)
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
        @Override // android.os.Binder
        public boolean onTransact(int r1, android.os.Parcel r2, android.os.Parcel r3, int r4) throws android.os.RemoteException {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (538137169 > 10664496) in method: androidx.work.multiprocess.IWorkManagerImpl.Stub.onTransact(int, android.os.Parcel, android.os.Parcel, int):boolean, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IWorkManagerImpl.Stub.onTransact(int, android.os.Parcel, android.os.Parcel, int):boolean");
        }
    }

    void cancelAllWork(IWorkManagerImplCallback callback) throws RemoteException;

    void cancelAllWorkByTag(String tag, IWorkManagerImplCallback callback) throws RemoteException;

    void cancelUniqueWork(String name, IWorkManagerImplCallback callback) throws RemoteException;

    void cancelWorkById(String id, IWorkManagerImplCallback callback) throws RemoteException;

    void enqueueContinuation(byte[] request, IWorkManagerImplCallback callback) throws RemoteException;

    void enqueueWorkRequests(byte[] request, IWorkManagerImplCallback callback) throws RemoteException;

    void queryWorkInfo(byte[] request, IWorkManagerImplCallback callback) throws RemoteException;

    void setForegroundAsync(byte[] request, IWorkManagerImplCallback callback) throws RemoteException;

    void setProgress(byte[] request, IWorkManagerImplCallback callback) throws RemoteException;

    void updateUniquePeriodicWorkRequest(String name, byte[] request, IWorkManagerImplCallback callback) throws RemoteException;
}

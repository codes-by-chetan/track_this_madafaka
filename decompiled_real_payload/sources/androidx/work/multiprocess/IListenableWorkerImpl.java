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
public interface IListenableWorkerImpl extends IInterface {
    public static final String DESCRIPTOR = null;

    public static class Default implements IListenableWorkerImpl {
        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (946902928 > 10664496) in method: androidx.work.multiprocess.IListenableWorkerImpl.Default.asBinder():android.os.IBinder, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (946902928 > 10664496)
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
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (946902928 > 10664496) in method: androidx.work.multiprocess.IListenableWorkerImpl.Default.asBinder():android.os.IBinder, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IListenableWorkerImpl.Default.asBinder():android.os.IBinder");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (484648033 > 10664496) in method: androidx.work.multiprocess.IListenableWorkerImpl.Default.interrupt(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (484648033 > 10664496)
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
        @Override // androidx.work.multiprocess.IListenableWorkerImpl
        public void interrupt(byte[] r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (484648033 > 10664496) in method: androidx.work.multiprocess.IListenableWorkerImpl.Default.interrupt(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IListenableWorkerImpl.Default.interrupt(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1541826426 > 10664496) in method: androidx.work.multiprocess.IListenableWorkerImpl.Default.startWork(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1541826426 > 10664496)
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
        @Override // androidx.work.multiprocess.IListenableWorkerImpl
        public void startWork(byte[] r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1541826426 > 10664496) in method: androidx.work.multiprocess.IListenableWorkerImpl.Default.startWork(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IListenableWorkerImpl.Default.startWork(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void");
        }
    }

    public static abstract class Stub extends Binder implements IListenableWorkerImpl {
        static final int TRANSACTION_interrupt = 2;
        static final int TRANSACTION_startWork = 1;

        private static class Proxy implements IListenableWorkerImpl {
            private IBinder mRemote;

            /*  JADX ERROR: Method load error
                jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-985246708 < 0) in method: androidx.work.multiprocess.IListenableWorkerImpl.Stub.Proxy.<init>(android.os.IBinder):void, file: classes.dex
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
                Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-985246708 < 0)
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
                // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-985246708 < 0) in method: androidx.work.multiprocess.IListenableWorkerImpl.Stub.Proxy.<init>(android.os.IBinder):void, file: classes.dex
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IListenableWorkerImpl.Stub.Proxy.<init>(android.os.IBinder):void");
            }

            /*  JADX ERROR: Method load error
                jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (988441204 > 10664496) in method: androidx.work.multiprocess.IListenableWorkerImpl.Stub.Proxy.asBinder():android.os.IBinder, file: classes.dex
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
                Caused by: java.lang.IllegalArgumentException: newPosition > limit: (988441204 > 10664496)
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
                // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (988441204 > 10664496) in method: androidx.work.multiprocess.IListenableWorkerImpl.Stub.Proxy.asBinder():android.os.IBinder, file: classes.dex
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IListenableWorkerImpl.Stub.Proxy.asBinder():android.os.IBinder");
            }

            /*  JADX ERROR: Method load error
                jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (964089248 > 10664496) in method: androidx.work.multiprocess.IListenableWorkerImpl.Stub.Proxy.getInterfaceDescriptor():java.lang.String, file: classes.dex
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
                Caused by: java.lang.IllegalArgumentException: newPosition > limit: (964089248 > 10664496)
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
                // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (964089248 > 10664496) in method: androidx.work.multiprocess.IListenableWorkerImpl.Stub.Proxy.getInterfaceDescriptor():java.lang.String, file: classes.dex
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IListenableWorkerImpl.Stub.Proxy.getInterfaceDescriptor():java.lang.String");
            }

            /*  JADX ERROR: Method load error
                jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1353819414 > 10664496) in method: androidx.work.multiprocess.IListenableWorkerImpl.Stub.Proxy.interrupt(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
                Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1353819414 > 10664496)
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
            @Override // androidx.work.multiprocess.IListenableWorkerImpl
            public void interrupt(byte[] r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
                /*
                // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1353819414 > 10664496) in method: androidx.work.multiprocess.IListenableWorkerImpl.Stub.Proxy.interrupt(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IListenableWorkerImpl.Stub.Proxy.interrupt(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void");
            }

            /*  JADX ERROR: Method load error
                jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-950699429 < 0) in method: androidx.work.multiprocess.IListenableWorkerImpl.Stub.Proxy.startWork(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
                	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
                Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-950699429 < 0)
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
            @Override // androidx.work.multiprocess.IListenableWorkerImpl
            public void startWork(byte[] r1, androidx.work.multiprocess.IWorkManagerImplCallback r2) throws android.os.RemoteException {
                /*
                // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-950699429 < 0) in method: androidx.work.multiprocess.IListenableWorkerImpl.Stub.Proxy.startWork(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void, file: classes.dex
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IListenableWorkerImpl.Stub.Proxy.startWork(byte[], androidx.work.multiprocess.IWorkManagerImplCallback):void");
            }
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (664932798 > 10664496) in method: androidx.work.multiprocess.IListenableWorkerImpl.Stub.asInterface(android.os.IBinder):androidx.work.multiprocess.IListenableWorkerImpl, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (664932798 > 10664496)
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
        public static androidx.work.multiprocess.IListenableWorkerImpl asInterface(android.os.IBinder r0) {
            /*
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (664932798 > 10664496) in method: androidx.work.multiprocess.IListenableWorkerImpl.Stub.asInterface(android.os.IBinder):androidx.work.multiprocess.IListenableWorkerImpl, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IListenableWorkerImpl.Stub.asInterface(android.os.IBinder):androidx.work.multiprocess.IListenableWorkerImpl");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition < 0: (-735904892 < 0) in method: androidx.work.multiprocess.IListenableWorkerImpl.Stub.asBinder():android.os.IBinder, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition < 0: (-735904892 < 0)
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
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition < 0: (-735904892 < 0) in method: androidx.work.multiprocess.IListenableWorkerImpl.Stub.asBinder():android.os.IBinder, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IListenableWorkerImpl.Stub.asBinder():android.os.IBinder");
        }

        /*  JADX ERROR: Method load error
            jadx.core.utils.exceptions.DecodeException: Load method exception: IllegalArgumentException: newPosition > limit: (1980389968 > 10664496) in method: androidx.work.multiprocess.IListenableWorkerImpl.Stub.onTransact(int, android.os.Parcel, android.os.Parcel, int):boolean, file: classes.dex
            	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:167)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:445)
            	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:451)
            	at jadx.core.ProcessClass.process(ProcessClass.java:69)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
            Caused by: java.lang.IllegalArgumentException: newPosition > limit: (1980389968 > 10664496)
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
            // Can't load method instructions: Load method exception: IllegalArgumentException: newPosition > limit: (1980389968 > 10664496) in method: androidx.work.multiprocess.IListenableWorkerImpl.Stub.onTransact(int, android.os.Parcel, android.os.Parcel, int):boolean, file: classes.dex
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.multiprocess.IListenableWorkerImpl.Stub.onTransact(int, android.os.Parcel, android.os.Parcel, int):boolean");
        }
    }

    void interrupt(byte[] request, IWorkManagerImplCallback callback) throws RemoteException;

    void startWork(byte[] request, IWorkManagerImplCallback callback) throws RemoteException;
}

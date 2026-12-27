package io.github.logeshlodi.javacore.practice.threads;


public class MultithreadingAllMethodsExample {

	public static void main(String[] args) {
		Thread firstThread=Thread.currentThread();
		System.out.println("default Thread is "+firstThread);
        firstThread.setName("Omprakash");
		System.out.println("modified Thread is "+firstThread);
		Thread.State state=firstThread.getState();
		System.out.println("defalut State "+state);
		ThreadGroup tg=firstThread.getThreadGroup();
		System.out.println("ThreadGruop is "+tg);
		ThreadGroup tgp=tg.getParent();
		System.out.println("parent thread Group tg "+tgp);
		Thread thread=new Thread();
		System.out.println("defaut name of prog created is "+thread.getName());
	    System.out.println("State name of t1 "+thread.getState());
	    System.out.println("value of max pri "+Thread.MAX_PRIORITY);
	    System.out.println("value of norm pri "+Thread.NORM_PRIORITY);
	    System.out.println("value of min pri "+Thread.MIN_PRIORITY);
	}

}


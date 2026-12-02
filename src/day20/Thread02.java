package day20;

public class Thread02 {

	public static void main(String[] args) {
		//Runnable 구현방법
		System.out.println("main () > "+ Thread.currentThread().getName());
		
		MyThread2 th = new MyThread2();
		//interface 로 구현한 스레드 객체는 Thread 실제 객체가 없어서 실행이 안됨
		//Thread 객체를 따로 만들어 넣어줘야 함.
		Thread t = new Thread(th);
		t.start();
		
		try {
			t.join();
			Thread.sleep(1000); // 1초 =1000
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		//t 스레드에서 실행된 결과에 따라 t2 객체의 값에 반영
		// join(): 스레드가 실행을 마칠 때까지 다른 스레드를 대기 상대토 만듬
		
		
		Thread t2 = new Thread(new MyThread2());
		t2.start();
		try {
			t2.join();
			Thread.sleep(1000);
			
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		
		System.out.println("main end!");
		
		
		

	}

}
class MyThread2 implements Runnable{

	@Override
	public void run() {
		// 구현체라 super가 없다.
		//1~2000까지 반복 출력
		for(int i =1; i<=2000;i++) {
			System.out.println(i+ ".thread >" + Thread.currentThread().getName());
		}
		
	}
	
}
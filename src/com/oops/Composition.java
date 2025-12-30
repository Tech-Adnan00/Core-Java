package com.oops;

class Engine{
	void Start() {
		System.out.println("engine  is  start ");
	}
}


class Bus{
Engine engine =new Engine();
void show(){
	engine.Start();
    System.out.println("and car is running");
}
}

public class Composition {
	public static void main(String[] args) {
		Bus bus=new Bus();
		bus.show();
	}
}


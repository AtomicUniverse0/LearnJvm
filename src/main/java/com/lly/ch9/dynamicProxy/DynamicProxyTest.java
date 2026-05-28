package com.lly.ch9.dynamicProxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class DynamicProxyTest {
    public interface IHello{
        void sayHello();
    }

    static public class Hello implements IHello{
        @Override
        public void sayHello(){
            System.out.println("hello, this is the instance");
        }
    }

    static public class DynamicProxy implements InvocationHandler{
        private Object instance;

        public Object bind(Object originalInstance){
            this.instance = originalInstance;
            return Proxy.newProxyInstance(
                    originalInstance.getClass().getClassLoader(),
                    originalInstance.getClass().getInterfaces(),
                    this
                    );
        }

        @Override
        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
            System.out.println("welcome");
            return method.invoke(instance, args);
        }
    }

    public static void main(String[] args) {
        IHello hello = (IHello) new DynamicProxy().bind(new Hello());
        hello.sayHello();
    }
}
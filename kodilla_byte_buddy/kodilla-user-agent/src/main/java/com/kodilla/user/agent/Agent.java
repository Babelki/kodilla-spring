package com.kodilla.user.agent;

import java.lang.instrument.Instrumentation;

import net.bytebuddy.agent.builder.AgentBuilder;
import net.bytebuddy.agent.builder.AgentBuilder.Default;
import net.bytebuddy.asm.Advice;
import net.bytebuddy.matcher.ElementMatchers;

public class Agent {
	
	 public static void premain(String args, Instrumentation instrumentation) {
		 System.out.println("User agent is running.");  
		 
		 AgentBuilder agentBuilder = new Default()
				 .type(ElementMatchers.named("com.kodilla.bytebuddy.User"))
				 .transform(((builder, typeDescription, classLoader, module, protectionDomain) -> {
	                    System.out.println("Class " + typeDescription);
	                    return builder.visit(Advice.to(UserMethodMonitor.class).on(ElementMatchers.named("doSomething")));   
				 }));
		 agentBuilder.installOn(instrumentation);
	 }
	 
	 public static void agentmain(String args, Instrumentation instrumentation) {
		 premain(args, instrumentation);  
	 }

}

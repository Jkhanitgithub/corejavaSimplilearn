package io.github.Javedkhan.streams;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import


public class StreamDemo {

	public static void main(String[] args) {
		
		List<Integer> numbersList = new ArrayList<>();
		
		numberList.add(10);
		numberList.add(20);
		numberList.add(30);
		numberList.add(40);
		
		
		List<Integer> squaresList = new ArrayList<>();
		for(Integer i: numberList) {
			squaresList.add(i*i);
		}
		Object collectors;
	//	List<Integer> sqaureList = numberList.stream().map(x->x*x).collect(((Object) collectors).tolist());
		System.out.println("List of sqaured numbers: " + squareList);
		
		
	//	Set<Integer> sqaureSet= new HashSet<>();
	//	for(Integer i: numberList) {
	//		squaresList.add(i*i);
		}
		
		//Set<Integer> squareSet =
		// numberList.stream().map(x->x*x).collect(Collectors.toSet());
		//System.out.println("Set of squared number: " + sqaureSet);
	
	
	List<String> filterResult = new ArrayList<>();
	languages.add("java");
	languages.add("python");
	languages.add("scala");
	//
	//   List<String> filterResult = new ArrayList<>();
	//   for(String s: filterResult) {
	//       if(s. startWith("p")) {
	//            filterResult.add(s);
	//      }
	//   }
	
	
	List<String> filterResult = languages.stream().filter(s->s.startswith("p")).
			                collect(Collectors.tolist());
	System.out.println("Languages starting with 'p': " + filterResult);
	
	//
	//   List<String> sortedList =
	//           languages.stream().sorted().collect(Collectors.toList());
	//   System.out.println("Languages sorted alphabetically: " + sortedList);
	//
	//
	// demonstrate of forEach method
	//System.out.println("printing all elements one by one:");
	//
	// demonstration of reduce method
	//Identity - an element that is the initial value of the reduction operation
	//and the default result if the stream is empty
	
	//Accumulator - a function that takes two parameters:
	// a partial result of the reduction operation and the next element of the stream
	
	
	//Combiner -a function used to combine the partial result of the reduction operation
	//when the reduction is parallelized, or when there's mismatch between the types if accumulator
	//arguments and the types of the accumulator implementation
	int sum = numberList.stream().reduce(0,(ans,i)-> ans+i);
	
	
	System.out.println("sum of all elements in the numberlist: " + sum);
	  
	
	
	
	

	}




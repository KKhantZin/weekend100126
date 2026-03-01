package com.jdc.abstractionv3;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class BenefitOfInterface {
	public static void main(String[] args) {
		var li = List.of(1,2,3,4,5,6,7,8,9,10);
		var list = new ArrayList<>(li);
		
		list.removeIf(new Predicate<Integer>() {

			@Override
			public boolean test(Integer t) {
				
				return t % 2 == 0;
			}
		});
		
		list.forEach(System.out::println);
		
		
		Predicate<Integer> predicate = (data) -> data % 2 != 0;
		list.removeIf(predicate);
		list.forEach(System.out::println);
		
	}
}

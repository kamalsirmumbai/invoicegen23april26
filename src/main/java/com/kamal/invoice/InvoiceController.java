package com.kamal.invoice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins="*")
public class InvoiceController
{
	@Autowired
	InvoiceService service;

	@PostMapping("/send")
	public String send(
		@RequestParam String name,
		@RequestParam String email,
		@RequestParam List<String> item,
		@RequestParam List<Integer> qty,
		@RequestParam List<Double> price)
	{
		return service.send(name, email, item, qty, price);
	}
}